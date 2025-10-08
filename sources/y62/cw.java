package y62;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritBuffView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoneView;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.e14;
import wq4.jo1;
import wq4.x60;
import wq4.z55;

/* loaded from: classes3.dex */
public final class cw extends d72.b implements h72.c {

    /* renamed from: m */
    public final String f430411m;

    /* renamed from: n */
    public int f430412n;

    /* renamed from: o */
    public kotlinx.coroutines.q2 f430413o;

    /* renamed from: p */
    public String f430414p;

    /* renamed from: q */
    public x60 f430415q;

    /* renamed from: r */
    public qb2.h4 f430416r;

    /* renamed from: s */
    public final kotlinx.coroutines.flow.h2 f430417s;

    /* renamed from: t */
    public final DecimalFormat f430418t;

    /* renamed from: u */
    public boolean f430419u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430411m = "Finder.PKCritController";
        this.f430414p = "";
        this.f430417s = kotlinx.coroutines.flow.q2.b(1, 0, zk5.u.DROP_OLDEST, 2, null);
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        this.f430418t = decimalFormat;
    }

    public static final void N3(cw cwVar, String str) {
        cwVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(cwVar.f430411m, "jumpGiftPanel giftId:" + str, null);
        e14 e14Var = new e14();
        if (str == null) {
            str = "";
        }
        e14Var.set(0, str);
        e14Var.set(1, Boolean.TRUE);
        ((zd2.k2) cwVar.business(zd2.k2.class)).f443873p.postValue(e14Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:136:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x036b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(y62.cw r22, wq4.x60 r23, long r24, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.cw.O3(y62.cw, wq4.x60, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void P3(qb2.h4 h4Var) {
        StringBuilder sb6 = new StringBuilder("emitBattleData lastBattleData:");
        qb2.h4 h4Var2 = this.f430416r;
        sb6.append(h4Var2 != null ? h4Var2.hashCode() : 0);
        sb6.append(", curBattle:");
        sb6.append(h4Var != null ? h4Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(this.f430411m, sb6.toString(), null);
        this.f430416r = h4Var;
        ((kotlinx.coroutines.flow.p2) this.f430417s).e(h4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.ViewGroup Q3() {
        /*
            r8 = this;
            java.lang.Class<ka2.w> r0 = ka2.w.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r8.E3(r0)
            ka2.w r0 = (ka2.w) r0
            r1 = 0
            if (r0 == 0) goto L1b
            android.view.View r0 = r0.w1()
            if (r0 == 0) goto L1b
            r2 = 2131305536(0x7f092440, float:1.8229246E38)
            android.view.View r0 = r0.findViewById(r2)
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            goto L1c
        L1b:
            r0 = r1
        L1c:
            java.lang.Class<ka2.w> r2 = ka2.w.class
            com.tencent.mm.plugin.finder.live.plugin.i r2 = r8.E3(r2)
            ka2.w r2 = (ka2.w) r2
            if (r2 == 0) goto L41
            java.lang.Class<zd2.v0> r3 = zd2.v0.class
            androidx.lifecycle.c1 r3 = r8.business(r3)
            zd2.v0 r3 = (zd2.v0) r3
            java.lang.String r3 = r3.f444185n
            q92.b r2 = r2.x1()
            q92.a r2 = (q92.a) r2
            wa2.l0 r2 = r2.e(r3)
            if (r2 == 0) goto L41
            android.widget.FrameLayout r2 = r2.getAnchorCriticalLayout()
            goto L42
        L41:
            r2 = r1
        L42:
            java.lang.Class<zd2.d4> r3 = zd2.d4.class
            androidx.lifecycle.c1 r3 = r8.business(r3)
            zd2.d4 r3 = (zd2.d4) r3
            java.util.List r3 = r3.f443706s
            int r3 = r3.size()
            if (r3 <= 0) goto La1
            java.lang.Class<zd2.d4> r1 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r8.business(r1)
            zd2.d4 r1 = (zd2.d4) r1
            java.util.List r1 = r1.f443714w
            java.lang.String r3 = "<get-audienceLinkMicUserList>(...)"
            kotlin.jvm.internal.o.f(r1, r3)
            monitor-enter(r1)
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9e
            r3.<init>()     // Catch: java.lang.Throwable -> L9e
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Throwable -> L9e
        L6b:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L9e
            if (r5 == 0) goto L88
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L9e
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> L9e
            java.lang.Boolean r6 = r6.f422738t     // Catch: java.lang.Throwable -> L9e
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L9e
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)     // Catch: java.lang.Throwable -> L9e
            r6 = r6 ^ 1
            if (r6 == 0) goto L6b
            r3.add(r5)     // Catch: java.lang.Throwable -> L9e
            goto L6b
        L88:
            monitor-exit(r1)
            boolean r1 = r3.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L97
            if (r2 == 0) goto L9d
            r2.removeAllViews()
            goto L9d
        L97:
            if (r0 == 0) goto L9c
            r0.removeAllViews()
        L9c:
            r0 = r2
        L9d:
            return r0
        L9e:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        La1:
            if (r0 == 0) goto La6
            r0.removeAllViews()
        La6:
            if (r2 == 0) goto Lab
            r2.removeAllViews()
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.cw.Q3():android.view.ViewGroup");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int R3(java.lang.String r5) {
        /*
            r4 = this;
            int r0 = r4.f430412n
            r1 = 6
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            r3 = 0
            if (r0 != r1) goto L3c
            androidx.lifecycle.c1 r0 = r4.business(r2)
            zd2.v0 r0 = (zd2.v0) r0
            java.lang.String r0 = r0.f444185n
            boolean r0 = kotlin.jvm.internal.o.b(r0, r5)
            if (r0 != 0) goto L24
            if (r5 == 0) goto L21
            int r0 = r5.length()
            if (r0 != 0) goto L1f
            goto L21
        L1f:
            r0 = r3
            goto L22
        L21:
            r0 = 1
        L22:
            if (r0 == 0) goto L3c
        L24:
            wq4.x60 r0 = r4.f430415q
            if (r0 == 0) goto L3c
            r1 = 5
            java.util.LinkedList r0 = r0.getList(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = ph5.n0.X(r0)
            wq4.z55 r0 = (wq4.z55) r0
            if (r0 == 0) goto L3c
            int r0 = r0.getInteger(r3)
            r3 = r0
        L3c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getPKExtraTimes ret:"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = ", curStage:"
            r0.append(r1)
            int r1 = r4.f430412n
            r0.append(r1)
            java.lang.String r1 = ", finderUserName:"
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = ", anchorUsername:"
            r0.append(r5)
            androidx.lifecycle.c1 r5 = r4.business(r2)
            zd2.v0 r5 = (zd2.v0) r5
            java.lang.String r5 = r5.f444185n
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r0 = 0
            java.lang.String r1 = r4.f430411m
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.cw.R3(java.lang.String):int");
    }

    public final String S3(x60 x60Var) {
        z55 z55Var;
        kotlin.jvm.internal.o.g(x60Var, "<this>");
        StringBuilder sb6 = new StringBuilder("current_stage:");
        sb6.append(x60Var.getInteger(8));
        sb6.append(", stage_time_left:");
        sb6.append(x60Var.getInteger(9));
        sb6.append(", crit_quest_id:");
        sb6.append(x60Var.getString(11));
        sb6.append(", delivery_crit_quest:");
        sb6.append(x60Var.getBoolean(6));
        sb6.append(", reward:");
        LinkedList list = x60Var.getList(5);
        sb6.append((list == null || (z55Var = (z55) ph5.n0.X(list)) == null) ? null : Integer.valueOf(z55Var.getInteger(0)));
        sb6.append(", progress:");
        LinkedList list2 = x60Var.getList(4);
        sb6.append(list2 != null ? ph5.n0.e0(list2, null, null, null, 0, null, jv.f431048d, 31, null) : null);
        return sb6.toString();
    }

    public final void T3(boolean z16) {
        ArrayList arrayList;
        if (((zd2.d4) business(zd2.d4.class)).f443706s.size() > 0) {
            List list = ((zd2.d4) business(zd2.d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!kotlin.jvm.internal.o.b(((xd2.p) obj).f422738t, Boolean.TRUE)) {
                        arrayList.add(obj);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                xd2.p pVar = (xd2.p) it.next();
                ka2.w wVar = (ka2.w) E3(ka2.w.class);
                if (wVar != null) {
                    wa2.l0 l0VarE = ((q92.a) wVar.x1()).e(pVar.f422721c);
                    if (l0VarE != null) {
                        l0VarE.j(z16);
                    }
                }
            }
        }
    }

    public final void U3(ld2.g1 giftShowInfo) {
        Object next;
        kotlin.jvm.internal.o.g(giftShowInfo, "giftShowInfo");
        com.tencent.mm.sdk.platformtools.m2.j(this.f430411m, "onShowGiftInfo curStage:" + this.f430412n + ", giftShowInfo.targetUserName:" + giftShowInfo.f297641s, null);
        int integer = giftShowInfo.f297632g.getInteger(12);
        if (this.f430412n == 6 || integer > 0) {
            String str = giftShowInfo.f297641s;
            boolean z16 = true;
            if (!kotlin.jvm.internal.o.b(str, ((zd2.v0) business(zd2.v0.class)).f444185n)) {
                List list = ((zd2.d4) business(zd2.d4.class)).f443714w;
                kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
                synchronized (list) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        xd2.p pVar = (xd2.p) next;
                        if (kotlin.jvm.internal.o.b(pVar.f422738t, Boolean.FALSE) && kotlin.jvm.internal.o.b(str, pVar.f422721c)) {
                            break;
                        }
                    }
                }
                if (next == null) {
                    z16 = false;
                }
            }
            if (z16) {
                float integer2 = (giftShowInfo.f297632g.getInteger(10) - 100.0f) / 100.0f;
                jo1 jo1Var = (jo1) giftShowInfo.f297632g.getCustom(3);
                z52.h hVarB = jo1Var != null ? z52.h.J1.b(jo1Var) : null;
                float fR0 = hVarB != null ? hVarB.R0() : 0.0f;
                float f16 = giftShowInfo.f297635m * integer2 * fR0;
                com.tencent.mm.sdk.platformtools.m2.j(this.f430411m, "pkExtraTimes:" + integer2 + ", extraCount:" + f16 + ", price:" + fR0 + ", giftCount:" + giftShowInfo.f297635m + ", gift id:" + giftShowInfo.f297640r + ", extraValue: " + integer, null);
                Number numberValueOf = integer > 0 ? Integer.valueOf(integer) : Float.valueOf(f16);
                if (numberValueOf.floatValue() > 0.0f) {
                    ld2.u.p(this, null, null, new tv(this, giftShowInfo, numberValueOf, null), 3, null);
                }
            }
        }
    }

    public final void V3() {
        View viewW1;
        ViewGroup viewGroup;
        com.tencent.mm.sdk.platformtools.m2.j(this.f430411m, "resetCriticalLayout", null);
        ka2.w wVar = (ka2.w) E3(ka2.w.class);
        if (wVar != null) {
            ArrayList<wa2.l0> arrayListU = wVar.x1().u();
            if (arrayListU == null) {
                arrayListU = new ArrayList();
            }
            for (wa2.l0 l0Var : arrayListU) {
                FrameLayout anchorCriticalLayout = l0Var.getAnchorCriticalLayout();
                if (anchorCriticalLayout != null) {
                    anchorCriticalLayout.removeAllViews();
                }
                FrameLayout criticalGiftLayout = l0Var.getCriticalGiftLayout();
                if (criticalGiftLayout != null) {
                    criticalGiftLayout.removeAllViews();
                }
            }
        }
        ka2.w wVar2 = (ka2.w) E3(ka2.w.class);
        if (wVar2 == null || (viewW1 = wVar2.w1()) == null || (viewGroup = (ViewGroup) viewW1.findViewById(R.id.ewe)) == null) {
            return;
        }
        viewGroup.removeAllViews();
    }

    public final void W3() {
        LivePkCritBuffView livePkCritBuffView;
        ViewGroup viewGroupQ3 = Q3();
        if (viewGroupQ3 != null) {
            View childAt = viewGroupQ3.getChildAt(0);
            if (childAt == null || !(childAt instanceof LivePkCritBuffView)) {
                viewGroupQ3.removeAllViews();
                Context context = viewGroupQ3.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                livePkCritBuffView = new LivePkCritBuffView(context);
                viewGroupQ3.addView(livePkCritBuffView, new ViewGroup.LayoutParams(-1, -2));
            } else {
                livePkCritBuffView = (LivePkCritBuffView) childAt;
            }
            T3(true);
            com.tencent.mm.sdk.platformtools.m2.j(this.f430411m, "setupBuffComputingUI", null);
            livePkCritBuffView.setOnClickListener(xv.f432199d);
            livePkCritBuffView.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object X3(wq4.x60 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.cw.X3(wq4.x60, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Y3() {
        LivePkCritDoneView livePkCritDoneView;
        ViewGroup viewGroupQ3 = Q3();
        if (viewGroupQ3 != null) {
            View childAt = viewGroupQ3.getChildAt(0);
            if (childAt == null || !(childAt instanceof LivePkCritDoneView)) {
                viewGroupQ3.removeAllViews();
                Context context = viewGroupQ3.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                livePkCritDoneView = new LivePkCritDoneView(context);
                viewGroupQ3.addView(livePkCritDoneView, new ViewGroup.LayoutParams(-1, -2));
            } else {
                livePkCritDoneView = (LivePkCritDoneView) childAt;
            }
            T3(true);
            com.tencent.mm.sdk.platformtools.m2.j(this.f430411m, "setupQuestComputingUI", null);
            livePkCritDoneView.c(3, null);
            livePkCritDoneView.setOnClickListener(bw.f430334d);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new wv(this, null), 3, null);
    }

    @Override // h72.c
    public void u0() {
        P3(this.f430416r);
    }
}
