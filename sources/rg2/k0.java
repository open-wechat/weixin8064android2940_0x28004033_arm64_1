package rg2;

import qb2.t9;
import qb2.x9;

/* loaded from: classes9.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ug2.f0 f345726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ug2.f0 f0Var) {
        super(1);
        this.f345726d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x9 selectedOption = (x9) obj;
        kotlin.jvm.internal.o.g(selectedOption, "selectedOption");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "onFirstResponseOptionSelected: " + selectedOption, null);
        try {
            t9 t9Var = this.f345726d.f372845f;
            if (t9Var != null) {
                t9Var.c(selectedOption);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveEntranceFragmentViewCallback", "onFirstResponseOptionSelected: " + e16, null);
        }
        return oh5.f0.f319900a;
    }
}
