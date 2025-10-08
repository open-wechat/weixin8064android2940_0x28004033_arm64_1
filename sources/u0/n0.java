package u0;

import com.tencent.wcdb.FileUtils;
import j1.d5;
import j1.r4;
import j1.u2;
import v0.b2;
import v0.k2;
import v0.p3;
import v0.t2;
import v0.v2;

/* loaded from: classes12.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f368636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f368637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f368638f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f368639g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(k2 k2Var, d5 d5Var, d5 d5Var2, String str) {
        super(3);
        this.f368636d = k2Var;
        this.f368637e = d5Var;
        this.f368638f = d5Var2;
        this.f368639g = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(158379472);
        y0Var.U(1157296644);
        k2 k2Var = this.f368636d;
        boolean zE = y0Var.e(k2Var);
        Object objY = y0Var.y();
        Object obj4 = j1.n.f275719a;
        if (zE || objY == obj4) {
            objY = r4.c(Boolean.FALSE, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        u2 u2Var = (u2) objY;
        Object objB = k2Var.b();
        Object objD = k2Var.d();
        d5 d5Var = this.f368638f;
        d5 d5Var2 = this.f368637e;
        if (objB == objD && !k2Var.e()) {
            u2Var.setValue(Boolean.FALSE);
        } else if (d5Var2.getValue() != null || d5Var.getValue() != null) {
            u2Var.setValue(Boolean.TRUE);
        }
        if (((Boolean) u2Var.getValue()).booleanValue()) {
            k2 k2Var2 = this.f368636d;
            int i16 = i3.m.f266506c;
            v2 v2Var = p3.f377578g;
            y0Var.U(-492369756);
            Object objY2 = y0Var.y();
            if (objY2 == obj4) {
                objY2 = this.f368639g + " slide";
                y0Var.g0(objY2);
            }
            y0Var.o(false);
            b2 b2VarA = t2.a(k2Var2, v2Var, (String) objY2, y0Var, FileUtils.S_IRWXU, 0);
            y0Var.U(1157296644);
            boolean zE2 = y0Var.e(k2Var);
            Object objY3 = y0Var.y();
            if (zE2 || objY3 == obj4) {
                objY3 = new m1(b2VarA, d5Var2, d5Var);
                y0Var.g0(objY3);
            }
            y0Var.o(false);
            composed = composed.p((m1) objY3);
        }
        y0Var.o(false);
        return composed;
    }
}
