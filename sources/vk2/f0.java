package vk2;

import wq4.cu2;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f383761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cu2 f383762f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f383763g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f383764h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(l1 l1Var, int i16, cu2 cu2Var, int i17, Object obj) {
        super(0);
        this.f383760d = l1Var;
        this.f383761e = i16;
        this.f383762f = cu2Var;
        this.f383763g = i17;
        this.f383764h = obj;
    }

    @Override // di5.a
    public Object invoke() {
        l1 l1Var = this.f383760d;
        l1Var.f383829p.set(this.f383761e, new qd2.m0(this.f383762f));
        l1Var.notifyItemChanged(this.f383763g, this.f383764h);
        return oh5.f0.f319900a;
    }
}
