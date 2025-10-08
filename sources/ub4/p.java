package ub4;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes7.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f371955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar) {
        super(1);
        this.f371955d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        r rVar = this.f371955d;
        if (zBooleanValue) {
            ui3.z.p(rVar.f289929d, ui3.y.f373240r2, null, 2, null);
        } else {
            rVar.C().f372000g.d();
            z zVarC = rVar.C();
            Object systemService = zVarC.getContext().getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(zVarC.getWindowToken(), 0);
            ui3.y yVar = ui3.y.f373236q1;
            ui3.z zVar = rVar.f289929d;
            ui3.z.p(zVar, yVar, null, 2, null);
            ui3.z.p(zVar, ui3.y.f373243s2, null, 2, null);
        }
        return oh5.f0.f319900a;
    }
}
