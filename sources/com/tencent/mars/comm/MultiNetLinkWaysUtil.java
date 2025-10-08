package com.tencent.mars.comm;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import sh5.b;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 *2\u00020\u0001:\u0004+*,-B\t\b\u0002\u00a2\u0006\u0004\b(\u0010)J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0012\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0019\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\bR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b$\u0010 R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b%\u0010 R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b'\u0010 \u00a8\u0006."}, d2 = {"Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "", "", "socketFd", "bindSocketToMobileImpl", "", "host", "resolveHostByCellularImpl", "Landroid/content/Context;", "context", "Loh5/f0;", "delayUnregister", "reflectCallBind", "Landroid/net/Network;", "network", "onMobileNetworkReady", "onMobileUnAvailable", "activeMobileNetwork", "negativeMobileNetwork", "", "bindSocketToMobile", "hostDomain", "resolveHostByCellular", "Lcom/tencent/mars/comm/MultiNetLinkWaysUtil$BindAndDnsReturnKt;", "bindSocketToCellularAndDnsByCellular", "syncActiveMobileNetwork", "mMobileNetwork", "Landroid/net/Network;", "Landroid/net/ConnectivityManager$NetworkCallback;", "mMobileNetworkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "mMobileNetId", "I", "Ljava/lang/Object;", "mLock", "Ljava/lang/Object;", "kSuccess", "kNoCellularNetwork", "kDnsFail", "kBindFail", "<init>", "()V", "Companion", "BindAndDnsReturnKt", "DelayUnregister", "MobileNetworkCallback", "wechat-commons-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class MultiNetLinkWaysUtil {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MultiNetLinkWaysUtil";
    private static MultiNetLinkWaysUtil mInstance;
    private final int kBindFail;
    private final int kDnsFail;
    private final int kNoCellularNetwork;
    private final int kSuccess;
    private Object mLock;
    private int mMobileNetId;
    private Network mMobileNetwork;
    private ConnectivityManager.NetworkCallback mMobileNetworkCallback;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mars/comm/MultiNetLinkWaysUtil$BindAndDnsReturnKt;", "", "_hostIpStr", "", "_resultCode", "", "(Ljava/lang/String;I)V", "hostIpStr", "getHostIpStr", "()Ljava/lang/String;", "resultCode", "getResultCode", "()I", "wechat-commons-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class BindAndDnsReturnKt {
        private final String hostIpStr;
        private final int resultCode;

        public BindAndDnsReturnKt(String _hostIpStr, int i16) {
            o.g(_hostIpStr, "_hostIpStr");
            this.resultCode = i16;
            this.hostIpStr = _hostIpStr;
        }

        public final String getHostIpStr() {
            return this.hostIpStr;
        }

        public final int getResultCode() {
            return this.resultCode;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mars/comm/MultiNetLinkWaysUtil$Companion;", "", "()V", "TAG", "", "mInstance", "Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "instance", "wechat-commons-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MultiNetLinkWaysUtil instance() {
            if (MultiNetLinkWaysUtil.mInstance == null) {
                MultiNetLinkWaysUtil.mInstance = new MultiNetLinkWaysUtil(null);
            }
            MultiNetLinkWaysUtil multiNetLinkWaysUtil = MultiNetLinkWaysUtil.mInstance;
            o.d(multiNetLinkWaysUtil);
            return multiNetLinkWaysUtil;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u001b\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\u0012\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mars/comm/MultiNetLinkWaysUtil$DelayUnregister;", "Ljava/util/TimerTask;", "Loh5/f0;", "run", "Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "mReceiver", "Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "getMReceiver", "()Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "setMReceiver", "(Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;)V", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "<init>", "()V", "receiver", "context", "(Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;Landroid/content/Context;)V", "wechat-commons-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class DelayUnregister extends TimerTask {
        private Context mContext;
        private MultiNetLinkWaysUtil mReceiver;

        public DelayUnregister() {
        }

        public final Context getMContext() {
            return this.mContext;
        }

        public final MultiNetLinkWaysUtil getMReceiver() {
            return this.mReceiver;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MultiNetLinkWaysUtil multiNetLinkWaysUtil = this.mReceiver;
            if (multiNetLinkWaysUtil != null) {
                multiNetLinkWaysUtil.negativeMobileNetwork(this.mContext);
            }
        }

        public final void setMContext(Context context) {
            this.mContext = context;
        }

        public final void setMReceiver(MultiNetLinkWaysUtil multiNetLinkWaysUtil) {
            this.mReceiver = multiNetLinkWaysUtil;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public DelayUnregister(MultiNetLinkWaysUtil receiver, Context context) {
            this();
            o.g(receiver, "receiver");
            this.mReceiver = receiver;
            this.mContext = context;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\b\u00a2\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mars/comm/MultiNetLinkWaysUtil$MobileNetworkCallback;", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Loh5/f0;", "onAvailable", "onUnavailable", "onLost", "Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "mReceiver", "Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "getMReceiver", "()Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;", "setMReceiver", "(Lcom/tencent/mars/comm/MultiNetLinkWaysUtil;)V", "<init>", "()V", "receiver", "wechat-commons-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class MobileNetworkCallback extends ConnectivityManager.NetworkCallback {
        private MultiNetLinkWaysUtil mReceiver;

        public MobileNetworkCallback() {
        }

        public final MultiNetLinkWaysUtil getMReceiver() {
            return this.mReceiver;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            o.g(network, "network");
            m2.j(MultiNetLinkWaysUtil.TAG, "network available " + network, null);
            MultiNetLinkWaysUtil multiNetLinkWaysUtil = this.mReceiver;
            if (multiNetLinkWaysUtil != null) {
                multiNetLinkWaysUtil.onMobileNetworkReady(network);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            o.g(network, "network");
            m2.j(MultiNetLinkWaysUtil.TAG, "network onLost", null);
            MultiNetLinkWaysUtil multiNetLinkWaysUtil = this.mReceiver;
            if (multiNetLinkWaysUtil != null) {
                multiNetLinkWaysUtil.onMobileUnAvailable();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            m2.j(MultiNetLinkWaysUtil.TAG, "network onUnavailable", null);
            MultiNetLinkWaysUtil multiNetLinkWaysUtil = this.mReceiver;
            if (multiNetLinkWaysUtil != null) {
                multiNetLinkWaysUtil.onMobileUnAvailable();
            }
        }

        public final void setMReceiver(MultiNetLinkWaysUtil multiNetLinkWaysUtil) {
            this.mReceiver = multiNetLinkWaysUtil;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MobileNetworkCallback(MultiNetLinkWaysUtil receiver) {
            this();
            o.g(receiver, "receiver");
            this.mReceiver = receiver;
        }
    }

    public /* synthetic */ MultiNetLinkWaysUtil(i iVar) {
        this();
    }

    private final int bindSocketToMobileImpl(int socketFd) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        m2.j(TAG, "Build.VERSION.SDK_INT: " + Build.VERSION.SDK_INT, null);
        try {
            FileDescriptor fileDescriptor = new FileDescriptor();
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            declaredField.setInt(fileDescriptor, socketFd);
            Network network = this.mMobileNetwork;
            if (network != null) {
                network.bindSocket(fileDescriptor);
            }
            m2.j(TAG, "bind socket success, fd: " + socketFd, null);
            return 0;
        } catch (Exception e16) {
            m2.e(TAG, "bind socket failed: " + e16.getMessage() + ", fd: " + socketFd, null);
            return -1;
        }
    }

    private final void delayUnregister(Context context) {
        Timer timer = new Timer();
        MultiNetLinkWaysUtil multiNetLinkWaysUtil = mInstance;
        o.d(multiNetLinkWaysUtil);
        timer.schedule(new DelayUnregister(multiNetLinkWaysUtil, context), 30000L);
    }

    private final int reflectCallBind(int socketFd) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        m2.j(TAG, "try to call reflection version", null);
        try {
            Class<?> cls = Class.forName("android.net.NetworkUtils");
            Object objNewInstance = cls.newInstance();
            Class<?> cls2 = Integer.TYPE;
            Object objInvoke = cls.getDeclaredMethod("bindSocketToNetwork", cls2, cls2).invoke(objNewInstance, Integer.valueOf(socketFd), Integer.valueOf(this.mMobileNetId));
            o.e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objInvoke).intValue();
            m2.j(TAG, "call reflection bind ret: " + iIntValue, null);
            return iIntValue;
        } catch (Exception e16) {
            m2.e(TAG, "call reflection bind error: " + e16.getMessage(), null);
            return -1;
        }
    }

    private final String resolveHostByCellularImpl(String host) {
        h0 h0Var = new h0();
        h0Var.f292782d = new String();
        Object obj = new Object();
        synchronized (obj) {
            b.a(false, false, null, null, 0, new MultiNetLinkWaysUtil$resolveHostByCellularImpl$1$1(this, host, h0Var, obj), 31, null);
            try {
                obj.wait(2000L);
            } catch (Exception e16) {
                m2.e(TAG, "dns by cellular fail: " + e16, null);
            }
        }
        m2.j(TAG, "host:" + host + ", ip:" + ((String) h0Var.f292782d), null);
        return (String) h0Var.f292782d;
    }

    public final void activeMobileNetwork(Context context) {
        if (context == null) {
            m2.s(TAG, "activeMobileNetwork context is null", null);
            return;
        }
        m2.j(TAG, "start active mobile network", null);
        if (this.mMobileNetworkCallback == null) {
            this.mMobileNetworkCallback = new MobileNetworkCallback(this);
        }
        Object systemService = context.getSystemService("connectivity");
        o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addCapability(12);
        builder.addTransportType(0);
        NetworkRequest networkRequestBuild = builder.build();
        ConnectivityManager.NetworkCallback networkCallback = this.mMobileNetworkCallback;
        o.d(networkCallback);
        ((ConnectivityManager) systemService).requestNetwork(networkRequestBuild, networkCallback);
    }

    public final BindAndDnsReturnKt bindSocketToCellularAndDnsByCellular(int socketFd, String hostDomain, Context context) {
        o.g(hostDomain, "hostDomain");
        if (!syncActiveMobileNetwork(context)) {
            return new BindAndDnsReturnKt(new String(), this.kNoCellularNetwork);
        }
        String strResolveHostByCellularImpl = resolveHostByCellularImpl(hostDomain);
        return strResolveHostByCellularImpl.length() == 0 ? new BindAndDnsReturnKt(new String(), this.kDnsFail) : bindSocketToMobileImpl(socketFd) != 0 ? new BindAndDnsReturnKt(new String(), this.kBindFail) : new BindAndDnsReturnKt(strResolveHostByCellularImpl, this.kSuccess);
    }

    public final boolean bindSocketToMobile(int socketFd, Context context) {
        return syncActiveMobileNetwork(context) && bindSocketToMobileImpl(socketFd) == 0;
    }

    public final void negativeMobileNetwork(Context context) {
        m2.j(TAG, "cronet negativeMobileNetwork", null);
        if (context == null) {
            m2.s(TAG, "negativeMobileNetwork context == null", null);
            return;
        }
        Object systemService = context.getSystemService("connectivity");
        o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        synchronized (this.mLock) {
            ConnectivityManager.NetworkCallback networkCallback = this.mMobileNetworkCallback;
            if (networkCallback == null) {
                m2.j(TAG, "cronet already negativeMobileNetwork", null);
                return;
            }
            try {
                o.d(networkCallback);
                connectivityManager.unregisterNetworkCallback(networkCallback);
                this.mMobileNetworkCallback = null;
                this.mMobileNetwork = null;
            } catch (Exception unused) {
            }
        }
    }

    public final void onMobileNetworkReady(Network network) {
        o.g(network, "network");
        this.mMobileNetwork = network;
        this.mMobileNetId = network.hashCode() / 11;
        m2.j(TAG, "receive net id is " + this.mMobileNetId, null);
        synchronized (this.mLock) {
            this.mLock.notifyAll();
        }
    }

    public final void onMobileUnAvailable() {
        this.mMobileNetwork = null;
        this.mMobileNetworkCallback = null;
        synchronized (this.mLock) {
            this.mLock.notifyAll();
        }
    }

    public final String resolveHostByCellular(String hostDomain, Context context) {
        o.g(hostDomain, "hostDomain");
        return !syncActiveMobileNetwork(context) ? "" : resolveHostByCellularImpl(hostDomain);
    }

    /* JADX WARN: Finally extract failed */
    public final boolean syncActiveMobileNetwork(Context context) {
        synchronized (this.mLock) {
            if (this.mMobileNetwork == null) {
                activeMobileNetwork(context);
                try {
                    try {
                        this.mLock.wait(1000L);
                    } catch (Exception e16) {
                        m2.e(TAG, "cronet activeMobileNetwork error: " + e16, null);
                        if (this.mMobileNetwork != null) {
                        }
                    }
                    if (this.mMobileNetwork != null) {
                        delayUnregister(context);
                    }
                } catch (Throwable th6) {
                    if (this.mMobileNetwork != null) {
                        delayUnregister(context);
                    }
                    throw th6;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("get mobile network success: ");
        sb6.append(this.mMobileNetwork != null);
        m2.j(TAG, sb6.toString(), null);
        return this.mMobileNetwork != null;
    }

    private MultiNetLinkWaysUtil() {
        this.mMobileNetId = -1;
        this.mLock = new Object();
        this.kNoCellularNetwork = 1;
        this.kDnsFail = 2;
        this.kBindFail = 3;
    }
}
