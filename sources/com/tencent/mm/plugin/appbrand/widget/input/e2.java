package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes12.dex */
public class e2 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86163a;

    public e2(g2 g2Var, int i16) {
        this.f86163a = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.h2
    public void a(j2 j2Var) {
        int height = j2Var.getHeight();
        int i16 = this.f86163a;
        if (height != i16) {
            j2Var.d(i16);
        }
    }
}
