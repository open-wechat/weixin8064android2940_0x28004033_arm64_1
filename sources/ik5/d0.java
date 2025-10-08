package ik5;

import java.util.LinkedHashMap;
import ph5.q1;

/* loaded from: classes14.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f270701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f270702e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(i0 i0Var, l0 l0Var) {
        super(0);
        this.f270701d = i0Var;
        this.f270702e = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return q1.g(((LinkedHashMap) this.f270701d.f270717a).keySet(), this.f270702e.o());
    }
}
