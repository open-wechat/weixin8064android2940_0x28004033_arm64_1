package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/launching/IPCUpdateStateNotifier$UpdateStateArgsParcelized;", "kotlin.jvm.PlatformType", "args", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/launching/IPCUpdateStateNotifier$UpdateStateArgsParcelized;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class m7<InputType, ResultType> implements com.tencent.mm.ipcinvoker.i {

    /* renamed from: d */
    public static final m7 f79908d = new m7();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCUpdateStateNotifier$UpdateStateArgsParcelized iPCUpdateStateNotifier$UpdateStateArgsParcelized = (IPCUpdateStateNotifier$UpdateStateArgsParcelized) obj;
        String str = iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79563d;
        final int i16 = iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79564e;
        final String str2 = iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79565f;
        final b71.j jVar = iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79566g;
        final String str3 = iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79567h;
        final String str4 = iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79568i;
        WxaPkgWrappingInfo wxaPkgWrappingInfo = iPCUpdateStateNotifier$UpdateStateArgsParcelized.f79569m;
        final com.tencent.mm.plugin.appbrand.k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
        if (k6VarB != null) {
            k6VarB.c("notifyUpdateState(%s) enqueue", jVar);
            final ts4.a aVar = new ts4.a(2, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$m
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    k6 k6Var = k6VarB;
                    b71.j jVar2 = jVar;
                    int i17 = i16;
                    String str5 = str2;
                    String str6 = str3;
                    String str7 = str4;
                    boolean z16 = k6.W2;
                    com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p;
                    if (c0Var == null) {
                        jVar2.getClass();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.Version.UpdateState[appversion]", "dispatch(%s), appId:%s, service:%d, intVersion:%d, stringVersion:%s, passThroughInfo:%s, stablePassThroughInfo:%s", jVar2.f12854d, c0Var.getAppId(), Integer.valueOf(c0Var.hashCode()), Integer.valueOf(i17), str5, str6, str7);
                        HashMap map = new HashMap(1);
                        String str8 = jVar2.f12854d;
                        map.put("state", str8);
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (!TextUtils.isEmpty(str6)) {
                                jSONObject.put("passThroughInfo", new JSONObject(str6));
                            }
                            if (!TextUtils.isEmpty(str7)) {
                                jSONObject.put("stablePassThroughInfo", new JSONObject(str7));
                            }
                            if (jSONObject.length() > 0) {
                                map.put("appContactInfo", jSONObject);
                            }
                        } catch (JSONException e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.Version.UpdateState[appversion]", "dispatch(%s), appId:%s, service:%d, put passThroughInfo get Exception:%s", str8, c0Var.getAppId(), Integer.valueOf(c0Var.hashCode()), e16);
                        }
                        map.put("appVersion", Integer.valueOf(i17));
                        map.put("customVersion", str5);
                        b71.i iVar = new b71.i(null);
                        iVar.u(c0Var);
                        iVar.t(map);
                        iVar.m();
                    }
                    if (b71.j.UPDATE_READY == jVar2) {
                        j6 j6Var = (j6) k6Var.D2.b();
                        if (j6Var.f74052b.getAndSet(true) || !j6Var.f74051a.get()) {
                            return;
                        }
                        ((j6$$a) j6Var.f74054d).run();
                    }
                }
            });
            k6VarB.e1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$n
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.b();
                }
            });
            if (b71.j.UPDATE_READY == jVar && wxaPkgWrappingInfo != null && com.tencent.mm.plugin.appbrand.jsruntime.h1.a(false)) {
                com.tencent.mm.plugin.appbrand.service.i.a(k6VarB.f70470m, wxaPkgWrappingInfo, com.tencent.mm.plugin.appbrand.utils.e3.f85182a, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.k6$$n
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.b();
                    }
                });
            } else {
                aVar.b();
            }
        }
        if (rVar != null) {
            df0.a.a(rVar);
        }
    }
}
