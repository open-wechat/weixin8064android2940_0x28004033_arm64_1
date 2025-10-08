package k32;

import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import java.util.List;
import wq4.ly0;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n f286032d = new n();

    public n() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        ly0 ly0Var;
        LinkedList list;
        int iA = j42.y.a(j42.y.d(4));
        cl2.d0 d0Var = cl2.e0.f24667a;
        d0Var.l(iA);
        LinkedList list2 = cl2.e0.f24671e.a(iA).f24663c.getList(0);
        if (list2 != null && (ly0Var = (ly0) ph5.n0.Y(list2, 0)) != null && (list = ly0Var.getList(0)) != null) {
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            ah0.v.c0(list, new cl2.x(7, c0Var));
            if (c0Var.f292771d) {
                d0Var.b(cl2.e0.f24671e.a(iA));
            }
        }
        d05.u uVar = d05.u.f207372a;
        List list3 = ((to2.l0) uVar.e(w6.class).a(to2.l0.class)).A3(4).f366220c;
        kotlin.jvm.internal.o.f(list3, "<get-lastDataList>(...)");
        if (ah0.v.b0(list3, m.f286030d)) {
            q.f286040e.getClass();
            m2.j(q.f286041f, "clean lastExitPosition", null);
            ((to2.l0) uVar.e(w6.class).a(to2.l0.class)).A3(4).f366222e = 0;
        }
        return oh5.f0.f319900a;
    }
}
