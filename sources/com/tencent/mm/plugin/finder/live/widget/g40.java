package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class g40 extends zk2.r6 implements View.OnClickListener, e72.o, e72.l, e72.m {

    /* renamed from: d */
    public final ViewGroup f111863d;

    /* renamed from: e */
    public final aj0.c f111864e;

    /* renamed from: f */
    public final com.tencent.mm.plugin.finder.live.plugin.i f111865f;

    /* renamed from: g */
    public final String f111866g;

    /* renamed from: h */
    public final oh5.g f111867h;

    /* renamed from: i */
    public final oh5.g f111868i;

    /* renamed from: m */
    public final oh5.g f111869m;

    /* renamed from: n */
    public final oh5.g f111870n;

    /* renamed from: o */
    public final View f111871o;

    /* renamed from: p */
    public final WeImageView f111872p;

    /* renamed from: q */
    public final View f111873q;

    /* renamed from: r */
    public int f111874r;

    /* renamed from: s */
    public s92.a f111875s;

    /* renamed from: t */
    public boolean f111876t;

    public g40(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f111863d = root;
        this.f111864e = statusMonitor;
        this.f111865f = basePlugin;
        this.f111866g = "Finder.FinderLiveVisitorMicEntranceWidget";
        this.f111867h = oh5.h.a(new b40(this));
        this.f111868i = oh5.h.a(new c40(this));
        this.f111869m = oh5.h.a(new z30(this));
        this.f111870n = oh5.h.a(new a40(this));
        this.f111871o = root.findViewById(R.id.fpj);
        this.f111872p = (WeImageView) root.findViewById(R.id.fpk);
        this.f111873q = root.findViewById(R.id.f75);
        this.f111876t = true;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(root, "finder_live_apply_for_link");
        if (statusMonitor.getLiveRole() == 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(root, 8, 25561);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(root, x30.f113613a);
        }
        root.setOnClickListener(this);
    }

    public static /* synthetic */ void m(g40 g40Var, int i16, int i17, s92.a aVar, int i18, Object obj) throws Resources.NotFoundException {
        if ((i18 & 1) != 0) {
            i16 = 0;
        }
        if ((i18 & 2) != 0) {
            i17 = 1;
        }
        if ((i18 & 4) != 0) {
            aVar = null;
        }
        g40Var.l(i16, i17, aVar);
    }

    @Override // e72.l
    public void F(int i16) {
        o();
    }

    @Override // e72.o
    public void c() {
        ViewGroup viewGroup = this.f111863d;
        if (viewGroup.getVisibility() != 0) {
            o();
        }
        viewGroup.setVisibility(0);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Wd(yc2.a4.f433744p, yc2.o2.f434190e, 0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.finder_icons_outlined_link_mic), Integer.valueOf(R.string.dw8));
    }

    @Override // e72.o
    public void e() {
        this.f111863d.setVisibility(8);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Wd(yc2.a4.f433744p, yc2.o2.f434190e, 8);
    }

    @Override // e72.m
    public void f(int i16) {
        this.f111863d.performClick();
    }

    @Override // e72.o
    public boolean g() {
        boolean z16 = this.f111876t;
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        String str = this.f111866g;
        if (zIsTeenMode) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "setVisible return for isTeenMode", null);
            return false;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111865f;
        if (k4Var.M1(iVar.S0())) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "setVisible return for isDisableLinkMic", null);
            return false;
        }
        if (!z16 || k4Var.M1(iVar.S0()) || ((zd2.v0) iVar.P0(zd2.v0.class)).Q) {
            return false;
        }
        return (((zd2.d4) iVar.P0(zd2.d4.class)).U3() || ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.d4) iVar.P0(zd2.d4.class)).G).getValue()).booleanValue()) && ((zd2.v0) iVar.P0(zd2.v0.class)).W4() && !((zd2.v0) iVar.P0(zd2.v0.class)).P4;
    }

    @Override // zk2.r6
    public View i() {
        if (n()) {
            return null;
        }
        return this.f111871o;
    }

    @Override // zk2.r6
    public ImageView j() {
        WeImageView linkMicIcon = this.f111872p;
        kotlin.jvm.internal.o.f(linkMicIcon, "linkMicIcon");
        return linkMicIcon;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(int r17, int r18, s92.a r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.g40.k(int, int, s92.a):void");
    }

    public final void l(int i16, int i17, s92.a aVar) throws Resources.NotFoundException {
        Object next;
        this.f111874r = i16;
        this.f111875s = aVar;
        com.tencent.mm.sdk.platformtools.m2.j(this.f111866g, "checkRequestLinkMic seatPos: " + i16 + " source: " + i17 + " extData: " + aVar, null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.f434322u, null, null, null, null, null, false, 126, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.P, null, null, null, null, null, false, 126, null);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111865f;
        Integer num = ((zd2.x0) iVar.P0(zd2.x0.class)).S3() ? 1 : null;
        qa2.j jVar = qa2.j.f334069a;
        String str = this.f111866g;
        ViewGroup viewGroup = this.f111863d;
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (jVar.d(str, context, this.f111864e, this.f111865f, i16, qb2.nc.f334681a.q0(), num, aVar)) {
            List list = ((zd2.d4) iVar.P0(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) iVar.P0(zd2.v0.class)).k5())) {
                        break;
                    }
                }
            }
            boolean z16 = next != null;
            if (((zd2.d4) ((zd2.d4) iVar.P0(zd2.d4.class)).business(zd2.d4.class)).C == 6) {
                tw4.u7.makeText(viewGroup.getContext(), R.string.mkg, 0).show();
                return;
            }
            aj0.c cVar = iVar.f106920g;
            if (!z16) {
                ei0.v0 v0VarY0 = iVar.Y0();
                if (!(v0VarY0 != null && v0VarY0.V())) {
                    if (!((zd2.v0) iVar.P0(zd2.v0.class)).c4() || ((zd2.v0) iVar.P0(zd2.v0.class)).x4().getInteger(2) == 1) {
                        k(i16, i17, aVar);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("PARAM_FINDER_BOTTOM_TIP_TITLE", viewGroup.getContext().getResources().getString(R.string.dnk));
                    bundle.putString("PARAM_FINDER_BOTTOM_TIP_MSG", viewGroup.getContext().getResources().getString(R.string.dnj));
                    bundle.putInt("PARAM_FINDER_BOTTOM_TIP_SCENE", 0);
                    bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_POSITION", i16);
                    bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_SOURCE", i17);
                    cVar.statusChange(aj0.b.M3, bundle);
                    return;
                }
            }
            aj0.c.e(cVar, aj0.b.N3, null, 2, null);
            View view = this.f111873q;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "onMicUserClick", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "onMicUserClick", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            md2.k4.f304092a.L0().putBoolean("LINK_RED_DOT_ENABLE_KEY", false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n() {
        String str;
        if (((zd2.d4) this.f111865f.P0(zd2.d4.class)).q4()) {
            List list = ((zd2.d4) this.f111865f.P0(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    xd2.p pVar = (xd2.p) next;
                    if (com.tencent.mm.sdk.platformtools.x8.D0(pVar != null ? pVar.f422719a : null, ((zd2.v0) this.f111865f.P0(zd2.v0.class)).k5())) {
                        str = next;
                        break;
                    }
                }
            }
            if (str != null) {
                return true;
            }
        }
        if (((zd2.d4) this.f111865f.P0(zd2.d4.class)).p4()) {
            return true;
        }
        if (((zd2.d4) ((zd2.d4) this.f111865f.P0(zd2.d4.class)).business(zd2.d4.class)).C == 6) {
            return true;
        }
        ei0.v0 v0VarY0 = this.f111865f.Y0();
        return v0VarY0 != null && v0VarY0.V();
    }

    public final void o() {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434474y, null, null, null, null, null, false, 126, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC2, yc2.r1.Q, null, null, null, null, null, false, 126, null);
        if (((yc2.p0) bv4.n0.c(yc2.p0.class)).D1) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_exp", this.f111863d, null, 25561);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ul2.t tVar;
        ul2.u uVar;
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.i2v) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111865f;
            l92.c cVar = (l92.c) ((zd2.d4) iVar.P0(zd2.d4.class)).B.getValue();
            int i17 = 0;
            if (cVar != null && ((i16 = cVar.f296819c) == 3 || i16 == 3)) {
                LinkedList linkedList = cVar.f296817a;
                if (linkedList.size() > 1) {
                    ph5.g0.t(linkedList, new y30());
                }
                Iterator it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i17 = 1;
                        break;
                    }
                    Object next = it.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    l92.a aVar = (l92.a) next;
                    if (i17 > 0 && aVar.f296807b.f296838h) {
                        break;
                    } else {
                        i17 = i18;
                    }
                }
            }
            m(this, i17, 0, null, 6, null);
            if (((zd2.v0) iVar.P0(zd2.v0.class)).C4() && (tVar = (ul2.t) iVar.W0(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.a();
                uVar.c(2023);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // e72.o
    public int type() {
        return 10;
    }
}
