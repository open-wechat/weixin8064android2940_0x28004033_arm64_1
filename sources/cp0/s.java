package cp0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class s implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f205019d;

    public s(i1 i1Var) {
        this.f205019d = i1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJTime mJTime = (MJTime) obj;
        i1 i1Var = this.f205019d;
        if (i1Var.G3().A.getValue() != rq0.b7.f347809h) {
            return;
        }
        kotlin.jvm.internal.o.d(mJTime);
        i1Var.n4(mJTime);
    }
}
