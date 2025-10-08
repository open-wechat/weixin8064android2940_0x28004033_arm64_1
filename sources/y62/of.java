package y62;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import wq4.m86;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class of extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ag f431416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f431417e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of(ag agVar, String str) {
        super(0);
        this.f431416d = agVar;
        this.f431417e = str;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        boolean zV;
        zw2 zw2Var;
        String string2;
        String string3;
        zw2 zw2Var2;
        zw2 zw2Var3;
        zw2 zw2Var4;
        zw2 zw2Var5;
        String string4;
        zw2 zw2Var6;
        zw2 zw2Var7;
        StringBuilder sb6 = new StringBuilder("jumpGame ");
        ag agVar = this.f431416d;
        ny2 ny2VarQ3 = agVar.Q3();
        sb6.append((ny2VarQ3 == null || (zw2Var7 = (zw2) ny2VarQ3.getCustom(1)) == null) ? null : zw2Var7.getString(4));
        sb6.append(", ");
        ny2 ny2VarQ32 = agVar.Q3();
        sb6.append((ny2VarQ32 == null || (zw2Var6 = (zw2) ny2VarQ32.getCustom(1)) == null) ? null : zw2Var6.getString(0));
        sb6.append(", ");
        String str = this.f431417e;
        sb6.append(str);
        String string5 = sb6.toString();
        String str2 = agVar.f430229m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string5, null);
        String strR = wk5.i0.r(wk5.i0.r(str, "=", "%3d", false), "&", "%26", false);
        String strConcat = "JUNMFORM_Pandora_WeChatLive_ShiPinHao_".concat(strR);
        m86 m86VarS3 = agVar.S3();
        if (m86VarS3 != null && (string4 = m86VarS3.getString(4)) != null) {
            strConcat = "JUNMFORM_Pandora_WeChatLive_ShiPinHao_AuthCode_" + string4 + "_Start_" + strR;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "jumpGame buff:" + strConcat, null);
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = strConcat;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = strConcat;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        ny2 ny2VarQ33 = agVar.Q3();
        if (ny2VarQ33 == null || (zw2Var5 = (zw2) ny2VarQ33.getCustom(1)) == null || (string = zw2Var5.getString(0)) == null) {
            string = "";
        }
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(string, Integer.MAX_VALUE);
        StringBuilder sb7 = new StringBuilder("jumpGame, openId:");
        sb7.append(mVarH != null ? mVarH.field_openId : null);
        sb7.append(", appInfo:");
        sb7.append(mVarH == null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
        wf wfVar = new wf(agVar);
        m86 m86VarS32 = agVar.S3();
        if ((m86VarS32 != null && m86VarS32.getInteger(2) == 1) || agVar.f430230n) {
            String str3 = mVarH.field_packageName;
            String str4 = str3 == null ? "" : str3;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "jumpGame without openId, pkg:".concat(str4), null);
            ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
            Context contextB3 = agVar.B3();
            ny2 ny2VarQ34 = agVar.Q3();
            String string6 = (ny2VarQ34 == null || (zw2Var = (zw2) ny2VarQ34.getCustom(1)) == null) ? null : zw2Var.getString(0);
            Bundle bundle = new Bundle();
            ((cs.c) i0Var2).getClass();
            zV = com.tencent.mm.pluginsdk.model.app.w.v(contextB3, str4, wXMediaMessage, string6, "", 2, wfVar, bundle);
        } else {
            ds.i0 i0Var3 = (ds.i0) bv4.n0.c(ds.i0.class);
            Context contextB32 = agVar.B3();
            ny2 ny2VarQ35 = agVar.Q3();
            zV = ((cs.c) i0Var3).Ma(contextB32, (ny2VarQ35 == null || (zw2Var4 = (zw2) ny2VarQ35.getCustom(1)) == null) ? null : zw2Var4.getString(0), wXMediaMessage, 2, wfVar, new Bundle());
        }
        if (!zV) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "launchAppByWeChat failed, request and toast", null);
            ds.i0 i0Var4 = (ds.i0) bv4.n0.c(ds.i0.class);
            ny2 ny2VarQ36 = agVar.Q3();
            if (ny2VarQ36 == null || (zw2Var3 = (zw2) ny2VarQ36.getCustom(1)) == null || (string2 = zw2Var3.getString(0)) == null) {
                string2 = "";
            }
            ny2 ny2VarQ37 = agVar.Q3();
            if (ny2VarQ37 == null || (zw2Var2 = (zw2) ny2VarQ37.getCustom(1)) == null || (string3 = zw2Var2.getString(4)) == null) {
                string3 = "";
            }
            ((cs.c) i0Var4).sa(string2, string3, null);
            tw4.u7.makeText(agVar.B3(), R.string.dgq, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
