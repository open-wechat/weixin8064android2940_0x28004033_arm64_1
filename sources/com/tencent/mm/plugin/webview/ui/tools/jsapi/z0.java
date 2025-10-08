package com.tencent.mm.plugin.webview.ui.tools.jsapi;

/* loaded from: classes.dex */
public class z0 implements xp4.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175495b;

    public z0(y0 y0Var, gj4.y2 y2Var) {
        this.f175495b = y0Var;
        this.f175494a = y2Var;
    }

    @Override // xp4.m3
    public void a(int i16) {
        gj4.y2 y2Var = this.f175494a;
        y0 y0Var = this.f175495b;
        if (i16 == -2) {
            y0Var.j5(y2Var, "quickly_add_contact:added", null);
            return;
        }
        if (i16 == -1) {
            y0Var.j5(y2Var, "quickly_add_contact:fail", null);
            return;
        }
        if (i16 == 0) {
            y0Var.j5(y2Var, "quickly_add_contact:cancel", null);
        } else if (i16 != 1) {
            y0Var.j5(y2Var, "quickly_add_contact:fail", null);
        } else {
            y0Var.j5(y2Var, "quickly_add_contact:ok", null);
        }
    }
}
