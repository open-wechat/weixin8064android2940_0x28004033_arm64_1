package j35;

import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.ay4;
import wq4.zx4;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f276534d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str) {
        super(1);
        this.f276534d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strD;
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.d0)) {
            x25.d0 d0Var = (x25.d0) dVar;
            e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.f276534d);
            ay4 ay4Var = new ay4();
            Iterator it = ((ArrayList) zu4.e.f447591a.f(d0Var.f419585b)).iterator();
            while (it.hasNext()) {
                d3 d3Var = (d3) it.next();
                LinkedList linkedList = ay4Var.f395168d;
                zx4 zx4Var = new zx4();
                zx4Var.f416454d = d3Var.h1();
                zx4Var.f416456f = v25.b.f377975g.c(d3Var, e2VarG0);
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                q0 q0VarQ0 = b1.ma().q0(d3Var.h1());
                if (q0VarQ0 == null || (strD = q0VarQ0.d()) == null) {
                    strD = "";
                }
                zx4Var.f416455e = strD;
                linkedList.add(zx4Var);
            }
            d0Var.f233568a = new x25.e0(ay4Var);
        }
        return oh5.f0.f319900a;
    }
}
