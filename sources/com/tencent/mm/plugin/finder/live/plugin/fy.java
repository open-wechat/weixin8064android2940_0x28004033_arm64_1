package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamViewLayout;
import com.tencent.mm.plugin.finder.live.multistream.FinderLiveMultiStreamWidget$liveLayoutManager$1;
import com.tencent.mm.plugin.finder.live.multistream.MultiStreamRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.pu1;
import wq4.rz3;
import wq4.sz3;
import wq4.tu1;

/* loaded from: classes3.dex */
public final class fy extends i implements gc2.a {

    /* renamed from: p */
    public final aj0.c f106679p;

    /* renamed from: q */
    public final oh5.g f106680q;

    /* renamed from: r */
    public final oh5.g f106681r;

    /* renamed from: s */
    public long f106682s;

    /* renamed from: t */
    public boolean f106683t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106679p = statusMonitor;
        this.f106680q = oh5.h.a(new ay(root, this));
        this.f106681r = oh5.h.a(new vx(root, this));
        K0(8);
    }

    public static final void s1(fy fyVar, LinkedList linkedList) {
        zd2.x6 x6Var = (zd2.x6) fyVar.P0(zd2.x6.class);
        if (linkedList.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", "notifyMultiStreamUpdate before pos: " + ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h, null);
            if (((zd2.x6) x6Var.business(zd2.x6.class)).f444334h >= linkedList.size()) {
                ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h = 0;
            }
            LinkedList linkedList2 = x6Var.f444335i;
            int i16 = ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h;
            sz3 sz3Var = i16 >= linkedList2.size() ? null : (sz3) linkedList2.get(i16);
            String str = sz3Var != null ? sz3Var.f410319e : null;
            int i17 = ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h;
            sz3 sz3Var2 = i17 >= linkedList.size() ? null : (sz3) linkedList.get(i17);
            if (!kotlin.jvm.internal.o.b(str, sz3Var2 != null ? sz3Var2.f410319e : null)) {
                zd2.x6 x6Var2 = (zd2.x6) x6Var.business(zd2.x6.class);
                Iterator it = linkedList.iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i18 = -1;
                        break;
                    } else if (kotlin.jvm.internal.o.b(((sz3) it.next()).f410319e, str)) {
                        break;
                    } else {
                        i18++;
                    }
                }
                x6Var2.f444334h = i18;
            }
            if (((zd2.x6) x6Var.business(zd2.x6.class)).f444334h < 0) {
                ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", "notifyMultiStreamUpdate pos: " + ((zd2.x6) x6Var.business(zd2.x6.class)).f444334h, null);
        }
        x6Var.f444335i = linkedList;
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            rz3 rz3Var = ((sz3) it5.next()).f410318d;
            rz3Var.S = x6Var.f444341r;
            rz3Var.T = x6Var.f444342s;
            rz3Var.U = x6Var.f444343t;
        }
        fyVar.x1(linkedList);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        if (i16 == 0) {
            i.a1(this, this.f3734d, "MultiStreamPlugin", false, 4, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (ux.f108599a[status.ordinal()] == 1) {
            LinkedList linkedList = ((zd2.x6) P0(zd2.x6.class)).f444335i;
            com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", "initPlugin multiChannelParamsList: " + linkedList.size(), null);
            if (linkedList.size() > 0) {
                qb2.p9 p9Var = qb2.nc.f334695h;
                p9Var.f(13);
                tu1 tu1Var = new tu1();
                tu1Var.set(0, Long.valueOf(this.f106682s));
                p9Var.e(13, tu1Var, new dy(this, pu1.class), false);
                K0(0);
                ec2.q qVarV1 = v1();
                qVarV1.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MultiStreamWidget", "initWidget", null);
                FinderLiveMultiStreamWidget$liveLayoutManager$1 finderLiveMultiStreamWidget$liveLayoutManager$1 = qVarV1.f220433e;
                finderLiveMultiStreamWidget$liveLayoutManager$1.f109628y = -1;
                finderLiveMultiStreamWidget$liveLayoutManager$1.f109626w = 0;
                finderLiveMultiStreamWidget$liveLayoutManager$1.f109627x = false;
                qVarV1.f220439k = true;
                qVarV1.f220434f = -1;
                qVarV1.f220435g = false;
                qVarV1.f220436h = -1;
                qVarV1.f220437i = -1;
                qVarV1.f220438j = false;
                qVarV1.f220442n = true;
                qVarV1.f220440l = "";
                x1(linkedList);
            } else {
                K0(8);
            }
            ((zd2.x6) P0(zd2.x6.class)).f444332f.observe(this, new wx(this));
            ((zd2.x6) P0(zd2.x6.class)).f444336m.observe(this, new yx(this));
            ((zd2.x6) P0(zd2.x6.class)).f444337n.observe(this, new zx(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", "multiStreamUnMount: " + hashCode(), null);
        this.f106683t = true;
        qb2.nc.f334695h.f(13);
        if (((oh5.n) this.f106680q).isInitialized()) {
            ec2.q qVarV1 = v1();
            qVarV1.getClass();
            HashMap map = ec2.d.f220409a;
            h90 h90Var = (h90) ((fy) qVarV1.f220429a).W0(h90.class);
            xh0.w wVarY1 = h90Var != null ? h90Var.y1() : null;
            com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlayerManager", "onDestroy curPlayer: " + wVarY1, null);
            HashMap map2 = ec2.d.f220409a;
            for (Map.Entry entry : map2.entrySet()) {
                if (!kotlin.jvm.internal.o.b(entry.getValue(), wVarY1)) {
                    xh0.w.s((xh0.w) entry.getValue(), true, false, false, 6, null);
                    ((xh0.t) ((xh0.w) entry.getValue())).x();
                }
            }
            map2.clear();
            qVarV1.f220439k = false;
            qVarV1.f220434f = -1;
            qVarV1.f220435g = false;
            qVarV1.f220436h = -1;
            qVarV1.f220437i = -1;
            qVarV1.f220438j = false;
            qVarV1.f220442n = true;
            qVarV1.f220440l = "";
        }
        if (((oh5.n) this.f106681r).isInitialized()) {
            jc2.c cVar = t1().w().f279113h;
            cVar.f279098c.post(new jc2.b(cVar));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void f1(Configuration configuration) {
        ec2.q qVarV1 = v1();
        qVarV1.getClass();
        if (com.tencent.mm.ui.oj.Q()) {
            MultiStreamRecyclerView multiStreamRecyclerView = qVarV1.f220430b;
            int childCount = multiStreamRecyclerView.getChildCount();
            if (childCount >= 0) {
                int i16 = 0;
                while (true) {
                    com.tencent.mm.sdk.platformtools.m2.j("MultiStreamWidget", "multistream onConfigurationChanged pos: " + i16, null);
                    View childAt = multiStreamRecyclerView.getChildAt(i16);
                    FinderLiveMultiStreamViewLayout finderLiveMultiStreamViewLayout = childAt instanceof FinderLiveMultiStreamViewLayout ? (FinderLiveMultiStreamViewLayout) childAt : null;
                    if (finderLiveMultiStreamViewLayout != null) {
                        finderLiveMultiStreamViewLayout.f(true);
                    }
                    if (i16 == childCount) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            MultiStreamRecyclerView multiStreamRecyclerView2 = qVarV1.f220430b;
            int i17 = qVarV1.f220441m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(multiStreamRecyclerView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/multistream/FinderLiveMultiStreamWidget", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Undefined", "scrollToPosition", "(I)V");
            multiStreamRecyclerView2.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(multiStreamRecyclerView2, "com/tencent/mm/plugin/finder/live/multistream/FinderLiveMultiStreamWidget", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final ic2.h t1() {
        return (ic2.h) ((oh5.n) this.f106681r).getValue();
    }

    public String u1() {
        return ((zd2.v0) ((zd2.v0) P0(zd2.v0.class)).business(zd2.v0.class)).h4();
    }

    public final ec2.q v1() {
        return (ec2.q) ((oh5.n) this.f106680q).getValue();
    }

    public void w1(int i16) {
        ((zd2.v0) P0(zd2.v0.class)).D1 = !((zd2.v0) P0(zd2.v0.class)).D1;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) P0(zd2.v0.class)).D1);
        this.f106679p.statusChange(aj0.b.S2, bundle);
    }

    public final void x1(LinkedList linkedList) {
        String str;
        StringBuilder sb6 = new StringBuilder("updateMultiStream size: ");
        sb6.append(linkedList.size());
        sb6.append(" multiStreamData =  ");
        StringBuilder sb7 = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sz3 sz3Var = (sz3) it.next();
            StringBuilder sb8 = new StringBuilder("stream_id: ");
            sb8.append(sz3Var.f410319e);
            sb8.append(" desc: ");
            String str2 = sz3Var.f410320f;
            if (str2 != null) {
                byte[] bArrDecode = Base64.decode(str2, 0);
                kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                str = new String(bArrDecode, wk5.c.f393260a);
            } else {
                str = "";
            }
            sb8.append(str);
            sb8.append(" cdnSize: ");
            sb8.append(sz3Var.f410318d.f409431m.size());
            sb8.append('\n');
            sb7.append(sb8.toString());
        }
        String string = sb7.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", sb6.toString(), null);
        if (linkedList.size() <= 0) {
            return;
        }
        ah0.v.V(new ey(linkedList, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", "multiStreamMount: " + hashCode(), null);
        this.f106683t = false;
    }
}
