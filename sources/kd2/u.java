package kd2;

import com.tencent.mm.sdk.platformtools.m2;
import i62.u0;
import wq4.c62;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f288489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f288490e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(u0 u0Var, g0 g0Var) {
        super(4);
        this.f288489d = u0Var;
        this.f288490e = g0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if ((iIntValue != 0 || iIntValue2 != 0) && iIntValue2 != -200008) {
            return new i(iIntValue2);
        }
        c62 c62VarO = this.f288489d.O();
        m2.j(this.f288490e.f288471d, "prepareLive,is verify:" + c62VarO.getBoolean(1), null);
        return !c62VarO.getBoolean(1) ? new j(c62VarO) : new k();
    }
}
