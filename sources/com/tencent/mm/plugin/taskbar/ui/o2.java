package com.tencent.mm.plugin.taskbar.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.autogen.events.TaskBarDataUpdateEvent;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandCommUseInfo;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.a6;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.appusage.z5;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.oh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.w20;
import yr.i3;

/* loaded from: classes9.dex */
public final class o2 implements u {
    public final TaskBarViewPresenter$homeTabChangedListener$1 A;
    public final l44.g0 B;
    public final oh5.g C;

    /* renamed from: a */
    public a2 f162751a;

    /* renamed from: b */
    public boolean f162752b;

    /* renamed from: c */
    public int f162753c;

    /* renamed from: d */
    public a6 f162754d;

    /* renamed from: e */
    public y5 f162755e;

    /* renamed from: f */
    public z5 f162756f;

    /* renamed from: j */
    public long f162760j;

    /* renamed from: k */
    public int f162761k;

    /* renamed from: l */
    public int f162762l;

    /* renamed from: m */
    public boolean f162763m;

    /* renamed from: n */
    public final HashMap f162764n;

    /* renamed from: p */
    public int f162766p;

    /* renamed from: q */
    public long f162767q;

    /* renamed from: s */
    public volatile boolean f162769s;

    /* renamed from: u */
    public long f162771u;

    /* renamed from: v */
    public long f162772v;

    /* renamed from: x */
    public int f162774x;

    /* renamed from: y */
    public final TaskBarViewPresenter$taskBarUpdateEventListener$1 f162775y;

    /* renamed from: z */
    public final ht4.o0 f162776z;

    /* renamed from: g */
    public ArrayList f162757g = new ArrayList();

    /* renamed from: h */
    public ArrayList f162758h = new ArrayList();

    /* renamed from: i */
    public ArrayList f162759i = new ArrayList();

    /* renamed from: o */
    public final LinkedList f162765o = new LinkedList();

    /* renamed from: r */
    public int f162768r = 60;

    /* renamed from: t */
    public final z34.a f162770t = new z34.a();

    /* renamed from: w */
    public final ArrayList f162773w = new ArrayList();

