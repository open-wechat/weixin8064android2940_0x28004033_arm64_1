package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.text.TextUtils;
import android.util.LongSparseArray;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;

/* loaded from: classes8.dex */
public class p0 implements com.tencent.mm.plugin.appbrand.ipc.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f72469a;

    public p0(String str) {
        this.f72469a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        ConcurrentHashMap concurrentHashMap;
        if (obj instanceof AppBrandBackgroundFetchDataParcel) {
            final AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel = (AppBrandBackgroundFetchDataParcel) obj;
            m2.j("MicroMsg.AppBrand.AppBrandOnBackgroundFetchDataEvent", "app received data, appId:%s, type:%d, time:%d", this.f72469a, Integer.valueOf(appBrandBackgroundFetchDataParcel.f72361e), Long.valueOf(appBrandBackgroundFetchDataParcel.f72366m));
            s1 s1Var = (s1) bv4.n0.c(s1.class);
            if (s1Var instanceof l) {
                l lVar = (l) s1Var;
                lVar.getClass();
                if (appBrandBackgroundFetchDataParcel != null && !TextUtils.isEmpty(appBrandBackgroundFetchDataParcel.f72360d) && (concurrentHashMap = lVar.f72432d) != null) {
                    concurrentHashMap.compute(new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(appBrandBackgroundFetchDataParcel.f72360d, appBrandBackgroundFetchDataParcel.f72361e), new BiFunction() { // from class: com.tencent.mm.plugin.appbrand.backgroundfetch.l$$b
                        @Override // java.util.function.BiFunction
                        public final Object apply(Object obj2, Object obj3) {
                            AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel2 = (AppBrandBackgroundFetchDataParcel) obj3;
                            AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel3 = appBrandBackgroundFetchDataParcel;
                            if (appBrandBackgroundFetchDataParcel2 != null && appBrandBackgroundFetchDataParcel2.f72366m >= appBrandBackgroundFetchDataParcel3.f72366m) {
                                return appBrandBackgroundFetchDataParcel2;
                            }
                            m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "resetCache, updated username:%s, type:%d, time:%d", appBrandBackgroundFetchDataParcel3.f72360d, Integer.valueOf(appBrandBackgroundFetchDataParcel3.f72361e), Long.valueOf(appBrandBackgroundFetchDataParcel3.f72366m));
                            return appBrandBackgroundFetchDataParcel3;
                        }
                    });
                }
            }
            String str = this.f72469a;
            if (appBrandBackgroundFetchDataParcel == null || x8.K0(str)) {
                m2.s("MicroMsg.AppBrand.AppBrandOnBackgroundFetchDataEvent", "dispatch, parcel is null or appid is null", null);
                return;
            }
            String str2 = appBrandBackgroundFetchDataParcel.f72360d;
            int i16 = appBrandBackgroundFetchDataParcel.f72361e;
            String str3 = appBrandBackgroundFetchDataParcel.f72364h;
            String str4 = appBrandBackgroundFetchDataParcel.f72362f;
            String str5 = appBrandBackgroundFetchDataParcel.f72363g;
            int i17 = appBrandBackgroundFetchDataParcel.f72365i;
            final long j16 = appBrandBackgroundFetchDataParcel.f72366m;
            if (x8.K0(str2) || x8.K0(str3)) {
                m2.s("MicroMsg.AppBrand.AppBrandOnBackgroundFetchDataEvent", "username or data is null", null);
                return;
            }
            final k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
            if (k6VarB == null || k6VarB.R || k6VarB.q0()) {
                m2.s("MicroMsg.AppBrand.AppBrandOnBackgroundFetchDataEvent", "dispatch but runtime is null or destroyed, username:%s, appId:%s, fetchType:%d, updateTime:%d", str2, str, Integer.valueOf(i16), Long.valueOf(j16));
                return;
            }
            HashMap map = new HashMap();
            map.put("timeStamp", Long.valueOf(j16));
            map.put(ConstantsKinda.INTENT_LITEAPP_PATH, str4);
            map.put("query", str5);
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(i17));
            map.put("fetchedData", str3);
            map.put("fetchType", i16 == 0 ? "pre" : "peroid");
            m2.j("MicroMsg.AppBrand.AppBrandOnBackgroundFetchDataEvent", "AppBrandOnBackgroundFetchDataEvent dispatch to runtime, username:%s, appId:%s, fetch type:%d, timestamp:%d", str2, str, Integer.valueOf(i16), Long.valueOf(j16));
            final r0 r0Var = new r0();
            r0Var.t(map);
            k6VarB.e1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$h
                @Override // java.lang.Runnable
                public final void run() {
                    k6 k6Var = k6VarB;
                    long j17 = j16;
                    com.tencent.mm.plugin.appbrand.backgroundfetch.r0 r0Var2 = r0Var;
                    if (k6Var.E2 == null) {
                        k6Var.E2 = new LongSparseArray();
                    }
                    if (k6Var.E2.indexOfKey(j17) >= 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "notifyBackgroundFetchDataThrottling timestamp:%d dispatched, skip", Long.valueOf(j17));
                        return;
                    }
                    r0Var2.u((com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p);
                    r0Var2.m();
                    k6Var.E2.put(j17, k6Var);
                }
            });
        }
    }
}
