package androidx.lifecycle;

/* loaded from: classes6.dex */
public final class a1 implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f7275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0.a f7276e;

    public a1(i0 i0Var, o0.a aVar) {
        this.f7275d = i0Var;
        this.f7276e = aVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f7275d.setValue(this.f7276e.apply(obj));
    }
}
