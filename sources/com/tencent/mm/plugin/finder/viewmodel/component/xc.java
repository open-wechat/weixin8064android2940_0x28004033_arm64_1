package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class xc extends UIComponent {

    /* renamed from: d */
    public final ConcurrentSkipListSet f128287d;

    /* renamed from: e */
    public final LinkedList f128288e;

    /* renamed from: f */
    public final h32.u f128289f;

    /* renamed from: g */
    public BaseFeedLoader f128290g;

    /* renamed from: h */
    public RecyclerView f128291h;

    /* renamed from: i */
    public final oh5.g f128292i;

    /* renamed from: m */
    public final oh5.g f128293m;

    /* renamed from: n */
    public volatile bc f128294n;

    /* renamed from: o */
    public final Set f128295o;

    /* renamed from: p */
    public int f128296p;

    /* renamed from: q */
    public final ConcurrentHashMap f128297q;

    /* renamed from: r */
    public qo2.v f128298r;

    /* renamed from: s */
    public int f128299s;

    /* renamed from: t */
    public long f128300t;

    /* renamed from: u */
    public int f128301u;

    /* renamed from: v */
    public final AtomicInteger f128302v;

    /* renamed from: w */
    public boolean f128303w;

    /* renamed from: x */
    public static final ConcurrentSkipListSet f128284x = new ConcurrentSkipListSet();

    /* renamed from: y */
    public static final List f128285y = ph5.c0.i(0, 2, 1, 8, 3);

    /* renamed from: z */
    public static final List f128286z = ph5.c0.i(tb.f127893e, tb.f127894f, tb.f127897i, tb.f127899n, tb.f127900o, tb.f127901p, tb.f127902q, tb.f127903r, tb.f127904s, tb.f127905t, tb.f127906u);
    public static final Map A = ph5.c1.j(new oh5.l(6, 5), new oh5.l(1001, 1), new oh5.l(1000, 11), new oh5.l(1002, 10), new oh5.l(1003, 9));

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f128287d = new ConcurrentSkipListSet();
        this.f128288e = new LinkedList();
        this.f128289f = new h32.u();
        this.f128292i = oh5.h.a(sc.f127762d);
        this.f128293m = oh5.h.a(wc.f128183d);
        this.f128295o = new LinkedHashSet();
        this.f128297q = new ConcurrentHashMap();
        f128284x.clear();
        this.f128299s = -1;
        this.f128301u = -1;
        this.f128302v = new AtomicInteger(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(com.tencent.mm.plugin.finder.viewmodel.component.xc r22, int r23, com.tencent.mm.plugin.finder.viewmodel.component.tb r24, com.tencent.mm.protocal.protobuf.FinderObject r25, java.util.List r26, boolean r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.xc.B3(com.tencent.mm.plugin.finder.viewmodel.component.xc, int, com.tencent.mm.plugin.finder.viewmodel.component.tb, com.tencent.mm.protocal.protobuf.FinderObject, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(com.tencent.mm.plugin.finder.viewmodel.component.xc r21, wq4.al2 r22, int r23, com.tencent.mm.protocal.protobuf.FinderObject r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.xc.C3(com.tencent.mm.plugin.finder.viewmodel.component.xc, wq4.al2, int, com.tencent.mm.protocal.protobuf.FinderObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void D3(xc xcVar, long j16, long j17, String str) {
        xcVar.getClass();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[6];
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(xcVar.getContext());
        lVarArr[0] = new oh5.l("finder_tab_context_id", jzVarF != null ? jzVarF.f126836q : null);
        jz jzVarF2 = fzVar.f(xcVar.getContext());
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        jz jzVarF3 = fzVar.f(xcVar.getContext());
        lVarArr[2] = new oh5.l("comment_scene", jzVarF3 != null ? Integer.valueOf(jzVarF3.f126830m) : null);
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(j16));
        lVarArr[4] = new oh5.l("sflow_feedid", ah0.v.t(j17));
        lVarArr[5] = new oh5.l("session_buffer", str);
        ((kq1.a) vVar).lc("delete_strengthen_flow", ph5.c1.j(lVarArr), 25496);
    }

    public static final Object E3(xc xcVar, int i16, al2 al2Var, List list, Continuation continuation) {
        Object objG;
        boolean z16 = xcVar.getContext() instanceof FinderShareFeedRelUI;
        oh5.f0 f0Var = oh5.f0.f319900a;
        return (!z16 && (objG = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new vc(xcVar, i16, list, al2Var, null), continuation)) == uh5.a.f373049d) ? objG : f0Var;
    }

    public final void F3(List stats) {
        kotlin.jvm.internal.o.g(stats, "stats");
        if (stats.isEmpty()) {
            return;
        }
        synchronized (this.f128288e) {
            LinkedList linkedList = this.f128288e;
            if (linkedList.size() > 1) {
                ph5.g0.t(linkedList, new cc());
            }
            if (stats.size() > 5) {
                stats = stats.subList(0, 5);
            }
            for (int size = (stats.size() + this.f128288e.size()) - 5; size > 0; size--) {
                if (!this.f128288e.isEmpty()) {
                    this.f128288e.removeFirst();
                }
            }
            this.f128288e.addAll(stats);
        }
    }

    public final void G3(int i16, FinderObject finderObject) {
        FinderObject finderObject2;
        if (finderObject == null) {
            return;
        }
        bc bcVar = this.f128294n;
        if ((bcVar == null || (finderObject2 = bcVar.f125855a) == null || finderObject.getId() != finderObject2.getId()) ? false : true) {
            bc bcVar2 = this.f128294n;
            if (bcVar2 != null && i16 == bcVar2.f125856b) {
                this.f128289f.f258829a.d();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.EnhanceFeedUIC", "[cancelRunningEnhance] type=" + i16 + " requestObj=" + N3(finderObject), null);
    }

    public final ub I3(long j16) {
        ub ubVar = (ub) this.f128297q.get(Long.valueOf(j16));
        return ubVar == null ? new ub(j16, 0L, 0) : ubVar;
    }

    public final to2.w1 J3() {
        return (to2.w1) this.f128293m.getValue();
    }

    public final boolean K3(FinderItem finderItem, boolean z16) {
        boolean z17 = false;
        if (finderItem != null) {
            long id6 = finderItem.getId();
            jm2.g1 g1Var = jm2.m1.f281150g;
            boolean zBooleanValue = ((Boolean) jm2.m1.f281151h.k(finderItem.getFeedObject()).f319907d).booleanValue();
            ub ubVarI3 = I3(id6);
            if (zBooleanValue && ((!z16 && ubVarI3.f128006c == 1) || (z16 && ubVarI3.f128006c >= 1))) {
                z17 = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.EnhanceFeedUIC", "[isFinWatchAndLike] feedId:" + ah0.v.t(id6) + " fromLike:" + z16 + " isLike:" + zBooleanValue + " replayCount:" + ubVarI3.f128006c + " isFinWatchAndLike:" + z17, null);
        }
        return z17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x040c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L3(int r23, h42.a r24, wq4.al2 r25, di5.a r26) {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.xc.L3(int, h42.a, wq4.al2, di5.a):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:340:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x04e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M3(int r26, com.tencent.mm.plugin.finder.viewmodel.component.tb r27, wq4.al2 r28, com.tencent.mm.plugin.finder.storage.FinderItem r29, wq4.u06 r30, int r31, long r32) {
        /*
            Method dump skipped, instructions count: 1390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.xc.M3(int, com.tencent.mm.plugin.finder.viewmodel.component.tb, wq4.al2, com.tencent.mm.plugin.finder.storage.FinderItem, wq4.u06, int, long):void");
    }

    public final String N3(FinderObject finderObject) {
        return ah0.v.t(finderObject.getId()) + '#' + finderObject.getNickname();
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        ((ej2.b0) ((oh5.n) this.f128292i).getValue()).d();
        this.f128297q.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128287d = new ConcurrentSkipListSet();
        this.f128288e = new LinkedList();
        this.f128289f = new h32.u();
        this.f128292i = oh5.h.a(sc.f127762d);
        this.f128293m = oh5.h.a(wc.f128183d);
        this.f128295o = new LinkedHashSet();
        this.f128297q = new ConcurrentHashMap();
        f128284x.clear();
        this.f128299s = -1;
        this.f128301u = -1;
        this.f128302v = new AtomicInteger(0);
    }
}
