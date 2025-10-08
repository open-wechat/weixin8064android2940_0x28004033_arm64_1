package k42;

import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.modelbase.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.nl4;
import wq4.ny0;
import wq4.xn;
import x52.nl;

/* loaded from: classes9.dex */
public final class u implements h1 {

    /* renamed from: d */
    public static final u f286231d = new u();

    /* renamed from: e */
    public static String f286232e;

    /* renamed from: f */
    public static String f286233f;

    /* renamed from: g */
    public static String f286234g;

    /* renamed from: h */
    public static volatile int f286235h;

    @Override // com.tencent.mm.modelbase.n0
    public void b(xn xnVar) {
        if (j1.a() && f286235h > 0) {
            int i16 = 0;
            for (z52.k kVar : ((v4) bv4.n0.c(v4.class)).dd().R0()) {
                if (kVar.field_exposureStatus == 0 && kVar.field_liveStatus == 0) {
                    i16++;
                }
            }
            if (f286235h > i16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1552L, 89L, 1L);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n0
    public void f(int i16, com.tencent.mm.modelbase.m0 m0Var) {
        if (j1.a()) {
            xn xnVar = m0Var != null ? m0Var.f66597a : null;
            if (xnVar == null) {
                return;
            }
            ny0 ny0Var = new ny0();
            ny0Var.set(1, 0);
            ny0Var.set(0, i4.f235504a.a(i16));
            f286235h = 0;
            if (m0Var != null) {
                if (kotlin.jvm.internal.o.b(f286232e, m0Var.f66598b)) {
                    ny0Var.set(2, f286234g);
                    ny0Var.set(1, 1);
                    f286234g = "";
                    f286232e = "";
                }
                if (kotlin.jvm.internal.o.b(f286233f, m0Var.f66598b)) {
                    ny0Var.set(1, 2);
                    f286233f = "";
                }
            }
            m2.j("Finder.FinderLiveNotifyFuncMsgExtension", "onBuildFetchParams scene[" + ny0Var.getInteger(1) + ']', null);
            ArrayList<z52.k> arrayListR0 = ((v4) bv4.n0.c(v4.class)).dd().R0();
            LinkedList linkedList = new LinkedList();
            for (z52.k kVar : arrayListR0) {
                if (kVar.field_exposureStatus == 0 && kVar.field_liveStatus == 0) {
                    f286235h++;
                }
                nl4 nl4Var = new nl4();
                nl4Var.set(3, Long.valueOf(kVar.field_insertTime));
                nl4Var.set(2, kVar.field_tipsId);
                nl4Var.set(5, Integer.valueOf(kVar.field_exposureStatus));
                nl4Var.set(6, Integer.valueOf(kVar.field_liveStatus));
                nl4Var.set(0, Long.valueOf(x8.E1(kVar.field_liveId)));
                nl4Var.set(4, Integer.valueOf(kVar.field_ctrlInfoType));
                nl4Var.set(7, kVar.field_bypInfo);
                nl4Var.set(1, Long.valueOf(x8.E1(kVar.field_feedId)));
                linkedList.add(nl4Var);
            }
            ny0Var.set(4, linkedList);
            LinkedList list = ny0Var.getList(4);
            kotlin.jvm.internal.o.f(list, "getList(...)");
            ny0Var.set(4, new LinkedList(ph5.n0.D0(list, new t())));
            nl nlVar = nl.f420402a;
            int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.f420487k4).getValue()).p()).intValue();
            m2.j("Finder.FinderLiveNotifyFuncMsgExtension", "onBuildFetchParams limit = " + iIntValue, null);
            if (ny0Var.getList(4).size() > iIntValue) {
                LinkedList list2 = ny0Var.getList(4);
                kotlin.jvm.internal.o.f(list2, "getList(...)");
                ny0Var.set(4, new LinkedList(ph5.n0.I0(list2, iIntValue)));
            }
            StringBuilder sb6 = new StringBuilder();
            LinkedList list3 = ny0Var.getList(4);
            kotlin.jvm.internal.o.f(list3, "getList(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((nl4) it.next()).getString(2));
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                sb6.append((String) it5.next());
                sb6.append(",");
            }
            m2.j("Finder.FinderLiveNotifyFuncMsgExtension", "onBuildFetchParams list = [" + ((Object) sb6) + ']', null);
            xnVar.f414489e = new com.tencent.mm.protobuf.g(ny0Var.toByteArray());
        }
    }
}
