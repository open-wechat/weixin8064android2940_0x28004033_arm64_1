package p62;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z3 f325215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(z3 z3Var) {
        super(1);
        this.f325215d = z3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        z3 z3Var = this.f325215d;
        z3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(z3Var.f325259g, "handleRecvLuckyMoneyErr errCode:" + iIntValue, null);
        aj0.c cVar = z3Var.f325257e;
        if (iIntValue == 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_FINDER_BOTTOM_TIP_SCENE", 1);
            cVar.statusChange(aj0.b.M3, bundle);
        } else if (iIntValue == 2) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("PARAM_FINDER_BOTTOM_TIP_SCENE", 2);
            cVar.statusChange(aj0.b.M3, bundle2);
        }
        return oh5.f0.f319900a;
    }
}
