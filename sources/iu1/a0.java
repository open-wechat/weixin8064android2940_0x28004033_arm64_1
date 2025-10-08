package iu1;

import b1.r1;
import j1.d5;

/* loaded from: classes6.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d5 f272454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f272455e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(d5 d5Var, r1 r1Var) {
        super(0);
        this.f272454d = d5Var;
        this.f272455e = r1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new oh5.l(this.f272454d.getValue(), Integer.valueOf(this.f272455e.f().a()));
    }
}
