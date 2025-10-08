package com.tencent.mm.plugin.finder.live.widget;

import wq4.qx2;

/* loaded from: classes3.dex */
public final class v00 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k20 f113360d;

    /* renamed from: e */
    public final /* synthetic */ x00 f113361e;

    /* renamed from: f */
    public final /* synthetic */ qx2 f113362f;

    /* renamed from: g */
    public final /* synthetic */ boolean f113363g;

    /* renamed from: h */
    public final /* synthetic */ Runnable f113364h;

    public v00(k20 k20Var, x00 x00Var, qx2 qx2Var, boolean z16, Runnable runnable) {
        this.f113360d = k20Var;
        this.f113361e = x00Var;
        this.f113362f = qx2Var;
        this.f113363g = z16;
        this.f113364h = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k20 k20Var = this.f113360d;
        qb2.dd ddVarV0 = k20Var.f112264c.V0();
        x00 x00Var = this.f113361e;
        if (ddVarV0 != null) {
            b00 b00Var = x00Var.f113583a;
            int integer = this.f113362f.getInteger(11);
            com.tencent.mm.plugin.finder.live.plugin.i basePlugin = k20Var.f112264c;
            boolean z16 = this.f113363g;
            u00 u00Var = new u00(k20Var, z16, this.f113364h);
            b00Var.getClass();
            kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
            b00Var.f111295q = integer;
            b00Var.f111296r = basePlugin.V0();
            b00Var.f111297s = basePlugin;
            b00Var.f111294p = z16;
            b00Var.f111293o = u00Var;
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
        if (v1Var != null) {
            v1Var.h(x00Var.f113583a);
        }
    }
}
