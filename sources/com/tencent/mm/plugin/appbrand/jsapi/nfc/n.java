package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import rd5.t0;

/* loaded from: classes8.dex */
public class n implements f {

    /* renamed from: a */
    public final /* synthetic */ r f77546a;

    public n(r rVar) {
        this.f77546a = rVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.nfc.f
    public void onResult(int i16, String str) {
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        final r rVar = this.f77546a;
        if (i16 != 0) {
            b61.c.a(rVar.f77552n.getAppId(), i16, -1);
            rVar.D(v.a(rVar, i16, "fail: " + str, map));
            return;
        }
        if (!(rVar.f77552n.getF139119d() instanceof Activity)) {
            rVar.D(rVar.o("fail: unknown error"));
            return;
        }
        Activity activity = (Activity) rVar.f77552n.getF139119d();
        rVar.f77550i = activity;
        rVar.f77551m = new o(rVar);
        activity.getApplication().registerActivityLifecycleCallbacks(rVar.f77551m);
        final Handler handlerCreateFreeHandler = q3.createFreeHandler(Looper.getMainLooper());
        ResultReceiver resultReceiver = new ResultReceiver(handlerCreateFreeHandler) { // from class: com.tencent.mm.plugin.appbrand.jsapi.nfc.JsApiNFCStartHCE$3
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i17, Bundle bundle) throws JSONException {
                m2.j("MicroMsg.JsApiNFCStartHCE", "startHCEUI ResultReceiver resultCode: %d", Integer.valueOf(i17));
                if (bundle == null || i17 != 10001) {
                    return;
                }
                int i18 = bundle.getInt("errCode", -1);
                String string = bundle.getString("errMsg");
                r rVar2 = rVar;
                rVar2.getClass();
                m2.j("MicroMsg.JsApiNFCStartHCE", "startHCEUI onResult errCode: %d, errMsg: %s", Integer.valueOf(i18), string);
                HashMap map2 = new HashMap();
                map2.put("errCode", Integer.valueOf(i18));
                if (i18 != 0) {
                    b61.c.a(rVar2.f77552n.getAppId(), i18, -1);
                    rVar2.D(v.a(rVar2, i18, "fail: " + string, map2));
                    return;
                }
                HashMap map3 = new HashMap();
                ArrayList<String> arrayList = new ArrayList<>();
                try {
                    JSONArray jSONArray = rVar2.f77554p.getJSONArray("aid_list");
                    int length = jSONArray.length();
                    boolean z16 = true;
                    m2.j("MicroMsg.JsApiNFCStartHCE", "mData: %s, aidList: %s, length: %d", rVar2.f77554p.toString(), jSONArray.toString(), Integer.valueOf(length));
                    for (int i19 = 0; i19 < length; i19++) {
                        arrayList.add(jSONArray.get(i19).toString());
                    }
                    List listD = y51.o.f430037n.d(rVar2.f77550i);
                    List listB = y51.p.b();
                    Iterator<String> it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String next = it.next();
                        if (((ArrayList) listB).contains(next)) {
                            m2.e("MicroMsg.JsApiNFCStartHCE", "checkAidCanRegister fail, aid registered by liteapp payment, CANNOT regist with aid=%s", next);
                            z16 = false;
                            break;
                        }
                    }
                    if (!z16) {
                        rVar2.D(v.a(rVar2, 13008, "fail: aid_list has registered by other apps", new HashMap()));
                        return;
                    }
                    if (listD != null) {
                        arrayList.addAll(listD);
                    }
                    x0.a(rVar2.f77552n.getAppId(), new p(rVar2));
                    Intent intent = new Intent(rVar2.f77550i, (Class<?>) rVar2.f77549h);
                    intent.putExtra("HCE_Result_Receiver", rVar2.f77560v);
                    intent.putExtra("key_appid", rVar2.f77552n.getAppId());
                    intent.putExtra("key_time_limit", rVar2.f77555q);
                    intent.putStringArrayListExtra("key_aid_list", arrayList);
                    synchronized (d.class) {
                        d.f77529b = false;
                    }
                    rVar2.f77550i.startService(intent);
                    rVar2.f77556r = System.currentTimeMillis();
                    rVar2.f77557s = ((t0) t0.f344539d).j(new q(rVar2), 10000L);
                } catch (Exception unused) {
                    map3.put("errCode", 13003);
                    rVar2.D(v.a(rVar2, 13003, "fail: aid_list invalid", map3));
                    b61.c.a(rVar2.f77552n.getAppId(), 13003, -1);
                }
            }
        };
        y51.i iVar = y51.i.f430018l;
        Activity activity2 = rVar.f77550i;
        iVar.getClass();
        m2.j("MicroMsg.HCEActivityMgr", "setHceActivity", null);
        if (activity2 == null) {
            m2.e("MicroMsg.HCEActivityMgr", "setHceActivity hceActivity is null, or resultReceiver is null", null);
        }
        iVar.f430025g = activity2;
        iVar.f430026h = resultReceiver;
        iVar.f430021c = false;
        iVar.f430022d = false;
        iVar.f430020b = false;
        ComponentName componentName = new ComponentName(rVar.f77550i, HCEService.class.getCanonicalName());
        m2.j("MicroMsg.HCEActivityMgr", "setPaymentServiceComponent", null);
        iVar.f430024f = componentName;
        iVar.a();
    }
}
