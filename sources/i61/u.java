package i61;

import android.text.TextUtils;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class u extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1449;
    public static final String NAME = "operateVoIPView";

    public static final String C(u uVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        uVar.getClass();
        if (x8.K0(str)) {
            return str;
        }
        zc1.e0 e0Var = new zc1.e0();
        t1 fileSystem = lVar.getFileSystem();
        kotlin.jvm.internal.o.d(fileSystem);
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarCreateTempFileFrom = fileSystem.createTempFileFrom(new r6(z7.a(str)), "", true, e0Var);
        kotlin.jvm.internal.o.f(i1VarCreateTempFileFrom, "createTempFileFrom(...)");
        if (i1VarCreateTempFileFrom == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
            return (String) e0Var.f443487a;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        String str3;
        if (lVar == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("openId");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        no1.c cVarB = o2Var.f90566h.b(strOptString2);
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView", "onOperateVoIPView, member:[" + cVarB + "],data:" + jSONObject, null);
        o2Var.G1 = new t(this, lVar, i16);
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            HashMap map = o2Var.E1;
            HashMap map2 = o2Var.I1;
            str2 = "fail:jsapi invalid request data";
            str3 = "";
            no1.g gVar = o2Var.f90573p0;
            switch (iHashCode) {
                case -1909077165:
                    str = "MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView";
                    if (strOptString.equals(b3.NAME)) {
                        Integer numValueOf = Integer.valueOf(cVarB.f312986a);
                        m2.j("MicroMsg.OpenVoice.OpenVoiceService", "start record for memberId %s", numValueOf);
                        if (map2.get(numValueOf) == null) {
                            String str4 = "MicroMsg_" + System.currentTimeMillis();
                            if (!w6.k(vj0.b.L())) {
                                w6.v(vj0.b.L());
                            }
                            map.put(numValueOf, vj0.b.L() + str4 + ".mp4");
                            o2Var.F1.put(numValueOf, vj0.b.L() + str4 + ".jpeg");
                            gVar.e(numValueOf.intValue(), "screenRecordCallback", o2Var.J1);
                            o2Var.f90565g.f90549t.put(numValueOf, o2Var.K1);
                            ((t) o2Var.G1).b(0, oa.b.SUCCESS);
                            break;
                        } else {
                            m2.e("MicroMsg.OpenVoice.OpenVoiceService", "start record failed: record has been started", null);
                            ((t) o2Var.G1).b(2, "Record has already been started");
                            break;
                        }
                    }
                    break;
                case -1391995149:
                    if (strOptString.equals(j3.NAME)) {
                        Integer numValueOf2 = Integer.valueOf(cVarB.f312986a);
                        m2.j("MicroMsg.OpenVoice.OpenVoiceService", "stop record for memberId %s", numValueOf2);
                        gVar.d(numValueOf2.intValue(), "screenRecordCallback");
                        com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c0 c0Var = (com.tencent.mm.plugin.cloudvoip.cloudvoice.service.c0) map2.get(numValueOf2);
                        if (c0Var != null) {
                            c0Var.c();
                            String str5 = (String) map.get(numValueOf2);
                            t tVar = (t) o2Var.G1;
                            tVar.getClass();
                            int i17 = c0Var.f90437a;
                            Integer numValueOf3 = Integer.valueOf(i17);
                            int i18 = c0Var.f90438b;
                            m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView", "onStopRecord ret %d, tempVideoPath %s, width %d, height %d", 0, str5, numValueOf3, Integer.valueOf(i18));
                            HashMap map3 = new HashMap();
                            kotlin.jvm.internal.o.d(str5);
                            u uVar = tVar.f267277a;
                            com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = tVar.f267278b;
                            String strC = C(uVar, lVar2, str5);
                            int i19 = tVar.f267279c;
                            if (strC == null) {
                                String str6 = TextUtils.isEmpty("fail:failed to create local id") ? "fail:internal error" : "fail:failed to create local id";
                                String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("errno", 4);
                                } catch (Exception e16) {
                                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                                }
                                lVar2.a(i19, uVar.u(str6, jSONObject2));
                            } else {
                                map3.put("tempVideoPath", strC);
                                map3.put("height", Integer.valueOf(i18));
                                map3.put("width", Integer.valueOf(i17));
                                String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                                map3.put("errno", 0);
                                lVar2.a(i19, uVar.t("ok", map3));
                            }
                            map2.remove(numValueOf2);
                            break;
                        } else {
                            m2.e("MicroMsg.OpenVoice.OpenVoiceService", "stop record failed: record hasn't been started yet", null);
                            ((t) o2Var.G1).b(1, "Record hasn't been started yet");
                            break;
                        }
                    }
                    str = "MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView";
                    break;
                case -802181223:
                    if (strOptString.equals("exitFullScreen")) {
                        com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d dVarD = D(jSONObject);
                        if (dVarD != null) {
                            dVarD.i();
                            String str9 = TextUtils.isEmpty(null) ? "ok" : null;
                            String str10 = str9 == null ? str3 : str9;
                            String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("errno", 0);
                            } catch (Exception e17) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                            }
                            lVar.a(i16, u(str10, jSONObject3));
                            break;
                        } else {
                            String strConcat = "cannot find view of openId ".concat(strOptString2);
                            String str12 = TextUtils.isEmpty(strConcat) ? str2 : strConcat;
                            String str13 = str12 == null ? str3 : str12;
                            String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject4 = new JSONObject();
                            try {
                                jSONObject4.put("errno", 101);
                            } catch (Exception e18) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                            }
                            lVar.a(i16, u(str13, jSONObject4));
                            break;
                        }
                    }
                    str = "MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView";
                    break;
                case 458133450:
                    if (strOptString.equals("requestFullScreen")) {
                        com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d dVarD2 = D(jSONObject);
                        if (dVarD2 != null) {
                            dVarD2.c(jSONObject.optInt(TencentLocation.EXTRA_DIRECTION, -1));
                            String str15 = TextUtils.isEmpty(null) ? "ok" : null;
                            String str16 = str15 == null ? str3 : str15;
                            String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject5 = new JSONObject();
                            try {
                                jSONObject5.put("errno", 0);
                            } catch (Exception e19) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                            }
                            lVar.a(i16, u(str16, jSONObject5));
                            break;
                        } else {
                            String strConcat2 = "cannot find view of openID ".concat(strOptString2);
                            String str18 = TextUtils.isEmpty(strConcat2) ? str2 : strConcat2;
                            String str19 = str18 == null ? str3 : str18;
                            String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            JSONObject jSONObject6 = new JSONObject();
                            try {
                                jSONObject6.put("errno", 101);
                            } catch (Exception e26) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
                            }
                            lVar.a(i16, u(str19, jSONObject6));
                            break;
                        }
                    }
                    str = "MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView";
                    break;
                case 552585030:
                    if (strOptString.equals("capture")) {
                        Integer numValueOf4 = Integer.valueOf(cVarB.f312986a);
                        String str21 = String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpeg");
                        o2Var.D1.put(numValueOf4, vj0.b.L() + str21);
                        gVar.e(numValueOf4.intValue(), "screenCaptureCallback", o2Var.H1);
                        break;
                    }
                    str = "MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView";
                    break;
                default:
                    str = "MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView";
                    break;
            }
            return;
        }
        str = "MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView";
        str2 = "fail:jsapi invalid request data";
        str3 = "";
        m2.e(str, "operateType not supported: " + strOptString, null);
        String str22 = "operateType " + strOptString + " is not supported";
        String str23 = TextUtils.isEmpty(str22) ? str2 : str22;
        String str24 = str23 == null ? str3 : str23;
        String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject7 = new JSONObject();
        try {
            jSONObject7.put("errno", 101);
        } catch (Exception e27) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e27);
        }
        lVar.a(i16, u(str24, jSONObject7));
    }

    public final com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d D(JSONObject jSONObject) {
        com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d dVar;
        String strOptString = jSONObject.optString("openId");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        Iterator it = ((HashMap) o2.INSTANCE.f90566h.f90682b).entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                dVar = null;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d) entry.getValue()).getOpenId().equals(strOptString)) {
                dVar = (com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d) entry.getValue();
                break;
            }
        }
        if (dVar != null) {
            return dVar;
        }
        m2.s("MicroMsg.OpenVoice.JsApiCloudVoiceOperateVoIPView", "the view of openId " + strOptString + " not found", null);
        return null;
    }
}
