package lc;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.em3;
import wq4.fm3;
import wq4.fx3;

/* loaded from: classes10.dex */
public final class d {
    public static final void a(d dVar, String str, a aVar) throws JSONException {
        dVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", b.f297394f);
        jSONObject.put("msg", str);
        m2.e("MicroMsg.WXPLiteAppLuckyMoneyPickEnvelopeService", str, null);
        aVar.onCall(jSONObject);
    }

    public static final void b(d dVar, byte[] bArr, a aVar) throws JSONException {
        dVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", b.f297392d);
        jSONObject.put("msg", oa.b.SUCCESS);
        em3 em3Var = new em3();
        em3Var.parseFrom(bArr);
        m2.j("MicroMsg.WXPLiteAppLuckyMoneyPickEnvelopeService", "on pick envelope activity call back, source=%s", em3Var.toString());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("corpName", em3Var.f398296d);
        jSONObject2.put("subType", em3Var.f398297e);
        jSONObject2.put("materialId", em3Var.f398298f);
        jSONObject2.put("expire_desc", em3Var.f398300h);
        jSONObject2.put("is_expired", em3Var.f398301i);
        jSONObject2.put("is_selected", em3Var.f398302m);
        jSONObject2.put("obtain_time", em3Var.f398303n);
        jSONObject2.put("material_flag", em3Var.f398304o);
        jSONObject2.put("user_flag", em3Var.f398305p);
        jSONObject2.put("leave_text", em3Var.f398306q);
        jSONObject2.put("temp_text", em3Var.f398307r);
        jSONObject2.put("detail_link_type", em3Var.f398308s);
        jSONObject2.put("detail_link_appname", em3Var.f398309t);
        jSONObject2.put("detail_link_url", em3Var.f398310u);
        jSONObject2.put("detail_link_title", em3Var.f398311v);
        jSONObject2.put("exchange_title", em3Var.f398312w);
        jSONObject2.put("exchange_url", em3Var.f398313x);
        jSONObject2.put("exchange_title", em3Var.f398312w);
        jSONObject2.put("has_source", em3Var.f398314y);
        jSONObject2.put("last_obtain_time", em3Var.f398315z);
        jSONObject2.put("disable", em3Var.A);
        jSONObject2.put("disable_text", em3Var.B);
        jSONObject2.put("timelimit_promo_text", em3Var.C);
        jSONObject2.put("timelimit_promo_signature", em3Var.D);
        fm3 fm3Var = em3Var.f398299g;
        if (fm3Var != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("corpLogo", fm3Var.f399167d);
            jSONObject3.put("bubbleImage", fm3Var.f399168e);
            jSONObject3.put("coverImage", fm3Var.f399169f);
            jSONObject3.put("detailImage", fm3Var.f399170g);
            jSONObject3.put("bubbleImageMd5", fm3Var.f399171h);
            jSONObject3.put("coverImageMd5", fm3Var.f399172i);
            jSONObject3.put("detailImageMd5", fm3Var.f399173m);
            jSONObject3.put("corpLogoMd5", fm3Var.f399174n);
            jSONObject3.put("coverWidgetImage", fm3Var.f399175o);
            jSONObject3.put("coverWidgetImageMd5", fm3Var.f399176p);
            jSONObject3.put("bubbleWidgetImage", fm3Var.f399177q);
            jSONObject3.put("bubbleWidgetImageMd5", fm3Var.f399178r);
            jSONObject3.put("receiverC2cWidgetImage", fm3Var.f399179s);
            jSONObject3.put("receiverC2cWidgetImageMd5", fm3Var.f399180t);
            jSONObject3.put("StatusFlag", Integer.valueOf(fm3Var.f399181u));
            jSONObject3.put("corpLogoDynamic", fm3Var.f399182v);
            jSONObject3.put("bubbleImageDynamic", fm3Var.f399183w);
            jSONObject3.put("coverImageDynamic", fm3Var.f399184x);
            jSONObject3.put("detailImageDynamic", fm3Var.f399185y);
            jSONObject3.put("corpLogoDynamicMd5", fm3Var.f399186z);
            jSONObject3.put("bubbleImageDynamicMd5", fm3Var.A);
            jSONObject3.put("coverImageDynamicMd5", fm3Var.B);
            jSONObject3.put("detailImageDynamicMd5", fm3Var.C);
            jSONObject3.put("coverImageDynamicType", Integer.valueOf(fm3Var.D));
            jSONObject2.putOpt("sourceObject", jSONObject3);
        }
        fx3 fx3Var = em3Var.E;
        if (fx3Var != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("appid", fx3Var.f399471d);
            jSONObject4.put("query", fx3Var.f399472e);
            jSONObject4.put(ConstantsKinda.INTENT_LITEAPP_PATH, fx3Var.f399473f);
            jSONObject4.put("default_url", fx3Var.f399474g);
            jSONObject2.putOpt("cover_set_liteapp_info", jSONObject4);
        }
        jSONObject.put("data", jSONObject2);
        m2.j("MicroMsg.WXPLiteAppLuckyMoneyPickEnvelopeService", "on pick envelope activity call back success, result: %s", jSONObject.toString());
        aVar.onCall(jSONObject);
    }
}
