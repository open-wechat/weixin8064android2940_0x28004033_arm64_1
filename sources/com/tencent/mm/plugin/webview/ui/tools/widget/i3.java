package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177103d;

    /* renamed from: e */
    public final /* synthetic */ long f177104e;

    /* renamed from: f */
    public final /* synthetic */ int f177105f;

    /* renamed from: g */
    public final /* synthetic */ float f177106g;

    /* renamed from: h */
    public final /* synthetic */ o3 f177107h;

    public i3(o3 o3Var, String str, long j16, int i16, float f16) {
        this.f177107h = o3Var;
        this.f177103d = str;
        this.f177104e = j16;
        this.f177105f = i16;
        this.f177106g = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        o3 o3Var = this.f177107h;
        t3 t3Var = o3Var.f177313f;
        if (t3Var.f177374g == null || (vVar = t3Var.f177372e) == null || !vVar.c().f(42)) {
            return;
        }
        o3Var.f177313f.f177374g.A(this.f177103d, this.f177104e, this.f177105f, this.f177106g);
    }
}
