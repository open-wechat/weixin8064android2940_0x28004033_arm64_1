package c24;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f19197d;

    /* renamed from: e */
    public final /* synthetic */ m f19198e;

    /* renamed from: f */
    public final /* synthetic */ b0 f19199f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(m mVar, m mVar2, b0 b0Var) {
        super(0);
        this.f19197d = mVar;
        this.f19198e = mVar2;
        this.f19199f = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f19199f;
        m mVar = this.f19197d;
        if (mVar != null) {
            b0Var.p(mVar);
        }
        m mVar2 = this.f19198e;
        if (mVar2 != null) {
            b0Var.f19115o.add(mVar2);
        }
        b0Var.n();
        return oh5.f0.f319900a;
    }
}
