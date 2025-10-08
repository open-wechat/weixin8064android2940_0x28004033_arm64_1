package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.th1;

/* loaded from: classes.dex */
public final class w30 extends zk2.r6 implements View.OnClickListener, e72.o, e72.l, e72.m {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f113503d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f113504e;

    /* renamed from: f, reason: collision with root package name */
    public final String f113505f;

    public w30(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f113503d = root;
        this.f113504e = basePlugin;
        this.f113505f = "Finder.FinderLiveVisitorLuckyMoneyEntranceWidget";
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(root, "finder_live_link_red_packet");
        if (statusMonitor.getLiveRole() == 0) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(root, 8, 25561);
        }
        root.setOnClickListener(this);
    }

    @Override // e72.l
    public void F(int i16) {
        l();
    }

    @Override // e72.o
    public void c() {
        ViewGroup viewGroup = this.f113503d;
        if (viewGroup.getVisibility() != 0) {
            l();
        }
        viewGroup.setVisibility(0);
    }

    @Override // e72.l
    public oh5.l d() {
        return new oh5.l(Integer.valueOf(R.raw.icons_outlined_lucky_money), Integer.valueOf(R.string.dsi));
    }

    @Override // e72.o
    public void e() {
        this.f113503d.setVisibility(8);
    }

    @Override // e72.m
    public void f(int i16) {
        k();
    }

    @Override // e72.o
    public boolean g() {
        Object obj = null;
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f113505f, "setVisible return for isTeenMode", null);
            return false;
        }
        List list = ((zd2.d4) this.f113504e.P0(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) this.f113504e.P0(zd2.v0.class)).k5())) {
                    obj = next;
                    break;
                }
            }
        }
        return obj != null && ((zd2.v0) this.f113504e.P0(zd2.v0.class)).c4() && ((zd2.v0) this.f113504e.P0(zd2.v0.class)).x4().getInteger(2) == 1;
    }

    @Override // zk2.r6
    public View i() {
        return null;
    }

    @Override // zk2.r6
    public ImageView j() {
        View viewFindViewById = this.f113503d.findViewById(R.id.u5d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return (ImageView) viewFindViewById;
    }

    public final void k() {
        Object next;
        qb2.dd ddVarV0;
        th1 th1Var;
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            List list = ((zd2.d4) this.f113504e.P0(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422719a, ((zd2.v0) this.f113504e.P0(zd2.v0.class)).k5())) {
                            break;
                        }
                    }
                }
            }
            xd2.p pVar = (xd2.p) next;
            if ((pVar == null || (th1Var = pVar.f422736r) == null || !xd2.o.a(th1Var)) ? false : true) {
                tw4.u7.makeText(this.f113503d.getContext(), this.f113503d.getContext().getResources().getString(R.string.mkx), 0).show();
                return;
            } else if ((this.f113503d.getContext() instanceof Activity) && (ddVarV0 = this.f113504e.V0()) != null) {
                Context context = this.f113503d.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                ((qb2.e4) ddVarV0).R((Activity) context);
            }
        } else {
            tw4.u7.makeText(this.f113503d.getContext(), this.f113503d.getContext().getResources().getString(R.string.dsn), 0).show();
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC, yc2.q1.S, null, null, null, null, null, false, 126, null);
    }

    public final void l() {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC, yc2.r1.S, null, null, null, null, null, false, 126, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorLuckyMoneyEntranceWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.t2w) {
            k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorLuckyMoneyEntranceWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // e72.o
    public int type() {
        return 7;
    }
}
