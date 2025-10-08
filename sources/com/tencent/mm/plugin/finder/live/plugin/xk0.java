package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class xk0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cl0 f109029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f109030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f109031f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f109032g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f109033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ pn f109034i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ wk0 f109035m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk0(cl0 cl0Var, String str, boolean z16, int i16, String str2, pn pnVar, wk0 wk0Var) {
        super(0);
        this.f109029d = cl0Var;
        this.f109030e = str;
        this.f109031f = z16;
        this.f109032g = i16;
        this.f109033h = str2;
        this.f109034i = pnVar;
        this.f109035m = wk0Var;
    }

    @Override // di5.a
    public Object invoke() {
        cl0 cl0Var = this.f109029d;
        int i16 = cl0Var.f106256f + 1;
        cl0Var.f106256f = i16;
        rn rnVar = no.f107592y0;
        String str = this.f109030e;
        boolean z16 = this.f109031f;
        int i17 = this.f109032g;
        rnVar.a(str, z16 ? i17 : i16, this.f109033h, z16 ? i17 : 1, z16, this.f109034i, ph5.b0.c(this.f109035m));
        return oh5.f0.f319900a;
    }
}
