package i44;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionMyWeAppRecyclerView;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import yr.i3;

/* loaded from: classes9.dex */
public class e0 implements td1.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TaskBarSectionWeAppRecyclerView f266770a;

    public e0(TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView) {
        this.f266770a = taskBarSectionWeAppRecyclerView;
    }

    @Override // td1.k0
    public void a(float f16, float f17) {
        this.f266770a.o1(f16, f17);
    }

    @Override // td1.k0
    public void b(Object obj, int i16) {
        if (obj instanceof td1.n0) {
            this.f266770a.r1(i16);
        }
    }

    @Override // td1.k0
    public void c(int i16, int i17, Object obj) {
        j0 j0Var;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_reorder, 1) != 1) {
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob reorder forbidden", null);
            return;
        }
        if (i16 == i17) {
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob reorder false start = end", null);
            return;
        }
        boolean zMo102if = false;
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob reorderCollection %d", 0);
        StringBuilder sb6 = new StringBuilder("jacob before reorder showlist ");
        TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = this.f266770a;
        sb6.append(g(taskBarSectionWeAppRecyclerView.Y1));
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", sb6.toString(), null);
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob before reorder datalist " + g(taskBarSectionWeAppRecyclerView.X1), null);
        if (taskBarSectionWeAppRecyclerView instanceof TaskBarSectionMyWeAppRecyclerView) {
            ArrayList arrayList = new ArrayList();
            int size = taskBarSectionWeAppRecyclerView.X1.size();
            if (size >= taskBarSectionWeAppRecyclerView.getMaxCount()) {
                size = taskBarSectionWeAppRecyclerView.getMaxCount();
            }
            List listSubList = taskBarSectionWeAppRecyclerView.X1.subList(0, size);
            List list = taskBarSectionWeAppRecyclerView.Y1;
            if (((ArrayList) list).size() >= taskBarSectionWeAppRecyclerView.getMaxCount()) {
                taskBarSectionWeAppRecyclerView.X1.removeAll(listSubList);
                taskBarSectionWeAppRecyclerView.X1.addAll(0, list);
                LinkedHashSet linkedHashSet = new LinkedHashSet(taskBarSectionWeAppRecyclerView.X1);
                taskBarSectionWeAppRecyclerView.X1.clear();
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    taskBarSectionWeAppRecyclerView.X1.add((td1.n0) it.next());
                }
            } else {
                taskBarSectionWeAppRecyclerView.X1 = list;
            }
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob after reorder showlist " + g(list), null);
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob after reorder datalist " + g(taskBarSectionWeAppRecyclerView.X1), null);
            for (int i18 = 0; i18 < taskBarSectionWeAppRecyclerView.X1.size(); i18++) {
                LocalUsageInfo localUsageInfo = ((td1.n0) taskBarSectionWeAppRecyclerView.X1.get(i18)).f363664a;
                if (localUsageInfo != null) {
                    arrayList.add(localUsageInfo);
                }
            }
            ((xr.c) ((i3) bv4.n0.c(i3.class))).getClass();
            com.tencent.mm.plugin.appbrand.widget.recent.h hVarA = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.a();
            if (hVarA != null && !(zMo102if = hVarA.mo102if(arrayList, 0))) {
                m2.e("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob reorederCollection failed, needProcessResult: %b", null);
            }
        } else {
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob reorder false", null);
        }
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob collection reorderCollection result: %b, startPos: %d, endPos: %d", Boolean.valueOf(zMo102if), Integer.valueOf(i16), Integer.valueOf(i17));
        td1.n0 n0Var = (td1.n0) obj;
        if (i16 != i17 && (j0Var = taskBarSectionWeAppRecyclerView.f162808c2) != null && zMo102if) {
            j0Var.b(n0Var.f363664a, i16, i17);
        }
        taskBarSectionWeAppRecyclerView.l1();
    }

    @Override // td1.k0
    public void d(Object obj, int i16) {
        if (obj instanceof td1.n0) {
            this.f266770a.r1(i16);
        }
    }

    @Override // td1.k0
    public void e(Object obj) {
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "onAddCollection", null);
        TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = this.f266770a;
        if (taskBarSectionWeAppRecyclerView.f162808c2.m()) {
            td1.n0 n0Var = (td1.n0) obj;
            boolean zF1 = taskBarSectionWeAppRecyclerView.f1(n0Var);
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "addStarImpl %d\uff0c add:%b", 0, Boolean.valueOf(zF1));
            if (zF1) {
                taskBarSectionWeAppRecyclerView.f162808c2.l(0, n0Var);
            }
        }
    }

    @Override // td1.k0
    public void f(int i16, boolean z16, boolean z17) {
        this.f266770a.n1(i16, z16, z17);
    }

    public final String g(List list) {
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ((td1.n0) it.next()).f363664a.f71958h + " ";
        }
        return str;
    }
}
