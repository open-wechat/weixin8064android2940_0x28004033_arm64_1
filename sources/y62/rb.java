package y62;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.PriorityBlockingQueue;
import wq4.pg1;
import wq4.rg1;
import wq4.sg1;

/* loaded from: classes3.dex */
public final class rb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ sg1 f431621d;

    /* renamed from: e */
    public final /* synthetic */ ub f431622e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(sg1 sg1Var, ub ubVar) {
        super(0);
        this.f431621d = sg1Var;
        this.f431622e = ubVar;
    }

    @Override // di5.a
    public Object invoke() {
        sg1 sg1Var = this.f431621d;
        int size = sg1Var.getList(1).size();
        ub ubVar = this.f431622e;
        if (size > 0) {
            qb2.l4 l4Var = (qb2.l4) ((zd2.v0) ubVar.business(zd2.v0.class)).f444135d4.peek();
            PriorityBlockingQueue priorityBlockingQueue = ((zd2.v0) ubVar.business(zd2.v0.class)).f444135d4;
            LinkedList<pg1> list = sg1Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getButton_animation_infos(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (pg1 pg1Var : list) {
                kotlin.jvm.internal.o.d(pg1Var);
                arrayList.add(new qb2.l4(pg1Var));
            }
            priorityBlockingQueue.addAll(arrayList);
            LinkedList list2 = sg1Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getButton_animation_infos(...)");
            boolean z16 = !kotlin.jvm.internal.o.b(l4Var, ((zd2.v0) ubVar.business(zd2.v0.class)).f444135d4.peek());
            ld2.u.p(ubVar, kotlinx.coroutines.p1.f293216c, null, new kb(list2, ubVar, null), 2, null);
            kotlinx.coroutines.q2 q2Var = ubVar.f431901n;
            if (((q2Var == null || q2Var.a()) ? false : true) || ubVar.f431901n == null) {
                ubVar.S3();
            } else if (z16) {
                StringBuilder sb6 = new StringBuilder("needRestartJob, ");
                kotlinx.coroutines.e1 e1Var = ubVar.f431902o;
                sb6.append(e1Var != null ? Integer.valueOf(e1Var.hashCode()) : null);
                String string = sb6.toString();
                int i16 = uk.b.f373543a;
                com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", string, null);
                kotlinx.coroutines.e1 e1Var2 = ubVar.f431902o;
                if (e1Var2 != null) {
                    kotlinx.coroutines.o2.a(e1Var2, null, 1, null);
                }
            }
        }
        if (!kotlin.jvm.internal.o.b(sg1Var.getString(2), ((zd2.v0) ubVar.business(zd2.v0.class)).f444146f4)) {
            ((zd2.v0) ubVar.business(zd2.v0.class)).f444146f4 = sg1Var.getString(2);
            com.tencent.mm.plugin.finder.live.plugin.d dVarP3 = ubVar.P3();
            if ((dVarP3 == null || dVarP3.w1()) ? false : true) {
                ubVar.R3();
            }
        }
        if (!kotlin.jvm.internal.o.b(sg1Var.getString(4), ((zd2.v0) ubVar.business(zd2.v0.class)).f444152g4)) {
            ((zd2.v0) ubVar.business(zd2.v0.class)).f444152g4 = sg1Var.getString(4);
            com.tencent.mm.plugin.finder.live.plugin.d dVarP32 = ubVar.P3();
            if (dVarP32 != null && dVarP32.w1()) {
                ubVar.R3();
            }
        }
        com.tencent.mm.plugin.finder.live.plugin.d dVarP33 = ubVar.P3();
        boolean zX1 = dVarP33 != null ? dVarP33.x1() : false;
        if (!kotlin.jvm.internal.o.b(sg1Var.getString(5), ((zd2.v0) ubVar.business(zd2.v0.class)).f444158h4) || zX1 != ubVar.f431900m) {
            ((zd2.v0) ubVar.business(zd2.v0.class)).f444158h4 = sg1Var.getString(5);
            ubVar.f431900m = zX1;
            if (zX1) {
                ubVar.R3();
            }
        }
        if (sg1Var.getList(0).size() > 0) {
            LinkedList list3 = sg1Var.getList(0);
            kotlin.jvm.internal.o.f(list3, "getButton_infos(...)");
            ubVar.N3(list3);
        }
        if (sg1Var.getList(6).size() > 0) {
            LinkedList list4 = sg1Var.getList(6);
            kotlin.jvm.internal.o.f(list4, "getGlobal_button_infos(...)");
            Iterator it = list4.iterator();
            boolean z17 = false;
            while (it.hasNext()) {
                String str = (String) qb2.nc.f334709u.get(Integer.valueOf(((rg1) it.next()).getInteger(0)));
                if (str == null || kotlin.jvm.internal.o.b(str, "")) {
                    z17 = true;
                }
            }
            if (z17) {
                ld2.u.p(ubVar, kotlinx.coroutines.p1.f293216c, null, new nb(list4, ubVar, null), 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
