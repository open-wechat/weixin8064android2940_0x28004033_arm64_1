package dq;

import wq4.zv4;

/* loaded from: classes10.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f215357d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var) {
        super(1);
        this.f215357d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        zv4 zv4Var = (zv4) obj;
        if (zv4Var != null) {
            i0 i0Var = this.f215357d;
            zv4 zv4Var2 = i0Var.f215362c;
            if (kotlin.jvm.internal.o.b(zv4Var2 != null ? Integer.valueOf(zv4Var2.f416409d) : null, Integer.valueOf(zv4Var.f416409d))) {
                i0Var.f215362c = zv4Var;
                i0Var.f215364e = true;
            }
        }
        return oh5.f0.f319900a;
    }
}
