package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes6.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f132899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f132900e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1 f132901f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f132902g;

    public y0(c1 c1Var, boolean z16, int i16, b1 b1Var) {
        this.f132902g = c1Var;
        this.f132899d = z16;
        this.f132900e = i16;
        this.f132901f = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f132899d;
        b1 b1Var = this.f132901f;
        if (!z16) {
            b1Var.f132804d.setVisibility(4);
            b1Var.f132803c.setVisibility(8);
            return;
        }
        int i16 = this.f132900e;
        if (i16 <= 0) {
            b1Var.f132804d.setVisibility(4);
            b1Var.f132803c.setVisibility(0);
        } else {
            this.f132902g.d(b1Var.f132804d, i16);
            b1Var.f132803c.setVisibility(4);
        }
    }
}
