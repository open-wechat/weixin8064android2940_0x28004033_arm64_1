package rc2;

/* loaded from: classes3.dex */
public final class l2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f344249d;

    public l2(m2 m2Var) {
        this.f344249d = m2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        m2 m2Var = this.f344249d;
        com.tencent.mm.sdk.platformtools.m2.j(m2Var.f344259f, "folder visible = " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        m2Var.f344257d.setVisibility(bool.booleanValue() ? 0 : 8);
    }
}
