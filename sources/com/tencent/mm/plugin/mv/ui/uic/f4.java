package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes10.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f142310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa3.q f142312f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(h4 h4Var, int i16, xa3.q qVar) {
        super(1);
        this.f142310d = h4Var;
        this.f142311e = i16;
        this.f142312f = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xa3.w animationInfo = (xa3.w) obj;
        kotlin.jvm.internal.o.g(animationInfo, "animationInfo");
        g3 g3Var = this.f142310d.f142356r;
        if (g3Var != null) {
            ((bb3.c0) g3Var).a(this.f142311e, this.f142312f, true, animationInfo);
        }
        return oh5.f0.f319900a;
    }
}
