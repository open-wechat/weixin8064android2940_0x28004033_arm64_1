package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class sg extends i {
    public final View A;
    public final TextView B;
    public final Space C;
    public int D;
    public final a E;
    public final a F;
    public final a G;
    public final View H;
    public final View I;

    /* renamed from: J */
    public final Drawable f108264J;
    public final Drawable K;
    public final Drawable L;
    public int M;
    public String N;
    public long P;
    public int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public boolean V;
    public final View.OnClickListener W;

    /* renamed from: p */
    public final aj0.c f108265p;

    /* renamed from: q */
    public final String f108266q;

    /* renamed from: r */
    public final boolean f108267r;

    /* renamed from: s */
    public final TextView f108268s;

    /* renamed from: t */
    public final sc2.e f108269t;

    /* renamed from: u */
    public final TextView f108270u;

    /* renamed from: v */
    public final TextView f108271v;

    /* renamed from: w */
    public final View f108272w;

    /* renamed from: x */
    public final View f108273x;

    /* renamed from: y */
    public final ImageView f108274y;

    /* renamed from: z */
    public final ImageView f108275z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public sg(android.view.ViewGroup r24, aj0.c r25) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.sg.<init>(android.view.ViewGroup, aj0.c):void");
    }

    public static final void s1(sg sgVar) {
        boolean z16 = true;
        if (!((zd2.x0) sgVar.P0(zd2.x0.class)).f4()) {
            md2.k4 k4Var = md2.k4.f304092a;
            tb2.e buContext = sgVar.S0();
            kotlin.jvm.internal.o.g(buContext, "buContext");
            x52.nl nlVar = x52.nl.f420402a;
            oh5.g gVar = x52.nl.f420538r;
            if (!(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() > 0 ? ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 2 : ((zd2.v0) buContext.a(zd2.v0.class)).f444194o5) || (!sgVar.y1() && !((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) sgVar.P0(zd2.z0.class)).f444372s).getValue()).f444036i && ((!((zd2.v0) sgVar.P0(zd2.v0.class)).a4() || k4Var.I0(((zd2.x0) sgVar.P0(zd2.x0.class)).f444317q) <= 0) && (!((zd2.x0) sgVar.P0(zd2.x0.class)).N3() || ((zd2.v0) sgVar.P0(zd2.v0.class)).J1 <= 0 || !((ae2.j) sgVar.P0(ae2.j.class)).f2644g)))) {
                z16 = false;
            }
        }
        ImageView imageView = sgVar.f108275z;
        View view = sgVar.f108272w;
        if (!z16) {
            if (view != null) {
                view.setOnClickListener(null);
            }
            if (view != null) {
                view.setTag(R.id.e6n, Boolean.FALSE);
            }
            if (imageView == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(imageView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "refreshViews$refreshMemberClick", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "refreshViews$refreshMemberClick", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view != null) {
            view.setOnClickListener(sgVar.W);
        }
        if (view != null) {
            lq1.a.h(view, "finder_live_room_hot_list");
            lq1.a.k(view, 8, 25561);
        }
        if (view != null) {
            view.setTag(R.id.e6n, Boolean.TRUE);
        }
        if (imageView == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(imageView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "refreshViews$refreshMemberClick", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        imageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(imageView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "refreshViews$refreshMemberClick", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void L0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        View viewFindViewById;
        View viewFindViewById2;
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            m1();
            return;
        }
        if (iOrdinal == 27) {
            K0(8);
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        if (iOrdinal == 233) {
            if (v0() || (viewFindViewById = viewGroup.findViewById(R.id.lsj)) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iOrdinal != 234 || v0() || (viewFindViewById2 = viewGroup.findViewById(R.id.lsj)) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommonInfoPlugin", "statusChange", "(Lcom/tencent/mm/live/plugin/ILiveStatus$LiveStatus;Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // aj0.a
    public void N0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.D = 0;
        this.E.f105897b.clear();
        this.F.f105897b.clear();
        this.G.f105897b.clear();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() {
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.B1()) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        if (k4Var.g2(S0())) {
            linkedList.add(new oh5.l(6, null));
        } else if (((zd2.x0) P0(zd2.x0.class)).f4()) {
            linkedList.add(new oh5.l(3, null));
        } else {
            linkedList.add(new oh5.l(2, null));
            if (((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) P0(zd2.z0.class)).f444372s).getValue()).f444036i || ((zd2.v0) P0(zd2.v0.class)).Q) {
                linkedList.add(new oh5.l(3, null));
            }
            if (((zd2.v0) P0(zd2.v0.class)).f444145f3 && ((zd2.v0) P0(zd2.v0.class)).a4() && (((zd2.q6) ((kotlinx.coroutines.flow.g3) ((zd2.z0) P0(zd2.z0.class)).f444372s).getValue()).f444036i || k4Var.I0(((zd2.x0) P0(zd2.x0.class)).f444317q) > 0)) {
                linkedList.add(new oh5.l(4, null));
            }
        }
        z1(linkedList, false, false);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1(Bundle bundle) {
        int i16;
        int i17;
        if (md2.k4.f304092a.B1()) {
            int i18 = bundle != null ? bundle.getInt("NET_STATUS_AUDIO_STATE", 0) : 0;
            int i19 = this.S;
            boolean z16 = i19 > -1;
            a aVar = this.E;
            if (z16) {
                aVar.f105897b.add(Integer.valueOf(i18));
            }
            int i26 = this.T;
            boolean z17 = i26 > -1;
            a aVar2 = this.F;
            if (z17) {
                aVar2.f105897b.add(Integer.valueOf(i18));
            }
            int i27 = this.U;
            boolean z18 = i27 > -1;
            a aVar3 = this.G;
            if (z18) {
                aVar3.f105897b.add(Integer.valueOf(i18));
            }
            int size = aVar.f105897b.size();
            String str = this.f108266q;
            if (size == i19) {
                aVar.f105896a = true;
                Iterator it = aVar.f105897b.iterator();
                boolean z19 = true;
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() != 1) {
                        z19 = false;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "checkErrBarSilentAudio silent:" + z19, null);
                if (z19) {
                    int i28 = this.D;
                    Pattern pattern = ah0.v.f3296a;
                    i17 = i28 | 2;
                } else {
                    int i29 = this.D;
                    Pattern pattern2 = ah0.v.f3296a;
                    i17 = i29 & (-3);
                }
                this.D = i17;
                aVar.f105897b.clear();
                aVar.f105896a = false;
            }
            if (aVar2.f105897b.size() == i26) {
                aVar2.f105896a = true;
                Iterator it5 = aVar2.f105897b.iterator();
                boolean z26 = false;
                while (it5.hasNext()) {
                    if (((Number) it5.next()).intValue() == 2) {
                        z26 = true;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "checkErrBarMaxAudio audioOverflow:" + z26, null);
                if (z26) {
                    int i36 = this.D;
                    Pattern pattern3 = ah0.v.f3296a;
                    i16 = i36 | 1;
                } else {
                    int i37 = this.D;
                    Pattern pattern4 = ah0.v.f3296a;
                    i16 = i37 & (-2);
                }
                this.D = i16;
                aVar2.f105897b.clear();
                aVar2.f105896a = false;
            }
            if (aVar3.f105897b.size() == i27) {
                aVar3.f105896a = true;
                Iterator it6 = aVar3.f105897b.iterator();
                int i38 = 0;
                while (it6.hasNext()) {
                    if (((Number) it6.next()).intValue() == 3) {
                        i38++;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "checkBreakAudio breakCount:" + i38, null);
                if (i38 >= ((Number) ((o32.g) ((oh5.n) x52.nl.Q3).getValue()).p()).intValue()) {
                    sh0.h hVarE = md2.k4.f304092a.B1() ? qb2.nc.f334681a.e() : qb2.nc.f334681a.q0();
                    th0.q qVar = hVarE instanceof th0.q ? (th0.q) hVarE : null;
                    if (qVar != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCoreAnchor", "restartAudioDevice", null);
                        qVar.y("");
                    }
                }
                aVar3.f105897b.clear();
                aVar3.f105896a = false;
            }
        }
    }

    public final void u1(int i16) {
        if (rg0.j1.b().m()) {
            int iE = nt0.kc.e() - i16;
            this.N = xi0.l.a(xi0.m.f423963a, iE, ":", false, false, false, 28, null);
            this.P = iE > 0 ? iE : 0L;
        }
    }

    public final void v1() {
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.X1(S0()) || k4Var.D1(S0())) {
            if (di0.b.T1 == null) {
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LiveCoreSecondaryDevice", "createInstance", new Object[0]);
                di0.b.T1 = new di0.b();
            }
            di0.b bVar = di0.b.T1;
            kotlin.jvm.internal.o.d(bVar);
            this.M = bVar.D.f381736j;
            return;
        }
        if (th0.q.Q1 != null) {
            if (th0.q.Q1 == null) {
                th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
            }
            th0.q qVar = th0.q.Q1;
            kotlin.jvm.internal.o.d(qVar);
            this.M = qVar.D.f381736j;
        }
    }

    public final int w1() {
        if (ah0.v.y(this.D, 2)) {
            return 2;
        }
        if (ah0.v.y(this.D, 8)) {
            return 8;
        }
        if (ah0.v.y(this.D, 4)) {
            return 4;
        }
        return ah0.v.y(this.D, 1) ? 1 : 0;
    }

    public final Drawable x1(int i16) throws Resources.NotFoundException {
        Drawable drawable = this.f3734d.getContext().getResources().getDrawable(i16);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        return drawable;
    }

    public final boolean y1() {
        return md2.k4.f304092a.A1() || ((zd2.v0) P0(zd2.v0.class)).Q;
    }

    public final void z1(List refreshMembersConfig, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(refreshMembersConfig, "refreshMembersConfig");
        ah0.v.V(new ng(refreshMembersConfig, this, z17, z16));
    }
}
