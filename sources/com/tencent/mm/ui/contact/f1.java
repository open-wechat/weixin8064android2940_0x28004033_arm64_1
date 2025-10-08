package com.tencent.mm.ui.contact;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.Scopes;

/* loaded from: classes7.dex */
public abstract class f1 {
    public static void a(Context context, com.tencent.mm.storage.d3 d3Var, com.tencent.mm.storage.b8 b8Var, boolean z16, boolean z17, Bundle bundle, String str) {
        if (d3Var == null || b8Var == null || d3Var.h1() == null || d3Var.h1().length() <= 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", d3Var.h1());
        intent.putExtra("Contact_Alias", d3Var.y0());
        intent.putExtra("Contact_Nick", d3Var.k2());
        intent.putExtra("Contact_QuanPin", d3Var.Z0());
        intent.putExtra("Contact_PyInitial", d3Var.Y0());
        intent.putExtra("Contact_Sex", b8Var.f183273o);
        intent.putExtra("Contact_Province", b8Var.f());
        intent.putExtra("Contact_City", b8Var.b());
        intent.putExtra("Contact_Signature", b8Var.f183274p);
        intent.putExtra("Contact_Uin", b8Var.f183268j);
        intent.putExtra("Contact_Mobile_MD5", b8Var.f183266h);
        intent.putExtra("Contact_full_Mobile_MD5", b8Var.f183267i);
        intent.putExtra("Contact_QQNick", b8Var.g());
        intent.putExtra("User_From_Fmessage", true);
        intent.putExtra("Contact_Scene", b8Var.f183265g);
        intent.putExtra("Contact_from_msgType", 40);
        if (z16) {
            intent.putExtra("Contact_ShowUserName", false);
        }
        if (z17) {
            intent.putExtra("Contact_KSnsIFlag", 0);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("verify_gmail", str);
        }
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public static void b(Context context, com.tencent.mm.storage.b8 b8Var, boolean z16, boolean z17, Bundle bundle) {
        if (context == null || b8Var == null) {
            return;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.c2(b8Var.f183259a);
        d3Var.U1(b8Var.c());
        d3Var.W1(b8Var.f183263e);
        d3Var.X1(b8Var.f183262d);
        a(context, d3Var, b8Var, z16, z17, bundle, b8Var.f183282x);
    }

    public static void c(Intent intent, String str) {
        if (intent == null || str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactInfoUtil", "setLocalQQMobile fail, intent = " + intent + ", username = " + str, null);
            return;
        }
        rz0.v1 v1VarH = nz0.k.sa().h(str);
        if (v1VarH != null) {
            intent.putExtra("Contact_Uin", v1VarH.f351030a);
            intent.putExtra("Contact_QQNick", v1VarH.c());
        }
        rz0.a aVarG = nz0.k.aa().g(str);
        if (aVarG != null) {
            intent.putExtra("Contact_Mobile_MD5", aVarG.e());
        }
    }
}
