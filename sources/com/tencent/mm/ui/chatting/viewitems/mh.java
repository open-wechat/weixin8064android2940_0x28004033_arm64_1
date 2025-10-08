package com.tencent.mm.ui.chatting.viewitems;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.mmdata.rpt.WxaUpdatableMsgReportStruct;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class mh {
    public static void a(nx4.c cVar, kh khVar, rn0.a aVar, vn0.e eVar) {
        if (eVar != null && !com.tencent.mm.sdk.platformtools.x8.K0(eVar.field_content)) {
            khVar.f191660k.setVisibility(0);
            khVar.f191660k.setText(eVar.field_content);
            khVar.f191660k.setTextColor(com.tencent.mm.sdk.platformtools.x8.e(eVar.field_contentColor, cVar.g().getResources().getColor(R.color.a0c)));
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(aVar.f347166f)) {
                khVar.f191660k.setVisibility(8);
                return;
            }
            khVar.f191660k.setVisibility(0);
            khVar.f191660k.setText(aVar.f347166f);
            khVar.f191660k.setTextColor(com.tencent.mm.sdk.platformtools.x8.e(aVar.f347167g, cVar.g().getResources().getColor(R.color.a0c)));
        }
    }

    public static void b(nx4.c cVar, kh khVar, rn0.a aVar, rn0.q qVar, vn0.e eVar) {
        if (eVar == null || eVar.field_msgType != 0) {
            khVar.f191668s.setVisibility(8);
            return;
        }
        int i16 = eVar.field_btnState;
        if (i16 == 0) {
            khVar.f191668s.setVisibility(8);
            return;
        }
        if (i16 != 1) {
            if (i16 == 2) {
                khVar.f191668s.setVisibility(0);
                khVar.f191668s.setText(aVar.f347170j);
                return;
            }
            return;
        }
        if (eVar.field_msgState == 1) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(aVar.f347171k)) {
                khVar.f191668s.setVisibility(8);
                return;
            } else {
                khVar.f191668s.setVisibility(0);
                khVar.f191668s.setText(aVar.f347171k);
                return;
            }
        }
        khVar.f191668s.setVisibility(0);
        String strReplace = aVar.f347168h.replace("$button$", aVar.f347169i);
        SpannableString spannableString = new SpannableString(strReplace);
        bh bhVar = new bh(1, null, qVar, aVar, khVar, aVar.f347170j, cVar);
        int iIndexOf = strReplace.indexOf(aVar.f347169i);
        int length = aVar.f347169i.length() + iIndexOf;
        if (iIndexOf <= 0 || length <= 0 || iIndexOf >= length) {
            khVar.f191668s.setVisibility(8);
            return;
        }
        spannableString.setSpan(bhVar, iIndexOf, length, 17);
        khVar.f191668s.setMovementMethod(LinkMovementMethod.getInstance());
        khVar.f191668s.setText(spannableString);
    }

    public static void c(StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent, rn0.q qVar) {
        rn0.a aVar;
        String string;
        if (startAppBrandUIFromOuterEvent == null || qVar == null || (aVar = (rn0.a) qVar.x(rn0.a.class)) == null) {
            return;
        }
        boolean z16 = aVar.f347183w;
        try {
            new JSONObject();
            string = new JSONObject().put("isPrivateMessage", z16).toString();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WeAppPrivateMessageNativeExtraData", e16, "", new Object[0]);
            string = "{}";
        }
        startAppBrandUIFromOuterEvent.f52195g.G = string;
    }

    public static void d(nx4.c cVar, rn0.q qVar) {
        vn0.e eVarDa = ((ca1.k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).da(qVar.f347450l2);
        if (eVarDa == null || eVarDa.field_msgType == 0) {
            fl.c1 c1Var = fl.c1.DEFAULT;
            fl.d1 d1Var = fl.d1.DEFAULT;
            if (eVarDa != null) {
                int i16 = eVarDa.field_msgState;
                if (i16 == 1) {
                    c1Var = fl.c1.DONE;
                } else if (i16 == 0) {
                    c1Var = fl.c1.DOING;
                }
                int i17 = eVarDa.field_btnState;
                if (i17 == 2) {
                    d1Var = fl.d1.SUBSCRIBE;
                } else if (i17 == 0 || i17 == 1) {
                    d1Var = fl.d1.NOTSUBSCRIBE;
                }
            }
            rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
            int i18 = aVar != null ? aVar.f347164d : 0;
            WxaUpdatableMsgReportStruct wxaUpdatableMsgReportStruct = new WxaUpdatableMsgReportStruct();
            wxaUpdatableMsgReportStruct.f60144d = wxaUpdatableMsgReportStruct.b("AppId", qVar.f347434h2, true);
            wxaUpdatableMsgReportStruct.f60145e = wxaUpdatableMsgReportStruct.b("PageId", qVar.f347426f2, true);
            wxaUpdatableMsgReportStruct.f60147g = wxaUpdatableMsgReportStruct.b("ShareTicket", qVar.f347450l2, true);
            wxaUpdatableMsgReportStruct.f60148h = wxaUpdatableMsgReportStruct.b("ChattingId", cVar.v(), true);
            wxaUpdatableMsgReportStruct.f60149i = cVar.B() ? fl.b1.YES : fl.b1.NO;
            wxaUpdatableMsgReportStruct.f60150j = fl.a1.CLICKAPPMSG;
            wxaUpdatableMsgReportStruct.f60151k = 0L;
            wxaUpdatableMsgReportStruct.f60152l = wxaUpdatableMsgReportStruct.b("SceneNote", "", true);
            wxaUpdatableMsgReportStruct.f60155o = fl.z0.a(i18 + 1000);
            wxaUpdatableMsgReportStruct.f60146f = wxaUpdatableMsgReportStruct.i();
            wxaUpdatableMsgReportStruct.f60153m = c1Var;
            wxaUpdatableMsgReportStruct.f60154n = d1Var;
            wxaUpdatableMsgReportStruct.k();
        }
    }
}
