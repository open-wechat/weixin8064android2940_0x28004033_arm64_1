package y62;

/* loaded from: classes3.dex */
public final class d7 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f430442d;

    public d7(j7 j7Var) {
        this.f430442d = j7Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        j7 j7Var = this.f430442d;
        if (zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "[hideViewSelf] liveBubbleShowStatusLiveData", null);
            ct ctVar = (ct) j7Var.controller(ct.class);
            if (ctVar != null) {
                ctVar.P3(j7Var);
                return;
            }
            return;
        }
        if (ph5.c0.i(y5.f432235i, y5.f432236m).contains(j7Var.f430985u1)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "[tryToShow] liveBubbleShowStatusLiveData", null);
        ct ctVar2 = (ct) j7Var.controller(ct.class);
        if (ctVar2 != null) {
            ctVar2.R3(j7Var);
        }
    }
}
