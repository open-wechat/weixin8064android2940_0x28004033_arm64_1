package vs;

import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;
import xn4.g0;
import xn4.x;

/* loaded from: classes7.dex */
public final class h extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String string;
        String string2;
        String strO;
        String path;
        String strS;
        String string3;
        String string4;
        String string5;
        String string6;
        xn4.c cVar;
        fn4.c cVar2;
        fn4.c cVar3;
        String strP;
        fn4.c cVar4;
        fn4.c cVar5;
        fn4.c cVar6;
        fn4.c cVar7;
        fn4.c cVar8;
        fn4.c cVar9;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar10 = new qn4.c();
        cVar10.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar10.m();
        int iK = (bVarM == null || (cVar9 = (fn4.c) bVarM.getCustom(bVarM.f17155e + 62)) == null) ? 0 : cVar9.k();
        int i16 = recordDataItem.f329097d;
        if (iK > 0) {
            recordDataItem.set(i16 + 2, 1);
            String strJ = a3.j(R.string.f46476wz);
            o.f(strJ, "getString(...)");
            recordDataItem.set(i16 + 1, strJ);
        } else {
            bn4.b bVarM2 = cVar10.m();
            String str = "";
            if (bVarM2 == null || (string = bVarM2.getString(bVarM2.f437858d + 2)) == null) {
                string = "";
            }
            recordDataItem.set(i16 + 0, string);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(a3.j(R.string.f46561za));
            sb6.append(' ');
            bn4.b bVarM3 = cVar10.m();
            if (bVarM3 == null || (string2 = bVarM3.getString(bVarM3.f437858d + 2)) == null) {
                string2 = "";
            }
            sb6.append(string2);
            recordDataItem.set(i16 + 1, sb6.toString());
            recordDataItem.set(i16 + 2, 36);
            x xVar = new x();
            bn4.b bVarM4 = cVar10.m();
            if (bVarM4 == null || (cVar8 = (fn4.c) bVarM4.getCustom(bVarM4.f17155e + 62)) == null || (strO = cVar8.o()) == null) {
                strO = "";
            }
            xVar.p(strO);
            bn4.b bVarM5 = cVar10.m();
            if (bVarM5 == null || (cVar7 = (fn4.c) bVarM5.getCustom(bVarM5.f17155e + 62)) == null || (path = cVar7.getPath()) == null) {
                path = "";
            }
            xVar.u(path);
            bn4.b bVarM6 = cVar10.m();
            if (bVarM6 == null || (cVar6 = (fn4.c) bVarM6.getCustom(bVarM6.f17155e + 62)) == null || (strS = cVar6.s()) == null) {
                strS = "";
            }
            xVar.w(strS);
            bn4.b bVarM7 = cVar10.m();
            xVar.y((bVarM7 == null || (cVar5 = (fn4.c) bVarM7.getCustom(bVarM7.f17155e + 62)) == null) ? 0 : cVar5.u());
            bn4.b bVarM8 = cVar10.m();
            xVar.r((bVarM8 == null || (cVar4 = (fn4.c) bVarM8.getCustom(bVarM8.f17155e + 62)) == null) ? 0 : cVar4.m());
            if (qy1.d.g().c(new RepairerConfigMvvmItem_AskShare()) == 1) {
                bn4.b bVarM9 = cVar10.m();
                fn4.e eVarR = null;
                if (bVarM9 == null || (cVar3 = (fn4.c) bVarM9.getCustom(bVarM9.f17155e + 62)) == null || (strP = cVar3.p()) == null) {
                    cVar = null;
                } else {
                    cVar = new xn4.c();
                    try {
                        JSONObject jSONObject = new JSONObject(strP);
                        cVar.r(jSONObject.optString(DownloadInfo.CONTENTTYPE));
                        cVar.w(jSONObject.optString("subSource"));
                        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        o.f(strOptString, "optString(...)");
                        cVar.y(strOptString);
                        cVar.x(jSONObject.optString("thumbUrl"));
                        String strOptString2 = jSONObject.optString("ratioType");
                        o.f(strOptString2, "optString(...)");
                        cVar.u(strOptString2);
                        cVar.s(jSONObject.optInt("count"));
                        cVar.t(jSONObject.optInt("duration"));
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.AppMsg.LiteAppRecordBuildXmlApi", e16.getMessage(), null);
                        cVar = new xn4.c();
                    }
                }
                xVar.s(cVar);
                bn4.b bVarM10 = cVar10.m();
                if (bVarM10 != null && (cVar2 = (fn4.c) bVarM10.getCustom(bVarM10.f17155e + 62)) != null) {
                    eVarR = cVar2.r();
                }
                xVar.t(eVarR);
            }
            recordDataItem.J0(xVar);
            g0 g0Var = new g0();
            bn4.b bVarM11 = cVar10.m();
            if (bVarM11 == null || (string3 = bVarM11.getString(bVarM11.f437858d + 2)) == null) {
                string3 = "";
            }
            g0Var.B(string3);
            bn4.b bVarM12 = cVar10.m();
            if (bVarM12 == null || (string4 = bVarM12.getString(bVarM12.f437858d + 3)) == null) {
                string4 = "";
            }
            g0Var.t(string4);
            bn4.b bVarM13 = cVar10.m();
            if (bVarM13 == null || (string5 = bVarM13.getString(bVarM13.f17155e + 14)) == null) {
                string5 = "";
            }
            g0Var.A(string5);
            bn4.b bVarM14 = cVar10.m();
            g0Var.w(bVarM14 != null ? bVarM14.getInteger(bVarM14.f17155e + 1) : 0);
            if ((!n0.K(g0Var.getTitle())) || (!n0.K(g0Var.k())) || (!n0.K(g0Var.r())) || g0Var.o() != 0) {
                g0Var.y(1);
            }
            recordDataItem.o1(g0Var);
            bn4.b bVarM15 = cVar10.m();
            if (bVarM15 != null && (string6 = bVarM15.getString(bVarM15.f437858d + 9)) != null) {
                str = string6;
            }
            recordDataItem.I0(str);
        }
        return true;
    }
}
