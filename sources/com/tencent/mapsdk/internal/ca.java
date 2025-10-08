package com.tencent.mapsdk.internal;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.map.sdk.comps.offlinemap.OfflineCity;
import com.tencent.map.sdk.comps.offlinemap.OfflineItem;
import com.tencent.map.sdk.comps.offlinemap.OfflineItemController;
import com.tencent.map.sdk.comps.offlinemap.OfflineMapComponent;
import com.tencent.map.sdk.comps.offlinemap.OfflineMapSyncedListener;
import com.tencent.map.sdk.comps.offlinemap.OfflineNation;
import com.tencent.map.sdk.comps.offlinemap.OfflineProvince;
import com.tencent.map.sdk.comps.offlinemap.OfflineStatusChangedListener;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.json.JsonComposer;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.map.tools.net.NetManager;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateReq;
import com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp;
import com.tencent.mapsdk.core.components.protocol.jce.conf.SCFileUpdateRsp;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.by;
import com.tencent.mapsdk.internal.ea;
import com.tencent.mapsdk.internal.eb;
import com.tencent.mapsdk.internal.ec;
import com.tencent.mapsdk.internal.ko;
import com.tencent.tencentmap.mapsdk.maps.TencentMapOptions;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes11.dex */
public class ca extends bm implements OfflineMapComponent, by.a {

    /* renamed from: b */
    public static final String f30523b = "key_offline_map_opened_cities";

    /* renamed from: c */
    public static final String f30524c = "key_offline_map_config_version";

    /* renamed from: d */
    public static final String f30525d = "key_offline_map_config_md5";

    /* renamed from: e */
    public static final String f30526e = "key_offline_map_config_url";

    /* renamed from: f */
    public static final String f30527f = "sdk_offline_city_ver.json";

    /* renamed from: g */
    public static final String f30528g = "offline_city_list.json";

    /* renamed from: h */
    private static final String f30529h = "key_offline_map_items_state";

    /* renamed from: i */
    private mv f30530i;

    /* renamed from: j */
    private boolean f30531j;

    /* renamed from: n */
    private File f30535n;

    /* renamed from: o */
    private File f30536o;

    /* renamed from: p */
    private String f30537p;

    /* renamed from: q */
    private cb f30538q;

    /* renamed from: s */
    private volatile Callback<List<OfflineItem>> f30540s;

    /* renamed from: t */
    private WeakReference<OfflineMapSyncedListener> f30541t;

    /* renamed from: u */
    private volatile boolean f30542u;

    /* renamed from: v */
    private boolean f30543v;

    /* renamed from: k */
    private List<OfflineItem> f30532k = new ArrayList();

    /* renamed from: l */
    private List<OfflineItem> f30533l = new ArrayList();

    /* renamed from: m */
    private final Map<String, a> f30534m = new HashMap();

    /* renamed from: r */
    private final Map<bz, by> f30539r = new HashMap();

    /* renamed from: com.tencent.mapsdk.internal.ca$1 */
    public class AnonymousClass1 extends ko.a<Object> {
        public AnonymousClass1() {
        }

