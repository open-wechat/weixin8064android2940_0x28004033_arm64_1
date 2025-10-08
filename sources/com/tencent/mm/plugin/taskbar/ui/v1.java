package com.tencent.mm.plugin.taskbar.ui;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.z5;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionMyWeAppRecyclerView;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import java.util.List;
import wq4.w20;
import yr.i3;

/* loaded from: classes9.dex */
public class v1 implements i44.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f162829a;

    public v1(w1 w1Var) {
        this.f162829a = w1Var;
    }

    @Override // i44.j0
    public boolean a(float f16, float f17) {
        i44.m mVar;
        w1 w1Var = this.f162829a;
        i44.o oVar = w1Var.f162836e.f162623f2;
        if (oVar != null) {
            return oVar.o(f16, f17);
        }
        if (!m() || (mVar = w1Var.f162836e.f162624g2) == null) {
            return false;
        }
        return mVar.o(f16, f17);
    }

    @Override // i44.j0
    public void b(LocalUsageInfo localUsageInfo, int i16, int i17) {
        o2 o2Var = this.f162829a.f162836e.W1;
        if (o2Var == null) {
            return;
        }
        o2Var.k(localUsageInfo, i16, i17, true);
    }

    @Override // i44.j0
    public void c(td1.n0 n0Var, int i16) {
        w1 w1Var = this.f162829a;
        w1Var.f162836e.W1.e(i16, false);
        TaskBarView taskBarView = w1Var.f162836e;
        taskBarView.f162627j2.notifyItemChanged(taskBarView.Y1.indexOf(1), Boolean.TRUE);
        w1Var.f162836e.s1(n0Var, i16);
    }

    @Override // i44.j0
    public void d(int i16, td1.n0 newItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "notifyMyWeAppChanged %d", Integer.valueOf(i16));
        w1 w1Var = this.f162829a;
        int iIndexOf = w1Var.f162836e.Y1.indexOf(2);
        TaskBarView taskBarView = w1Var.f162836e;
        if (iIndexOf != -1) {
            i44.o oVar = taskBarView.f162623f2;
            if (oVar != null) {
                kotlin.jvm.internal.o.g(newItem, "newItem");
                TaskBarSectionWeAppRecyclerView recyclerView = oVar.getRecyclerView();
                kotlin.jvm.internal.o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionMyWeAppRecyclerView");
                TaskBarSectionMyWeAppRecyclerView taskBarSectionMyWeAppRecyclerView = (TaskBarSectionMyWeAppRecyclerView) recyclerView;
                int size = taskBarSectionMyWeAppRecyclerView.getDataList().size();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopSectionWeAppRecyclerView", "notifyItemInserted showlist filled %s", i44.n0.j(taskBarSectionMyWeAppRecyclerView.getShowList()));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopSectionWeAppRecyclerView", "notifyItemInserted %d %d %s %s", Integer.valueOf(i16), Integer.valueOf(size), newItem.f363664a.f71958h, i44.n0.j(taskBarSectionMyWeAppRecyclerView.getDataList()));
                int i17 = 0;
                while (true) {
                    if (i17 >= taskBarSectionMyWeAppRecyclerView.getShowList().size()) {
                        i17 = -1;
                        break;
                    } else if (newItem.a(taskBarSectionMyWeAppRecyclerView.getShowList().get(i17))) {
                        break;
                    } else {
                        i17++;
                    }
                }
                if (i17 != -1) {
                    taskBarSectionMyWeAppRecyclerView.getShowList().remove(i17);
                    taskBarSectionMyWeAppRecyclerView.getDataList().remove(i17);
                    taskBarSectionMyWeAppRecyclerView.getDataList().add(newItem);
                    int size2 = taskBarSectionMyWeAppRecyclerView.getShowList().size();
                    taskBarSectionMyWeAppRecyclerView.getShowList().add(taskBarSectionMyWeAppRecyclerView.getDataList().get(size2));
                    taskBarSectionMyWeAppRecyclerView.Z1.notifyItemRemoved(i17);
                    taskBarSectionMyWeAppRecyclerView.Z1.notifyItemInserted(size2);
                } else {
                    int size3 = taskBarSectionMyWeAppRecyclerView.getShowList().size();
                    if (size3 < 8) {
                        taskBarSectionMyWeAppRecyclerView.getShowList().add(size3, newItem);
                        taskBarSectionMyWeAppRecyclerView.Z1.notifyItemInserted(size3);
                    }
                    int i18 = 0;
                    while (true) {
                        if (i18 >= taskBarSectionMyWeAppRecyclerView.getDataList().size()) {
                            break;
                        }
                        if (newItem.a(taskBarSectionMyWeAppRecyclerView.getDataList().get(i18))) {
                            taskBarSectionMyWeAppRecyclerView.getDataList().remove(i18);
                            break;
                        }
                        i18++;
                    }
                    taskBarSectionMyWeAppRecyclerView.getDataList().add(newItem);
                    if (taskBarSectionMyWeAppRecyclerView.getShowList().size() > 8) {
                        taskBarSectionMyWeAppRecyclerView.getShowList().remove(8);
                        taskBarSectionMyWeAppRecyclerView.Z1.notifyItemRemoved(7);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopSectionWeAppRecyclerView", "notifyItemInserted showlist filled %s", i44.n0.j(taskBarSectionMyWeAppRecyclerView.getShowList()));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandDesktopSectionWeAppRecyclerView", "notifyItemInserted filled %s", i44.n0.j(taskBarSectionMyWeAppRecyclerView.getDataList()));
                androidx.recyclerview.widget.c2 c2Var = taskBarSectionMyWeAppRecyclerView.Z1;
                int itemCount = c2Var.getItemCount();
                Boolean bool = Boolean.TRUE;
                c2Var.notifyItemRangeChanged(0, itemCount, bool);
                oVar.m();
                if (((TaskBarSectionMyWeAppRecyclerView) oVar.getRecyclerView()).getDataList().size() > 8) {
                    c44.b callback = oVar.getCallback();
                    List<td1.n0> dataList = ((TaskBarSectionMyWeAppRecyclerView) oVar.getRecyclerView()).getDataList();
                    kotlin.jvm.internal.o.f(dataList, "getDataList(...)");
                    String str = ((td1.n0) ph5.n0.g0(dataList)).f363664a.f71955e;
                    o2 o2Var = ((TaskBarView) callback).W1;
                    if (o2Var != null) {
                        o2Var.f162770t.d(2, 11, null, 1, str, "", i16, o2Var.f162762l, "");
                    }
                }
                if (!taskBarView.getRecyclerView().D0()) {
                    taskBarView.f162627j2.notifyItemChanged(iIndexOf, bool);
                }
            }
        } else if (!taskBarView.getRecyclerView().D0()) {
            if (taskBarView.W1.f162758h.isEmpty()) {
                taskBarView.W1.f162758h.add(newItem);
            }
            taskBarView.u1();
            if (!m()) {
                taskBarView.f162627j2.notifyItemInserted(taskBarView.Y1.indexOf(2));
            }
        }
        w1Var.f162836e.m(true, newItem, i16, true, 1);
    }

    @Override // i44.j0
    public void e() throws Resources.NotFoundException {
        s(1);
    }

    @Override // i44.j0
    public void f() throws Resources.NotFoundException {
        this.f162829a.f162836e.m1();
    }

    @Override // i44.j0
    public void g(float f16) {
    }

    @Override // i44.j0
    public void h(td1.n0 n0Var, boolean z16) {
    }

    @Override // i44.j0
    public int i() {
        return this.f162829a.f162836e.W1.f162758h.size();
    }

    @Override // i44.j0
    public boolean j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        w1 w1Var = this.f162829a;
        long j16 = jCurrentTimeMillis - w1Var.f162836e.W1.f162760j;
        ((com.tencent.mm.feature.appbrand.support.c0) ((yr.j) bv4.n0.c(yr.j.class))).getClass();
        int i16 = com.tencent.mm.plugin.appbrand.appusage.j0.f72064c;
        if (i16 == -1) {
            w20 w20VarB = com.tencent.mm.plugin.appbrand.appusage.j0.b();
            i16 = w20VarB != null ? w20VarB.f413088h : 0;
            com.tencent.mm.plugin.appbrand.appusage.j0.f72064c = i16;
        }
        long j17 = i16;
        TaskBarView taskBarView = w1Var.f162836e;
        boolean z16 = taskBarView.B2;
        taskBarView.B2 = false;
        if (!z16 || j16 > j17) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "should not Response Click", null);
        return false;
    }

    @Override // i44.j0
    public View k() {
        boolean zM = m();
        w1 w1Var = this.f162829a;
        return zM ? w1Var.f162836e.f162624g2 : w1Var.f162836e.f162623f2;
    }

    @Override // i44.j0
    public void l(int i16, td1.n0 n0Var) {
        this.f162829a.f162836e.m(true, n0Var, i16, true, 1);
    }

    @Override // i44.j0
    public boolean m() {
        return this.f162829a.f162836e.W1.f162759i.size() > 0 && !c44.k.f19554e.a(1);
    }

    @Override // i44.j0
    public void n(boolean z16) {
        i44.m mVar;
        w1 w1Var = this.f162829a;
        i44.o oVar = w1Var.f162836e.f162623f2;
        if (oVar != null) {
            oVar.n(z16);
        }
        if (!m() || (mVar = w1Var.f162836e.f162624g2) == null) {
            return;
        }
        mVar.n(z16);
    }

    @Override // i44.j0
    public void o(h3 h3Var, View view, td1.n0 n0Var, int i16) {
        if (n0Var == null) {
            return;
        }
        this.f162829a.f162836e.i(h3Var.getAdapterPosition(), n0Var, false);
    }

    @Override // i44.j0
    public void p(td1.n0 n0Var, int i16) {
        w1 w1Var = this.f162829a;
        w1Var.f162836e.W1.e(i16, true);
        TaskBarView taskBarView = w1Var.f162836e;
        taskBarView.f162627j2.notifyItemChanged(taskBarView.Y1.indexOf(2), Boolean.TRUE);
        w1Var.f162836e.s1(n0Var, i16);
    }

    @Override // i44.j0
    public void q(int i16) throws Resources.NotFoundException {
        s(i16);
    }

    @Override // i44.j0
    public void r(td1.n0 n0Var, int i16) {
        w1 w1Var = this.f162829a;
        o2 o2Var = w1Var.f162836e.W1;
        o2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "removeCommonUsedAppData pos:%d", Integer.valueOf(i16));
        if (o2Var.f162756f == null) {
            ((xr.c) ((i3) bv4.n0.c(i3.class))).getClass();
            o2Var.f162756f = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a.b();
        }
        z5 z5Var = o2Var.f162756f;
        if (z5Var != null) {
            ((com.tencent.mm.plugin.appbrand.widget.recent.m) z5Var).p0(((td1.n0) o2Var.f162759i.get(i16)).f363664a.f71954d, ((td1.n0) o2Var.f162759i.get(i16)).f363664a.f71956f);
        }
        TaskBarView taskBarView = w1Var.f162836e;
        taskBarView.f162627j2.notifyItemChanged(taskBarView.Y1.indexOf(7), Boolean.TRUE);
        taskBarView.s1(n0Var, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.v1.s(int):void");
    }
}
