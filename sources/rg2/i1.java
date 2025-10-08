package rg2;

import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(z1 z1Var) {
        super(2);
        this.f345712d = z1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        Fragment fragment = this.f345712d.f345865b;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        t2 t2Var = (t2) d05.z.f207384a.b(fragment).a(t2.class);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "startRequestCgi", null);
        t2Var.J3(iIntValue, iIntValue2);
        t2Var.K3(iIntValue, iIntValue2);
        return oh5.f0.f319900a;
    }
}