        @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
        public final void callback(Object obj) {
            OfflineMapSyncedListener offlineMapSyncedListener;
            if (ca.this.f30540s != null) {
                ca.this.f30540s.callback(ca.this.getOfflineItemList());
                ca.b(ca.this);
            }
            ca.c(ca.this);
            if (ca.this.f30541t == null || (offlineMapSyncedListener = (OfflineMapSyncedListener) ca.this.f30541t.get()) == null) {
                return;
            }
            offlineMapSyncedListener.onSynced(ca.this.f30543v);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ca$2 */
    public class AnonymousClass2 extends ko.g<Object> {
        public AnonymousClass2() {
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            ca.this.f30543v = false;
            if (!ca.this.f30531j) {
                ca caVar = ca.this;
                ca.a(caVar, caVar.getMapContext());
                return null;
            }
            ca caVar2 = ca.this;
            caVar2.f30543v = caVar2.f();
            ca caVar3 = ca.this;
            caVar3.f30543v = ca.h(caVar3);
            return null;
        }
    }

    public static class a extends JsonComposer {

        /* renamed from: a */
        String f30546a;

        /* renamed from: b */
        int f30547b;

        /* renamed from: c */
        boolean f30548c;

        private a() {
        }

        public /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public static /* synthetic */ Callback b(ca caVar) {
        caVar.f30540s = null;
        return null;
    }

    public static /* synthetic */ boolean c(ca caVar) {
        caVar.f30542u = false;
        return false;
    }

    private void h() {
        cb cbVar = this.f30538q;
        if (cbVar == null || cbVar.f30553e == null || this.f30532k.isEmpty()) {
            return;
        }
        LogUtil.c(kx.f31659v, "\u6dfb\u52a0item\u7684\u6570\u636e\u72b6\u6001");
        Set<String> setKeySet = this.f30534m.keySet();
        for (OfflineItem offlineItem : this.f30532k) {
            Iterator<bz> it = this.f30538q.f30553e.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (offlineItem.getPinyin().equals(it.next().f30515c)) {
                        offlineItem.setSize(r5.f30516d);
                        Iterator<String> it5 = setKeySet.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                if (offlineItem.getPinyin().equals(it5.next())) {
                                    by byVarA = a(offlineItem, (OfflineStatusChangedListener) null);
                                    if (byVarA != null) {
                                        offlineItem.setUpgrade(byVarA.checkInvalidate());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        LogUtil.c(kx.f31659v, "\u6dfb\u52a0item\u7684\u6570\u636e\u72b6\u6001\u5b8c\u6210\uff01\uff01");
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void c_() {
        super.c_();
        for (Map.Entry<bz, by> entry : this.f30539r.entrySet()) {
            by value = entry.getValue();
            if (value != null) {
                value.f30494b = null;
                value.f30493a = null;
            }
            entry.setValue(null);
        }
        this.f30539r.clear();
        this.f30540s = null;
        this.f30541t = null;
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineMapComponent
    public OfflineItemController getOfflineItemController(OfflineItem offlineItem, OfflineStatusChangedListener offlineStatusChangedListener) {
        if (this.f30531j) {
            return a(offlineItem, offlineStatusChangedListener);
        }
        return null;
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineMapComponent
    public synchronized List<OfflineItem> getOfflineItemList() {
        for (OfflineItem offlineItem : this.f30532k) {
            a aVar = this.f30534m.get(offlineItem.getPinyin());
            if (aVar != null) {
                offlineItem.setPercentage(aVar.f30547b);
                offlineItem.setUpgrade(aVar.f30548c);
            }
        }
        return this.f30533l;
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineMapComponent
    public boolean isOfflineMapEnable() {
        return this.f30531j;
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineMapComponent
    public void syncLatestData(OfflineMapSyncedListener offlineMapSyncedListener) {
        this.f30541t = new WeakReference<>(offlineMapSyncedListener);
        if (this.f30542u) {
            return;
        }
        e(getMapContext());
    }

    private void e(bn bnVar) {
        String strB = this.f30530i.b(f30523b, "");
        if (this.f30531j || !TextUtils.isEmpty(strB)) {
            hg hgVar = bnVar.f30440e;
            if (hgVar != null) {
                hgVar.p().a();
            }
            if (this.f30542u) {
                return;
            }
            this.f30542u = true;
            ko.a((ko.g) new ko.g<Object>() { // from class: com.tencent.mapsdk.internal.ca.2
                public AnonymousClass2() {
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ca.this.f30543v = false;
                    if (!ca.this.f30531j) {
                        ca caVar = ca.this;
                        ca.a(caVar, caVar.getMapContext());
                        return null;
                    }
                    ca caVar2 = ca.this;
                    caVar2.f30543v = caVar2.f();
                    ca caVar3 = ca.this;
                    caVar3.f30543v = ca.h(caVar3);
                    return null;
                }
            }).a((ko.b.a) null, (ko.a<ko.b.a>) new ko.a<Object>() { // from class: com.tencent.mapsdk.internal.ca.1
                public AnonymousClass1() {
                }

                @Override // com.tencent.mapsdk.internal.ko.a, com.tencent.map.tools.Callback
                public final void callback(Object obj) {
                    OfflineMapSyncedListener offlineMapSyncedListener;
                    if (ca.this.f30540s != null) {
                        ca.this.f30540s.callback(ca.this.getOfflineItemList());
                        ca.b(ca.this);
                    }
                    ca.c(ca.this);
                    if (ca.this.f30541t == null || (offlineMapSyncedListener = (OfflineMapSyncedListener) ca.this.f30541t.get()) == null) {
                        return;
                    }
                    offlineMapSyncedListener.onSynced(ca.this.f30543v);
                }
            });
        }
    }

    public boolean f() throws JSONException {
        bn mapContext = getMapContext();
        if (mapContext == null) {
            return false;
        }
        int iB = this.f30530i.b(f30524c);
        String strA = this.f30530i.a(f30525d);
        LogUtil.c(kx.f31659v, "\u68c0\u67e5\u79bb\u7ebf\u914d\u7f6e\u66f4\u65b0, \u5f53\u524dv:" + iB + "|md5:" + strA + "obj:" + this);
        ds dsVar = (ds) cp.a(ds.class);
        ArrayList<FileUpdateReq> arrayList = new ArrayList<>();
        FileUpdateReq fileUpdateReq = new FileUpdateReq(f30527f, iB, strA);
        arrayList.add(fileUpdateReq);
        eb.a<SCFileUpdateRsp> aVarCheckUpdate = ((dd) dsVar.i()).checkUpdate(hn.i(), hn.d(), hn.m(), hn.g(), mapContext.F().b(), arrayList, mapContext.F().b(), mapContext.I(), "", mapContext.H(), "");
        LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u914d\u7f6e\u8bf7\u6c42\u66f4\u65b0\u7ed3\u675f\uff1a" + aVarCheckUpdate.toHumanString());
        if (aVarCheckUpdate.available()) {
            FileUpdateRsp fileUpdateRsp = ((SCFileUpdateRsp) aVarCheckUpdate.f30671a).vItems.get(0);
            String strA2 = this.f30535n.exists() ? lh.a(this.f30535n) : null;
            if (this.f30535n.exists() && (fileUpdateRsp == null || !f30527f.equals(fileUpdateRsp.sName) || fileUpdateRsp.iVersion == fileUpdateReq.iVersion || TextUtils.isEmpty(fileUpdateRsp.sUpdateUrl) || fileUpdateRsp.iFileSize == 0 || fileUpdateRsp.iFileUpdated == 0 || TextUtils.isEmpty(fileUpdateRsp.sMd5) || fileUpdateRsp.sMd5.equals(strA2))) {
                LogUtil.c(kx.f31659v, "\u8df3\u8fc7\u66f4\u65b0");
            } else {
                String strB = fileUpdateRsp.sUpdateUrl;
                String strB2 = fileUpdateRsp.sMd5;
                int iB2 = fileUpdateRsp.iVersion;
                if (fileUpdateRsp.iFileUpdated == 0 && !this.f30535n.exists()) {
                    strB = this.f30530i.b(f30526e, "");
                    strB2 = this.f30530i.b(f30525d, "");
                    iB2 = this.f30530i.b(f30524c, 0);
                }
                if (TextUtils.isEmpty(strB)) {
                    LogUtil.d(kx.f31659v, "\u79bb\u7ebf\u914d\u7f6e\u6587\u4ef6\u7684\u8bf7\u6c42\u94fe\u63a5\u4e3a\u7a7a\uff01");
                    return false;
                }
                if (NetManager.getInstance().builder().url(strB).downloadTo(this.f30535n).available()) {
                    if (lh.a(this.f30535n).equals(strB2)) {
                        LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u914d\u7f6e\u6587\u4ef6\u4e0b\u8f7d\u6210\u529f");
                        this.f30530i.a(f30524c, iB2);
                        this.f30530i.a(f30525d, strB2);
                        this.f30530i.a(f30526e, strB);
                    } else {
                        LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u914d\u7f6e\u6587\u4ef6MD5\u6821\u9a8c\u5931\u8d25");
                        ks.b(this.f30535n);
                    }
                }
            }
        } else {
            LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u5730\u56fe\u914d\u7f6e\u8bf7\u6c42\u9519\u8bef\uff1a" + aVarCheckUpdate.toHumanString());
        }
        if (this.f30535n.exists()) {
            try {
                Object objNextValue = new JSONTokener(new String(ks.c(this.f30535n))).nextValue();
                if (objNextValue instanceof JSONObject) {
                    this.f30538q = (cb) JsonUtils.parseToModel((JSONObject) objNextValue, cb.class, new Object[0]);
                    LogUtil.c(kx.f31659v, "\u521b\u5efa\u79bb\u7ebf\u914d\u7f6e\u6587\u4ef6\u5bf9\u8c61\u6570\u636e\uff1a" + this.f30538q);
                }
            } catch (JSONException unused) {
            }
        } else {
            LogUtil.d(kx.f31659v, "\u79bb\u7ebf\u914d\u7f6e\u6587\u4ef6\u4e0d\u5b58\u5728\uff01");
        }
        if (this.f30538q == null) {
            return false;
        }
        LogUtil.c(kx.f31659v, "\u83b7\u5f97\u79bb\u7ebf\u914d\u7f6e\u6210\u529f\uff01");
        return true;
    }

    private boolean g() {
        if (this.f30536o.exists()) {
            a(new String(ks.c(this.f30536o)));
            LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u4f7f\u7528\u7f13\u5b58");
        } else {
            LogUtil.c(kx.f31659v, "\u8bf7\u6c42\u79bb\u7ebf\u57ce\u5e02\u5217\u8868...");
            ea.a aVarDownloadOfflineMapCityList = ((dd) ((ds) cp.a(ds.class)).i()).downloadOfflineMapCityList(this.f30537p);
            aVarDownloadOfflineMapCityList.charset = ProtocolPackage.ServerEncoding;
            if (aVarDownloadOfflineMapCityList.available()) {
                LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u4e0b\u8f7d\u6210\u529f");
                ec.a aVar = new ec.a(aVarDownloadOfflineMapCityList);
                if (aVar.available()) {
                    a(aVar.f30673a);
                    LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u89e3\u6790\u6210\u529f");
                }
            }
        }
        List<OfflineItem> list = this.f30532k;
        if (list == null || list.isEmpty()) {
            return false;
        }
        LogUtil.c(kx.f31659v, "\u83b7\u5f97\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u6210\u529f\uff01");
        return true;
    }

    @Override // com.tencent.mapsdk.internal.by.a
    public final void b(OfflineItem offlineItem, boolean z16) {
        if (offlineItem == null) {
            return;
        }
        String pinyin = offlineItem.getPinyin();
        a aVar = this.f30534m.get(pinyin);
        if (aVar == null) {
            aVar = new a();
            this.f30534m.put(pinyin, aVar);
        }
        aVar.f30546a = pinyin;
        aVar.f30548c = z16;
        offlineItem.setUpgrade(z16);
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void d(bn bnVar) {
        super.d(bnVar);
        if (this.f30542u) {
            this.f30540s = null;
            this.f30542u = false;
        }
        if (this.f30534m.isEmpty()) {
            return;
        }
        String strCollectionToJson = JsonUtils.collectionToJson(this.f30534m.values());
        LogUtil.c(kx.f31659v, "\u4fdd\u5b58\u6301\u4e45\u5316\u72b6\u6001, json\uff1a".concat(String.valueOf(strCollectionToJson)));
        this.f30530i.a(f30529h, strCollectionToJson);
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void a(Context context) {
        super.a(context);
        mz mzVarA = mz.a(context, (TencentMapOptions) null);
        kt.a(mzVarA.f31912e);
        this.f30537p = mzVarA.f31912e;
        this.f30535n = new File(this.f30537p, f30527f);
        this.f30536o = new File(this.f30537p, f30528g);
    }

    @Override // com.tencent.map.sdk.comps.offlinemap.OfflineMapComponent
    public void getOfflineItemList(Callback<List<OfflineItem>> callback) {
        this.f30540s = callback;
        if (this.f30542u) {
            return;
        }
        e(getMapContext());
    }

    private List<OfflineItem> e() {
        List<OfflineItem> list;
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = this.f30530i.b(f30523b, "").split(",");
        if (strArrSplit.length != 0 && (list = this.f30532k) != null) {
            for (OfflineItem offlineItem : list) {
                if (Arrays.binarySearch(strArrSplit, offlineItem.getPinyin()) >= 0) {
                    arrayList.add(offlineItem);
                }
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mapsdk.internal.bm
    public final void a(bn bnVar) {
        super.a(bnVar);
        this.f30531j = bnVar.f30437b.isOfflineMapEnable();
        mv mvVarA = mx.a(c(), bnVar.F().f30449c);
        this.f30530i = mvVarA;
        String strB = mvVarA.b(f30529h, "");
        LogUtil.c(kx.f31659v, "\u83b7\u53d6\u6301\u4e45\u5316\u72b6\u6001, json\uff1a".concat(String.valueOf(strB)));
        if (!TextUtils.isEmpty(strB)) {
            try {
                for (a aVar : JsonUtils.parseToList(new JSONArray(strB), a.class, new Object[0])) {
                    this.f30534m.put(aVar.f30546a, aVar);
                }
            } catch (JSONException unused) {
            }
        }
        e(bnVar);
    }

    public static /* synthetic */ boolean h(ca caVar) {
        if (!caVar.f30536o.exists()) {
            LogUtil.c(kx.f31659v, "\u8bf7\u6c42\u79bb\u7ebf\u57ce\u5e02\u5217\u8868...");
            ea.a aVarDownloadOfflineMapCityList = ((dd) ((ds) cp.a(ds.class)).i()).downloadOfflineMapCityList(caVar.f30537p);
            aVarDownloadOfflineMapCityList.charset = ProtocolPackage.ServerEncoding;
            if (aVarDownloadOfflineMapCityList.available()) {
                LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u4e0b\u8f7d\u6210\u529f");
                ec.a aVar = new ec.a(aVarDownloadOfflineMapCityList);
                if (aVar.available()) {
                    caVar.a(aVar.f30673a);
                    LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u89e3\u6790\u6210\u529f");
                }
            }
        } else {
            caVar.a(new String(ks.c(caVar.f30536o)));
            LogUtil.c(kx.f31659v, "\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u4f7f\u7528\u7f13\u5b58");
        }
        List<OfflineItem> list = caVar.f30532k;
        if (list == null || list.isEmpty()) {
            return false;
        }
        LogUtil.c(kx.f31659v, "\u83b7\u5f97\u79bb\u7ebf\u57ce\u5e02\u5217\u8868\u6210\u529f\uff01");
        return true;
    }

    private synchronized void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Object objNextValue = new JSONTokener(str).nextValue();
        if (objNextValue instanceof JSONArray) {
            List<bx> toList = JsonUtils.parseToList((JSONArray) objNextValue, bx.class, new Object[0]);
            if (!toList.isEmpty()) {
                this.f30532k = new ArrayList();
                this.f30533l = new ArrayList();
                for (bx bxVar : toList) {
                    if (bxVar.f30491b.startsWith(sm.f32894a)) {
                        OfflineNation offlineNation = new OfflineNation();
                        offlineNation.setName(bxVar.f30490a);
                        offlineNation.setPinyin(bxVar.f30491b);
                        this.f30533l.add(offlineNation);
                        this.f30532k.add(offlineNation);
                    } else {
                        List<bx> list = bxVar.f30492c;
                        if (list != null && !list.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            OfflineProvince offlineProvince = new OfflineProvince();
                            offlineProvince.setName(bxVar.f30490a);
                            offlineProvince.setPinyin(bxVar.f30491b);
                            offlineProvince.setCities(arrayList);
                            this.f30533l.add(offlineProvince);
                            Iterator<bx> it = bxVar.f30492c.iterator();
                            while (it.hasNext()) {
                                OfflineCity offlineCityA = it.next().a(offlineProvince);
                                this.f30532k.add(offlineCityA);
                                arrayList.add(offlineCityA);
                            }
                        } else {
                            OfflineCity offlineCityA2 = bxVar.a((OfflineProvince) null);
                            this.f30533l.add(offlineCityA2);
                            this.f30532k.add(offlineCityA2);
                        }
                    }
                }
                h();
            }
        }
    }

    private by a(OfflineItem offlineItem, OfflineStatusChangedListener offlineStatusChangedListener) {
        List<OfflineItem> list;
        boolean z16;
        bn mapContext = getMapContext();
        if (offlineItem != null && (list = this.f30532k) != null && this.f30538q != null && mapContext != null) {
            Iterator<OfflineItem> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                if (it.next() == offlineItem) {
                    z16 = true;
                    break;
                }
            }
            if (z16) {
                bz bzVarA = this.f30538q.a(offlineItem);
                if (bzVarA != null) {
                    by byVar = this.f30539r.get(bzVarA);
                    if (byVar == null) {
                        by byVar2 = new by(mapContext, this.f30537p, offlineItem, bzVarA, this.f30530i, offlineStatusChangedListener);
                        this.f30539r.put(bzVarA, byVar2);
                        byVar = byVar2;
                    }
                    byVar.f30493a = offlineStatusChangedListener;
                    byVar.f30494b = this;
                    LogUtil.c(kx.f31659v, "\u83b7\u5f97\u79bb\u7ebf\u57ce\u5e02[" + offlineItem.getName() + "]\u7684\u914d\u7f6e\u6210\u529f\uff01");
                    return byVar;
                }
            } else {
                LogUtil.d(kx.f31659v, "\u65e0\u6548\u57ce\u5e02\uff1a".concat(String.valueOf(offlineItem)));
            }
            return null;
        }
        LogUtil.d(kx.f31659v, "\u65e0\u6548\u914d\u7f6e config:" + this.f30538q + "|item:" + offlineItem);
        return null;
    }

    private void f(bn bnVar) {
        List<OfflineItem> list;
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = this.f30530i.b(f30523b, "").split(",");
        if (strArrSplit.length != 0 && (list = this.f30532k) != null) {
            for (OfflineItem offlineItem : list) {
                if (Arrays.binarySearch(strArrSplit, offlineItem.getPinyin()) >= 0) {
                    arrayList.add(offlineItem);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            by byVarA = a((OfflineItem) it.next(), (OfflineStatusChangedListener) null);
            if (byVarA != null) {
                byVarA.b(bnVar);
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.by.a
    public final void a(OfflineItem offlineItem, boolean z16) {
        String strB = this.f30530i.b(f30523b, "");
        LogUtil.c(kx.f31659v, "\u5f53\u524d\u5f00\u542f\u57ce\u5e02IDS\uff1a".concat(String.valueOf(strB)));
        String[] strArrSplit = strB.split(",");
        int iBinarySearch = Arrays.binarySearch(strArrSplit, offlineItem.getPinyin());
        if (z16) {
            if (iBinarySearch < 0) {
                String str = strB + offlineItem.getPinyin() + ",";
                LogUtil.c(kx.f31659v, "\u65b0\u589e\u5f00\u542f\u57ce\u5e02IDS\uff1a".concat(String.valueOf(str)));
                this.f30530i.a(f30523b, str);
                return;
            }
            return;
        }
        if (iBinarySearch >= 0) {
            StringBuilder sb6 = new StringBuilder();
            for (String str2 : strArrSplit) {
                if (!str2.equals(offlineItem.getPinyin())) {
                    sb6.append(str2);
                    sb6.append(",");
                }
            }
            String string = sb6.toString();
            LogUtil.c(kx.f31659v, "\u5269\u4f59\u5f00\u542f\u57ce\u5e02IDS\uff1a".concat(String.valueOf(string)));
            this.f30530i.a(f30523b, string);
        }
    }

    @Override // com.tencent.mapsdk.internal.by.a
    public final void a(OfflineItem offlineItem, int i16) {
        if (offlineItem == null) {
            return;
        }
        String pinyin = offlineItem.getPinyin();
        a aVar = this.f30534m.get(pinyin);
        if (aVar == null) {
            aVar = new a();
            this.f30534m.put(pinyin, aVar);
        }
        aVar.f30546a = pinyin;
        aVar.f30547b = i16;
        offlineItem.setPercentage(i16);
    }

    public static /* synthetic */ void a(ca caVar, bn bnVar) {
        List<OfflineItem> list;
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = caVar.f30530i.b(f30523b, "").split(",");
        if (strArrSplit.length != 0 && (list = caVar.f30532k) != null) {
            for (OfflineItem offlineItem : list) {
                if (Arrays.binarySearch(strArrSplit, offlineItem.getPinyin()) >= 0) {
                    arrayList.add(offlineItem);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            by byVarA = caVar.a((OfflineItem) it.next(), (OfflineStatusChangedListener) null);
            if (byVarA != null) {
                byVarA.b(bnVar);
            }
        }
    }
}
