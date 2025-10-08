package bf;

import rx.schedulers.Schedulers;

/* loaded from: classes8.dex */
public final class b1 implements tn5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f14861a;

    public b1(c1 c1Var) {
        this.f14861a = c1Var;
    }

    @Override // tn5.e
    public Object call(Object obj) {
        return Schedulers.from(this.f14861a.f14875k);
    }
}
