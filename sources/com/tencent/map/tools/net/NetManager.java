package com.tencent.map.tools.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.adapter.URLNetImpl;
import com.tencent.map.tools.net.http.HttpCanceler;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.kx;
import com.tencent.mapsdk.internal.lp;
import com.tencent.mapsdk.internal.lr;
import com.tencent.mapsdk.internal.md;
import com.tencent.tencentmap.mapsdk.maps.model.LocationRegion;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class NetManager {
    private static NetManager sInstance;
    private NetAdapter mAdapter;
    private String mGlobalSecretKey;
    private LocationRegion thisLocationRegion;
    private lp thisNetStatusObserverOwner;
    private boolean mInited = false;
    private boolean mGlobalForceHttps = true;
    private final HashMap<String, String> mGlobalNetFlowRuleList = new HashMap<>();
    private final HashSet<Class<? extends md>> mGlobalNetFlowProcessorClzList = new HashSet<>();
    private final LocationRegion.LocationRegionChangedListener thisRegionChangedListener = new LocationRegion.LocationRegionChangedListener() { // from class: com.tencent.map.tools.net.NetManager.1
        public AnonymousClass1() {
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.model.LocationRegion.LocationRegionChangedListener
        public final void onLocationRegionChanged(LocationRegion locationRegion, LocationRegion locationRegion2) {
            LogUtil.b(kx.f31663z, "onLocationRegionChanged prev:" + locationRegion + " cur:" + locationRegion2);
            NetManager.this.thisLocationRegion = locationRegion2;
        }
    };

    /* renamed from: com.tencent.map.tools.net.NetManager$1 */
    public class AnonymousClass1 implements LocationRegion.LocationRegionChangedListener {
        public AnonymousClass1() {
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.model.LocationRegion.LocationRegionChangedListener
        public final void onLocationRegionChanged(LocationRegion locationRegion, LocationRegion locationRegion2) {
            LogUtil.b(kx.f31663z, "onLocationRegionChanged prev:" + locationRegion + " cur:" + locationRegion2);
            NetManager.this.thisLocationRegion = locationRegion2;
        }
    }

    /* renamed from: com.tencent.map.tools.net.NetManager$2 */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f30125a;

        static {
            int[] iArr = new int[AdapterType.values().length];
            f30125a = iArr;
            try {
                iArr[AdapterType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30125a[AdapterType.URL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30125a[AdapterType.Halley.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private NetManager() {
    }

    public static NetAdapter createAdapter(Context context, NetConfig netConfig) {
        if (netConfig == null) {
            netConfig = NetConfig.create().setForceHttps(true).setAdapterType(AdapterType.URL);
        }
        int[] iArr = AnonymousClass2.f30125a;
        netConfig.getAdapterType().ordinal();
        lr lrVar = new lr();
        lrVar.initNet(context, netConfig);
        return lrVar;
    }

    public static synchronized NetManager getInstance() {
        if (sInstance == null) {
            sInstance = new NetManager();
        }
        return sInstance;
    }

    public static void init(Context context, NetConfig netConfig) {
        getInstance().initAdapter(context, createAdapter(context, netConfig));
    }

    public void addNetStatusListener(NetStatusListener netStatusListener) {
        if (netStatusListener == null) {
            return;
        }
        lp lpVar = this.thisNetStatusObserverOwner;
        if (lpVar.f31776a.containsKey(netStatusListener)) {
            return;
        }
        lpVar.f31776a.put(netStatusListener, Boolean.TRUE);
        if (lpVar.f31776a.size() == 1) {
            lpVar.a();
        }
    }

    public void appendNetFlowRules(HashMap<String, String> map) {
        NetAdapter netAdapter = this.mAdapter;
        if (netAdapter != null) {
            netAdapter.getNetFlowRuleList().putAll(map);
        }
    }

    public boolean available() {
        return this.mAdapter != null && this.mInited;
    }

    public NetRequest.NetRequestBuilder builder() {
        return builder("");
    }

    public NetResponse doGet(String str, String str2, int i16, int i17, HashMap<String, String> map, HttpCanceler httpCanceler) {
        return builder().url(str).retryNum(i16).header(map).userAgent(str2).timeOut(i17).canceler(httpCanceler).doGet();
    }

    public NetResponse doPost(String str, String str2, byte[] bArr, int i16, int i17, HashMap<String, String> map, HttpCanceler httpCanceler) {
        return builder().url(str).userAgent(str2).postData(bArr).retryNum(i16).header(map).timeOut(i17).canceler(httpCanceler).doPost();
    }

    public NetResponse doRequest(NetRequest netRequest) {
        return builder(netRequest).doRequest();
    }

    public NetResponse doStream(NetRequest netRequest) {
        return builder(netRequest).doStream();
    }

    public LocationRegion.LocationRegionChangedListener getRegionChangedListener() {
        return this.thisRegionChangedListener;
    }

    public void initAdapter(Context context, NetAdapter netAdapter) {
        if (netAdapter == null) {
            return;
        }
        NetAdapter netAdapter2 = this.mAdapter;
        if (netAdapter2 != netAdapter) {
            this.mInited = false;
            if (netAdapter2 != null) {
                netAdapter.getNetFlowRuleList().putAll(this.mAdapter.getNetFlowRuleList());
            }
            this.mAdapter = netAdapter;
            init();
        }
        if (this.thisNetStatusObserverOwner == null) {
            this.thisNetStatusObserverOwner = new lp(context);
        }
    }

    public void removeNetStatusListener(NetStatusListener netStatusListener) {
        if (netStatusListener == null) {
            return;
        }
        lp lpVar = this.thisNetStatusObserverOwner;
        if (Boolean.TRUE.equals(lpVar.f31776a.remove(netStatusListener)) && lpVar.f31776a.isEmpty()) {
            try {
                ConnectivityManager connectivityManager = lpVar.f31777b.get();
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(lpVar);
                }
            } catch (Exception unused) {
            } catch (Throwable th6) {
                lpVar.f31779d.removeCallbacks(lpVar.f31778c);
                throw th6;
            }
            lpVar.f31779d.removeCallbacks(lpVar.f31778c);
        }
    }

    public void requestNetworkStatusAsync() {
        this.thisNetStatusObserverOwner.a();
    }

    public void setAdapter(Context context, NetAdapter netAdapter) {
        if (netAdapter instanceof URLNetImpl) {
            ((URLNetImpl) netAdapter).setProxyAdapter(createAdapter(context, NetConfig.create()));
        }
        initAdapter(context, netAdapter);
    }

    public NetRequest.NetRequestBuilder builder(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.mGlobalSecretKey;
        }
        NetRequest.NetRequestBuilder netRequestBuilder = new NetRequest.NetRequestBuilder(this.mAdapter, str, this.thisLocationRegion);
        netRequestBuilder.forceHttps(this.mGlobalForceHttps);
        return netRequestBuilder;
    }

    private void init() {
        NetAdapter netAdapter;
        if (this.mInited || (netAdapter = this.mAdapter) == null) {
            return;
        }
        this.mInited = true;
        this.thisLocationRegion = null;
        this.mGlobalForceHttps = netAdapter.isForceHttps();
        this.mGlobalSecretKey = this.mAdapter.getSecretKey();
        this.mGlobalNetFlowRuleList.putAll(this.mAdapter.getNetFlowRuleList());
        this.mGlobalNetFlowProcessorClzList.addAll(this.mAdapter.getNetFlowProcessor());
    }

    private NetRequest.NetRequestBuilder builder(NetRequest netRequest) {
        return new NetRequest.NetRequestBuilder(this.mAdapter, this.mGlobalSecretKey, this.thisLocationRegion, netRequest);
    }
}
