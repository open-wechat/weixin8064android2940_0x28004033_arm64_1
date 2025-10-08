package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes.dex */
public final class x1 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ y1 f75311a;

    /* renamed from: b */
    public final /* synthetic */ t8 f75312b;

    /* renamed from: c */
    public final /* synthetic */ int f75313c;

    public x1(y1 y1Var, t8 t8Var, int i16) {
        this.f75311a = y1Var;
        this.f75312b = t8Var;
        this.f75313c = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        y1 y1Var = this.f75311a;
        if (y1Var.f75329g != i16) {
            return false;
        }
        y1.C(y1Var, intent, this.f75312b, this.f75313c, i17);
        return true;
    }
}
