package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class gn extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f126472a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pn f126473b;

    public gn(pn pnVar) {
        this.f126473b = pnVar;
    }

    @Override // s65.o3
    public void a(int i16) {
        if (!this.f126472a || i16 <= 0) {
            return;
        }
        this.f126472a = false;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new en(this.f126473b));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f126473b.J3(false);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        ((rd5.t0) rd5.t0.f344539d).g(new fn(this.f126473b));
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f126473b.J3(false);
    }
}
