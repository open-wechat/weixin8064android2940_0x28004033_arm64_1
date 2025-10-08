package bk2;

import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class q1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f16770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f16771e;

    public q1(di5.a aVar, u1 u1Var) {
        this.f16770d = aVar;
        this.f16771e = u1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f16770d.invoke();
        q2 q2Var = this.f16771e.f16796r;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }
}
