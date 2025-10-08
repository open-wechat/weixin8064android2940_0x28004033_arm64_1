package ei0;

import android.view.Surface;

/* loaded from: classes13.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f221385d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(i1 i1Var) {
        super(1);
        this.f221385d = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ri0.z0 it = (ri0.z0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Surface surface = it.f346299k;
        i1 i1Var = this.f221385d;
        if (surface != null) {
            i1Var.f221428d = surface;
        }
        it.f346298j = new a1(it, i1Var);
        return oh5.f0.f319900a;
    }
}
