package ba2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j1 f13764d;

    /* renamed from: e */
    public final /* synthetic */ Context f13765e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var, Context context) {
        super(0);
        this.f13764d = j1Var;
        this.f13765e = context;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f13764d;
        return new q1(j1Var.f13769h.m(), this.f13765e, new h1(j1Var));
    }
}
