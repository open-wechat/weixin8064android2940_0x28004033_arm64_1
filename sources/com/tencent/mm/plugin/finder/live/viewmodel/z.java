package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import wq4.m86;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f111080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f111081e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a1 a1Var, String str) {
        super(0);
        this.f111080d = a1Var;
        this.f111081e = str;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zV;
        String string;
        StringBuilder sb6 = new StringBuilder("jumpGame ");
        a1 a1Var = this.f111080d;
        zw2 zw2Var = a1Var.f110476w;
        sb6.append(zw2Var != null ? zw2Var.getString(4) : null);
        sb6.append(", ");
        zw2 zw2Var2 = a1Var.f110476w;
        sb6.append(zw2Var2 != null ? zw2Var2.getString(0) : null);
        sb6.append(", ");
        String str = this.f111081e;
        sb6.append(str);
        String string2 = sb6.toString();
        String str2 = a1Var.f110460d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string2, null);
        String strR = wk5.i0.r(wk5.i0.r(str, "=", "%3d", false), "&", "%26", false);
        String strConcat = "JUNMFORM_Pandora_WeChatLive_ShiPinHao_".concat(strR);
        m86 m86Var = a1Var.f110477x;
        if (m86Var != null && (string = m86Var.getString(4)) != null) {
            strConcat = "JUNMFORM_Pandora_WeChatLive_ShiPinHao_AuthCode_" + string + "_Start_" + strR;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "jumpGame buff:" + strConcat, null);
        WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
        wXAppExtendObject.extInfo = strConcat;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        wXMediaMessage.messageExt = strConcat;
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str3 = a1Var.f110473t;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarH = com.tencent.mm.pluginsdk.model.app.w.h(str3, Integer.MAX_VALUE);
        StringBuilder sb7 = new StringBuilder("jumpGame, openId:");
        sb7.append(mVarH != null ? mVarH.field_openId : null);
        sb7.append(", appInfo:");
        sb7.append(mVarH == null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
        q0 q0Var = new q0(a1Var);
        m86 m86Var2 = a1Var.f110477x;
        if ((m86Var2 != null && m86Var2.getInteger(2) == 1) || a1Var.A) {
            String str4 = mVarH.field_packageName;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = str4;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "jumpGame without openId, pkg:".concat(str5), null);
            ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
            Activity context = a1Var.getContext();
            String str6 = a1Var.f110473t;
            Bundle bundle = new Bundle();
            ((cs.c) i0Var2).getClass();
            zV = com.tencent.mm.pluginsdk.model.app.w.v(context, str5, wXMediaMessage, str6, "", 2, q0Var, bundle);
        } else {
            zV = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ma(a1Var.getContext(), a1Var.f110473t, wXMediaMessage, 2, q0Var, new Bundle());
        }
        if (!zV) {
            com.tencent.mm.sdk.platformtools.m2.s(str2, "launchAppByWeChat failed, request and toast", null);
            ds.i0 i0Var3 = (ds.i0) bv4.n0.c(ds.i0.class);
            String str7 = a1Var.f110473t;
            zw2 zw2Var3 = a1Var.f110476w;
            ((cs.c) i0Var3).sa(str7, zw2Var3 != null ? zw2Var3.getString(4) : null, null);
            tw4.u7.makeText(a1Var.getContext(), R.string.dgq, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
