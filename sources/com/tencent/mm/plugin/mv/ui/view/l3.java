package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes12.dex */
public final class l3 implements j3 {

    /* renamed from: a */
    public final m3 f143073a;

    /* renamed from: b */
    public final float f143074b;

    /* renamed from: c */
    public final long f143075c;

    /* renamed from: d */
    public int f143076d;

    /* renamed from: e */
    public final Runnable f143077e;

    public l3(m3 viewProvider) {
        kotlin.jvm.internal.o.g(viewProvider, "viewProvider");
        this.f143073a = viewProvider;
        this.f143074b = 200.0f;
        this.f143075c = 5000L;
        this.f143077e = new k3(this);
    }

    public void a() {
        this.f143076d = 0;
        m3 m3Var = this.f143073a;
        ((n3) m3Var).f143092a.removeCallbacks(this.f143077e);
        ((n3) m3Var).f143092a.f142894i.forceFinished(true);
        ((n3) m3Var).f143092a.scrollTo(0, 0);
    }
}
