package ax4;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import di5.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.kc;
import oh5.f0;
import ph5.g0;
import rg0.j1;
import rt.a0;
import wq4.ay4;
import wq4.zx4;
import x25.d0;
import x25.e0;
import x25.l0;

/* loaded from: classes.dex */
public final class i extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10285d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, k kVar) {
        super(1);
        this.f10285d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String strD;
        f0 f0Var;
        l0 state = (l0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        f0 f0Var2 = f0.f319900a;
        if (dVar != null && (dVar instanceof d0)) {
            d0 d0Var = (d0) dVar;
            e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(this.f10285d);
            ay4 ay4Var = new ay4();
            Iterator it = ((ArrayList) zu4.e.f447591a.f(d0Var.f419585b)).iterator();
            while (it.hasNext()) {
                d3 d3Var = (d3) it.next();
                LinkedList linkedList = ay4Var.f395168d;
                zx4 zx4Var = new zx4();
                zx4Var.f416454d = d3Var.h1();
                zx4Var.f416456f = v25.b.f377975g.c(d3Var, e2VarG0);
                ((w) ((a0) n0.c(a0.class))).getClass();
                q0 q0VarQ0 = b1.ma().q0(d3Var.h1());
                if (q0VarQ0 == null || (strD = q0VarQ0.d()) == null) {
                    strD = "";
                }
                zx4Var.f416455e = strD;
                HashMap map = state.f419619x;
                Long l16 = (Long) map.get(d3Var.h1());
                f0 f0Var3 = null;
                if (l16 != null) {
                    zx4Var.f416457g = l16.longValue();
                    f0Var = f0Var2;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    Long l17 = (Long) map.get(zx4Var.f416454d);
                    if (l17 != null) {
                        zx4Var.f416457g = l17.longValue();
                        f0Var3 = f0Var2;
                    }
                    if (f0Var3 == null) {
                        zx4Var.f416457g = kc.c();
                    }
                }
                linkedList.add(zx4Var);
                if (linkedList.size() > 1) {
                    g0.t(linkedList, new h());
                }
            }
            d0Var.f233568a = new e0(ay4Var);
        }
        return f0Var2;
    }
}
