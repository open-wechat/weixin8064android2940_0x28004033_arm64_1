package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;
import wq4.lv3;

/* loaded from: classes4.dex */
public class i9 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f79799d = {ht4.l0.getCreateSQLs(h9.f79779p, "LaunchWxaAppPBTable")};

    public i9(ht4.i0 i0Var) {
        super(i0Var, h9.f79779p, "LaunchWxaAppPBTable", gl.c7.f248716g);
    }

    public boolean x0(String str, lv3 lv3Var) {
        if (TextUtils.isEmpty(str) || lv3Var == null) {
            return false;
        }
        h9 h9Var = new h9();
        h9Var.field_appId = str;
        h9Var.field_launchPB = lv3Var;
        return super.replace(h9Var);
    }
}
