package u81;

import rx.schedulers.Schedulers;

/* loaded from: classes8.dex */
public final class i1 implements tn5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f371356a;

    public i1(k1 k1Var) {
        this.f371356a = k1Var;
    }

    @Override // tn5.e
    public Object call(Object obj) {
        return Schedulers.from(this.f371356a.f371369a);
    }
}