    static {
        new z1(null);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.taskbar.ui.TaskBarViewPresenter$taskBarUpdateEventListener$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.taskbar.ui.TaskBarViewPresenter$homeTabChangedListener$1] */
    public o2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f162775y = new IListener<TaskBarDataUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarViewPresenter$taskBarUpdateEventListener$1
            {
                this.__eventId = -1489804983;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TaskBarDataUpdateEvent event = (TaskBarDataUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "received taskBarUpdateEventListener", null);
                this.f162651d.b(true, 300L);
                return false;
            }
        };
        this.f162776z = new m2(this);
        this.A = new IListener<HomeUITabChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.taskbar.ui.TaskBarViewPresenter$homeTabChangedListener$1
            {
                this.__eventId = -1095690568;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                o2 o2Var = this.f162650d;
                boolean z16 = o2Var.f162766p == 0;
                oh ohVar = event.f51785g;
                if (ohVar != null) {
                    int i16 = ohVar.f213766a;
                    o2Var.f162766p = i16;
                    if (!z16) {
                        if (i16 == 0) {
                            a2 a2Var = o2Var.f162751a;
                            if (a2Var != null) {
                                TaskBarView taskBarView = (TaskBarView) a2Var;
                                taskBarView.post(taskBarView.R2);
                                taskBarView.l1();
                            }
                            if (o2Var.f162761k == 1) {
                                ((rd5.t0) rd5.t0.f344539d).g(f2.f162708d);
                            }
                        }
                    }
                }
                return false;
            }
        };
        this.B = new n2(this);
        this.C = oh5.h.a(new d2(this));
        this.f162764n = ph5.c1.h(new oh5.l(4, new c44.k(4, new int[]{2, 21, 22, 25, 6, 4, 3})));
    }

    public final c44.k a(int i16) {
        return (c44.k) this.f162764n.get(Integer.valueOf(i16));
    }

    public final void b(boolean z16, long j16) {
        rd5.u0 u0Var = rd5.t0.f344539d;
        j2 j2Var = new j2(this, z16);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(j2Var, j16, "TaskBarReloadData");
    }

    public final synchronized void c(c44.k viewModel) {
        a2 a2Var;
        kotlin.jvm.internal.o.g(viewModel, "viewModel");
        int size = viewModel.f19558c.size();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListC = c44.k.f19554e.c();
        this.f162765o.clear();
        for (int i16 : viewModel.f19557b) {
            if (c44.k.f19554e.a(i16) || arrayListC.contains(Integer.valueOf(i16))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "type blocked " + i16, null);
            } else {
                List listGa = ((x34.e0) ((x34.s) bv4.n0.c(x34.s.class))).ga(i16);
                int size2 = listGa.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    if (i17 < 1) {
                        arrayList.add(listGa.get(i17));
                    } else {
                        this.f162765o.add(listGa.get(i17));
                    }
                }
            }
        }
        ph5.g0.t(arrayList, k2.f162734d);
        viewModel.f19558c = arrayList;
        if (size > 0 && arrayList.isEmpty() && (a2Var = this.f162751a) != null) {
            ((TaskBarView) a2Var).k1(viewModel.f19556a);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "reloadOtherData " + viewModel.f19556a + ' ' + size + ' ' + viewModel.f19558c.size(), null);
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList2.addAll(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "trans recent cover images for tempSectionData", null);
        }
        if (!this.f162765o.isEmpty()) {
            arrayList2.addAll(this.f162765o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "trans recent cover images for exceedOtherData", null);
        }
        if (!arrayList2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "transSectionData size:%d", Integer.valueOf(arrayList2.size()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarLogic", "transRecentCoverImgFilePath", null);
            wu0.g gVar = x34.j0.f419873a;
            boolean z16 = r4.H("taskbar_config").getBoolean("taskbar_recent_first_trans_image_path", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarConfig", "needTaskBarRecentFirstTransImgPath flag:%b", Boolean.valueOf(z16));
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarLogic", "need trans cover image path", null);
                ((rd5.t0) rd5.t0.f344539d).p(new x34.k0(arrayList2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(boolean r14, int r15) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.o2.d(boolean, int):void");
    }

    public final void e(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "removeWeAppData pos:%d, isMy:%b", Integer.valueOf(i16), Boolean.valueOf(z16));
        com.tencent.mm.plugin.appbrand.widget.recent.v vVar = com.tencent.mm.plugin.appbrand.widget.recent.v.f86786a;
        if (z16) {
            if (this.f162755e == null) {
                ((xr.c) ((i3) bv4.n0.c(i3.class))).getClass();
                this.f162755e = vVar.a();
            }
            y5 y5Var = this.f162755e;
            if (y5Var != null) {
                ((com.tencent.mm.plugin.appbrand.widget.recent.h) y5Var).Ff(((td1.n0) this.f162758h.get(i16)).f363664a.f71954d, ((td1.n0) this.f162758h.get(i16)).f363664a.f71956f);
                return;
            }
            return;
        }
        if (this.f162754d == null) {
            ((xr.c) ((i3) bv4.n0.c(i3.class))).getClass();
            this.f162754d = vVar.c();
        }
        a6 a6Var = this.f162754d;
        if (a6Var != null) {
            ((com.tencent.mm.plugin.appbrand.widget.recent.g1) a6Var).p0(((td1.n0) this.f162757g.get(i16)).f363664a.f71954d, ((td1.n0) this.f162757g.get(i16)).f363664a.f71956f);
        }
    }

    public final void f() {
        ArrayList arrayList = this.f162773w;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b2 b2Var = (b2) it.next();
            MultiTaskInfo multiTaskInfo = b2Var.f162669d;
            if (multiTaskInfo != null) {
                ((x34.e0) bv4.n0.c(x34.e0.class)).getClass();
                x34.r0 r0Var = (x34.r0) bv4.n0.c(x34.r0.class);
                r0Var.getClass();
                HashSet hashSet = (HashSet) r0Var.f419893d.get(multiTaskInfo.field_type);
                if (hashSet != null) {
                    Iterator it5 = hashSet.iterator();
                    while (it5.hasNext()) {
                        ((y34.k) it5.next()).b0(multiTaskInfo);
                    }
                }
                zq.g.c(y34.j.class, Integer.valueOf(multiTaskInfo.field_type), new x34.q0(multiTaskInfo));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "do reportFirstFeedShow " + b2Var.f162668c + ' ' + b2Var.f162667b + ' ' + b2Var.f162666a + ' ' + b2Var.f162670e, null);
            this.f162770t.d(b2Var.f162666a, b2Var.f162667b, b2Var.f162668c, 1, null, b2Var.f162670e, b2Var.f162672g, this.f162762l, b2Var.f162671f);
        }
        arrayList.clear();
    }

    public final void g(MultiTaskInfo multiTaskInfo, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "reportOnItemAddDeleted type:%d,pos:%d", Integer.valueOf(multiTaskInfo.field_type), Integer.valueOf(i16));
        long jC = i17 == 2 ? kc.c() - multiTaskInfo.field_updateTime : 0L;
        z34.a aVar = this.f162770t;
        aVar.c(i17, i18, aVar.a(multiTaskInfo.field_type), multiTaskInfo.field_id, ((int) jC) / 1000, 1, 0, 0, "");
    }

    public final void h(td1.n0 item, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(item, "item");
        String str = item.f363664a.f71955e;
        Integer numValueOf = Integer.valueOf(i16);
        int i19 = item.f363665b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "reportOnItemManualDeleted appId:%s,pos:%d, viewType:%d", str, numValueOf, Integer.valueOf(i19));
        LocalUsageInfo localUsageInfo = item.f363664a;
        this.f162770t.c(i17, i18, i19 == 2 ? 3 : i19 == 7 ? 14 : 1, com.tencent.mm.plugin.multitask.s0.b(localUsageInfo.f71955e, localUsageInfo.f71956f), 0, 1, 0, 0, item.f363664a.f71954d);
    }

    public final void i(View view, int i16) {
        View viewFindViewById = view != null ? view.findViewById(R.id.jqf) : null;
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            int i17 = 2;
            if (i16 == 2) {
                i17 = 11;
            } else if (i16 == 7) {
                i17 = 15;
            }
            this.f162770t.d(1, i17, null, 1, null, "", 0, this.f162762l, "");
        }
    }

    public final void j(td1.n0 item, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        LocalUsageInfo localUsageInfo = item.f363664a;
        String strB = com.tencent.mm.plugin.multitask.s0.b(localUsageInfo.f71955e, localUsageInfo.f71956f);
        int i17 = item.f363665b;
        int i18 = i17 == 2 ? 3 : i17 == 7 ? 14 : 1;
        b2 b2Var = new b2();
        b2Var.f162666a = 1;
        b2Var.f162667b = i18;
        b2Var.f162668c = strB;
        b2Var.f162672g = i16;
        LocalUsageInfo localUsageInfo2 = item.f363664a;
        b2Var.f162671f = localUsageInfo2.f71954d;
        AppBrandCommUseInfo appBrandCommUseInfo = localUsageInfo2.f71968u;
        if (appBrandCommUseInfo != null && !x8.K0(appBrandCommUseInfo.f71932f)) {
            b2Var.f162670e = item.f363664a.f71968u.f71932f;
        }
        this.f162773w.add(b2Var);
    }

    public final void k(LocalUsageInfo appItem, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(appItem, "appItem");
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        String str = appItem.f71955e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarViewPresenter", "reportOnItemReorderWeApp appId:%s,start:%d end:%d", str, numValueOf, numValueOf2);
        this.f162770t.c(3, 0, 3, com.tencent.mm.plugin.multitask.s0.b(str, appItem.f71956f), 0, z16 ? 1 : 3, i16, i17, appItem.f71954d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0110 A[PHI: r3
  0x0110: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:184:0x00fc, B:189:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(boolean r26, int r27) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.taskbar.ui.o2.l(boolean, int):void");
    }

    public final void m() {
        ((com.tencent.mm.feature.appbrand.support.c0) ((yr.j) bv4.n0.c(yr.j.class))).getClass();
        int i16 = com.tencent.mm.plugin.appbrand.appusage.j0.f72062a;
        if (i16 == 0) {
            w20 w20VarB = com.tencent.mm.plugin.appbrand.appusage.j0.b();
            i16 = w20VarB != null ? w20VarB.f413085e : 0;
            com.tencent.mm.plugin.appbrand.appusage.j0.f72062a = i16;
        }
        int size = 8;
        int size2 = i16 != 1 ? 8 : 4;
        ((com.tencent.mm.feature.appbrand.support.c0) ((yr.j) bv4.n0.c(yr.j.class))).getClass();
        int i17 = com.tencent.mm.plugin.appbrand.appusage.j0.f72063b;
        if (i17 == 0) {
            w20 w20VarB2 = com.tencent.mm.plugin.appbrand.appusage.j0.b();
            i17 = w20VarB2 != null ? w20VarB2.f413086f : 0;
            com.tencent.mm.plugin.appbrand.appusage.j0.f72063b = i17;
        }
        int size3 = i17 != 1 ? 8 : 4;
        boolean z16 = this.f162759i.size() > 0;
        if (!z16) {
            size2 = 0;
        } else if (this.f162759i.size() <= size2) {
            size2 = this.f162759i.size();
        }
        if (!z16) {
            size3 = this.f162757g.size() >= 8 ? 8 : this.f162757g.size();
        } else if (this.f162757g.size() < size3) {
            size3 = this.f162757g.size();
        }
        if (z16) {
            size = 0;
        } else if (this.f162758h.size() < 8) {
            size = this.f162758h.size();
        }
        this.f162773w.clear();
        if (!this.f162757g.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f162757g);
            int size4 = arrayList.size();
            if (size4 <= size3) {
                size3 = size4;
            }
            for (int i18 = 0; i18 < size3; i18++) {
                Object obj = arrayList.get(i18);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                j((td1.n0) obj, false, i18);
            }
        }
        if (!this.f162758h.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(this.f162758h);
            int size5 = arrayList2.size();
            if (size5 <= size) {
                size = size5;
            }
            for (int i19 = 0; i19 < size; i19++) {
                Object obj2 = arrayList2.get(i19);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                j((td1.n0) obj2, true, i19);
            }
        }
        if (!this.f162759i.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(this.f162759i);
            int size6 = arrayList3.size();
            if (size6 <= size2) {
                size2 = size6;
            }
            for (int i26 = 0; i26 < size2; i26++) {
                Object obj3 = arrayList3.get(i26);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                j((td1.n0) obj3, true, i26);
            }
        }
    }

    public final void n() {
        if (rg0.j1.a()) {
            this.f162752b = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
            this.f162753c = ((l44.a0) bv4.n0.c(l44.a0.class)).Ob();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarView", "updateTeenModeStatus isTeenMode: %b, miniProgramOption: %d", Boolean.valueOf(this.f162752b), Integer.valueOf(this.f162753c));
        }
    }
}
