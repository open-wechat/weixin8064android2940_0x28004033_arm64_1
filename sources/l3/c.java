package l3;

import j1.a2;

/* loaded from: classes12.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f295409d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f295410e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f295411f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f295412g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i3.s f295413h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b0 b0Var, di5.a aVar, g0 g0Var, String str, i3.s sVar) {
        super(1);
        this.f295409d = b0Var;
        this.f295410e = aVar;
        this.f295411f = g0Var;
        this.f295412g = str;
        this.f295413h = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        b0 b0Var = this.f295409d;
        b0Var.f295401s.addView(b0Var, b0Var.f295402t);
        b0Var.l(this.f295410e, this.f295411f, this.f295412g, this.f295413h);
        return new b(b0Var);
    }
}
