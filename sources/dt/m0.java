package dt;

import android.content.Context;
import android.view.View;
import com.tencent.mm.storage.d3;
import pp2.f5;

/* loaded from: classes7.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f215887d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(s0 s0Var) {
        super(2);
        this.f215887d = s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        View v16 = (View) obj;
        rs.b item = (rs.b) obj2;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        xn4.k kVarW = item.f348870e.w();
        if (kVarW != null) {
            int i16 = d3.E4(this.f215887d.f215885e.t()) ? 3 : 2;
            int iS = kVarW.s();
            b32.a1 a1Var = b32.a1.f11528a;
            if (iS != 0) {
                ((f5) bv4.n0.c(f5.class)).getClass();
                Context context = v16.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                a1Var.r(context, ft.d.a(kVarW), i16);
            } else {
                ((f5) bv4.n0.c(f5.class)).getClass();
                Context context2 = v16.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                a1Var.l(context2, ft.d.a(kVarW), i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
