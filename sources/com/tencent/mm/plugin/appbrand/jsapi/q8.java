package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import java.util.Map;

/* loaded from: classes.dex */
public class q8 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ c0 f77969a;

    /* renamed from: b */
    public final /* synthetic */ int f77970b;

    /* renamed from: c */
    public final /* synthetic */ r8 f77971c;

    public q8(r8 r8Var, c0 c0Var, int i16) {
        this.f77971c = r8Var;
        this.f77969a = c0Var;
        this.f77970b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        Map mapA;
        r8 r8Var = this.f77971c;
        if (i16 != (r8Var.hashCode() & 65535)) {
            return false;
        }
        int i18 = this.f77970b;
        c0 c0Var = this.f77969a;
        if (i17 == -1 && intent != null && (mapA = e.a(intent)) != null) {
            c0Var.a(i18, r8Var.r("ok", mapA));
            return true;
        }
        if (i17 == 0) {
            c0Var.a(i18, r8Var.o("cancel"));
            return true;
        }
        c0Var.a(i18, r8Var.o("fail"));
        return true;
    }
}
