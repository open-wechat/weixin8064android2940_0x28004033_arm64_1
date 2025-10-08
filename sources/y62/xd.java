package y62;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import wq4.v61;

/* loaded from: classes3.dex */
public final class xd extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f432146m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f432147n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f432148o;

    /* renamed from: p, reason: collision with root package name */
    public d72.c0 f432149p;

    /* renamed from: q, reason: collision with root package name */
    public yj2.u f432150q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f432151r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f432152s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f432153t;

    /* renamed from: u, reason: collision with root package name */
    public Bitmap f432154u;

    /* renamed from: v, reason: collision with root package name */
    public int[] f432155v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f432156w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432146m = "Finder.LiveDanmakuController";
        this.f432147n = oh5.h.a(ud.f431903d);
        this.f432148o = oh5.h.a(new hd(this, store));
        this.f432151r = oh5.h.a(wd.f432064d);
        this.f432152s = oh5.h.a(vd.f431980d);
        this.f432153t = oh5.h.a(yc.f432252d);
        this.f432156w = oh5.h.a(xc.f432145d);
    }

    public final void N3(String str, View view, boolean z16) {
        com.tencent.mm.plugin.finder.live.plugin.sg sgVar;
        View view2;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
        if (kcVar == null || (sgVar = (com.tencent.mm.plugin.finder.live.plugin.sg) kcVar.getPlugin(com.tencent.mm.plugin.finder.live.plugin.sg.class)) == null || (view2 = sgVar.f108272w) == null) {
            return;
        }
        String str2 = this.f432146m;
        if (z16) {
            zd2.q1 q1VarE3 = ((zd2.b2) business(zd2.b2.class)).E3();
            if ((q1VarE3 != null ? q1VarE3.f444008a : null) == zd2.w1.f444293e) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = 0;
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(" root final topMargin:");
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                sb6.append(marginLayoutParams2 != null ? Integer.valueOf(marginLayoutParams2.topMargin) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                return;
            }
        }
        int[] iArr = new int[2];
        view2.getLocationInWindow(iArr);
        int height = iArr[1] + view2.getHeight();
        if (height > 0) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = (I3() ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36550dv) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36543dn)) + height;
            }
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str);
        sb7.append(" root final topMargin:");
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        sb7.append(marginLayoutParams4 != null ? Integer.valueOf(marginLayoutParams4.topMargin) : null);
        sb7.append(",anchorBottomPoxY:");
        sb7.append(height);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
    }

    public final void O3(String str) {
        oh5.f0 f0Var;
        yj2.o oVar;
        if ((this.f432149p == null || this.f432150q == null) ? false : true) {
            return;
        }
        boolean zI3 = I3();
        yj2.e0 e0VarA = yj2.e0.f437303d.a(((zd2.b2) business(zd2.b2.class)).G3(), ((zd2.b2) business(zd2.b2.class)).E3(), ((zd2.b2) business(zd2.b2.class)).f443587f);
        String str2 = this.f432146m;
        if (e0VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, str + " checkInit but config is null", null);
            return;
        }
        zd2.b2 b2Var = (zd2.b2) business(zd2.b2.class);
        vo.a aVar = e0VarA.f437308c;
        b2Var.P3(aVar != null ? aVar.f385208h : 1.0f);
        ((zd2.b2) business(zd2.b2.class)).R3(aVar != null ? aVar.f385202b : 0);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" checkInit old config:");
        yj2.u uVar = this.f432150q;
        sb6.append((uVar == null || (oVar = uVar.f437371d) == null) ? null : ((yj2.e) oVar).f437297c);
        sb6.append("\nnew config:");
        sb6.append(e0VarA);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        View viewG3 = G3(R.id.i79, R.id.i78);
        if (viewG3 == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, str + " init view but root view is null!", null);
            return;
        }
        int iIntValue = ((Number) x52.nl.f420414b3.p()).intValue();
        yj2.p pVar = iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? (yj2.p) viewG3.findViewById(R.id.jfa) : (yj2.p) viewG3.findViewById(R.id.jfa) : (yj2.p) viewG3.findViewById(R.id.cq_) : (yj2.p) viewG3.findViewById(R.id.cq8);
        if (pVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, str + " init view but bullet view is null!", null);
            return;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str);
        sb7.append(" isLandscape:");
        sb7.append(zI3);
        sb7.append(", initView bullet:");
        sb7.append(pVar.getView());
        sb7.append(" root origin topMargin:");
        ViewGroup.LayoutParams layoutParams = viewG3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        sb7.append(marginLayoutParams != null ? Integer.valueOf(marginLayoutParams.topMargin) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
        N3(str, viewG3, zI3);
        View viewFindViewById = viewG3.findViewById(R.id.b1w);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        pVar.setAnchorView(viewFindViewById);
        yj2.u uVar2 = new yj2.u(getStore().getLiveRoomData(), pVar, e0VarA, (di5.p) ((oh5.n) this.f432148o).getValue());
        this.f432150q = uVar2;
        yj2.o oVar2 = uVar2.f437371d;
        if (oVar2 != null) {
            yj2.p pVar2 = uVar2.f437368a;
            pVar2.e(oVar2, null);
            View view = pVar2.getView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuAdapter", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuAdapter", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(uVar2.f437370c, "onAttach but manager is null!", null);
        }
        d72.c0 c0Var = new d72.c0(viewG3, this);
        this.f432149p = c0Var;
        c0Var.c(0);
    }

    public final Runnable P3() {
        return (Runnable) ((oh5.n) this.f432147n).getValue();
    }

    public final void Q3(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j(this.f432146m, source.concat(" hide!"), null);
        yj2.u uVar = this.f432150q;
        if (uVar != null) {
            yj2.o oVar = uVar.f437371d;
            if (oVar != null) {
                ((yj2.e) oVar).n();
            }
            yj2.p pVar = uVar.f437368a;
            pVar.onDetach();
            View view = pVar.getView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuAdapter", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/bullet/LiveDanmakuAdapter", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        d72.c0 c0Var = this.f432149p;
        if (c0Var != null) {
            c0Var.c(8);
        }
        com.tencent.mm.plugin.finder.view.nb nbVar = com.tencent.mm.plugin.finder.view.nb.f124668a;
        if (nbVar.b()) {
            ah0.v.B(P3());
            nbVar.a();
        }
        this.f432149p = null;
        this.f432150q = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void R3(byte[] r19) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.xd.R3(byte[]):void");
    }

    public final synchronized void S3(String source, boolean z16) {
        kotlin.jvm.internal.o.g(source, "source");
        if (z16) {
            O3(source);
        }
        T3(source);
        if (z16) {
            U3(source.concat("_updateConfig"));
        }
    }

    public final void T3(String str) {
        yj2.o oVar;
        boolean z16 = (this.f432149p == null || this.f432150q == null) ? false : true;
        boolean zI3 = I3();
        yj2.e0 e0VarA = yj2.e0.f437303d.a(((zd2.b2) business(zd2.b2.class)).G3(), ((zd2.b2) business(zd2.b2.class)).E3(), ((zd2.b2) business(zd2.b2.class)).f443587f);
        String str2 = this.f432146m;
        if (e0VarA == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, str + " updateConfig but create config null!", null);
            return;
        }
        View viewG3 = G3(R.id.i79, R.id.i78);
        if (viewG3 != null) {
            N3(str, viewG3, zI3);
        }
        yj2.u uVar = this.f432150q;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str + " updateConfig hasInit:" + z16 + ", isLandscape:" + zI3 + ", commentConfig:" + ((zd2.b2) business(zd2.b2.class)).E3() + ", cacheDanmakuConfig:" + ((uVar == null || (oVar = uVar.f437371d) == null) ? null : ((yj2.e) oVar).f437297c) + ", liveDanmakuConfig:" + e0VarA, null);
        yj2.u uVar2 = this.f432150q;
        if (uVar2 != null) {
            yj2.o oVar2 = uVar2.f437371d;
            if (oVar2 != null) {
                ((yj2.e) oVar2).f437297c = e0VarA;
            }
            if (oVar2 != null) {
                ((yj2.e) oVar2).k(zI3);
            }
        }
        zd2.b2 b2Var = (zd2.b2) business(zd2.b2.class);
        vo.a aVar = e0VarA.f437308c;
        b2Var.P3(aVar != null ? aVar.f385208h : 1.0f);
        ((zd2.b2) business(zd2.b2.class)).R3(aVar != null ? aVar.f385202b : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void U3(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "LiveDanmaku_step2_"
            monitor-enter(r5)
            java.lang.Class<zd2.b2> r1 = zd2.b2.class
            androidx.lifecycle.c1 r1 = r5.business(r1)     // Catch: java.lang.Throwable -> L70
            zd2.b2 r1 = (zd2.b2) r1     // Catch: java.lang.Throwable -> L70
            zd2.q1 r2 = r1.f443601w     // Catch: java.lang.Throwable -> L70
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L33
            zd2.w1 r2 = r2.f444008a     // Catch: java.lang.Throwable -> L70
            if (r2 == 0) goto L33
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L70
            if (r2 == 0) goto L28
            if (r2 != r3) goto L22
            java.util.List r1 = r1.F3()     // Catch: java.lang.Throwable -> L70
            goto L34
        L22:
            oh5.j r6 = new oh5.j     // Catch: java.lang.Throwable -> L70
            r6.<init>()     // Catch: java.lang.Throwable -> L70
            throw r6     // Catch: java.lang.Throwable -> L70
        L28:
            boolean r2 = r1.G3()     // Catch: java.lang.Throwable -> L70
            if (r2 == 0) goto L33
            java.util.List r1 = r1.L3()     // Catch: java.lang.Throwable -> L70
            goto L34
        L33:
            r1 = r4
        L34:
            if (r1 == 0) goto L6e
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L70
            r2 = r2 ^ r3
            if (r2 == 0) goto L6e
            r5.O3(r6)     // Catch: java.lang.Throwable -> L70
            yj2.u r2 = r5.f432150q     // Catch: java.lang.Throwable -> L70
            if (r2 == 0) goto L61
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L70
            r3.append(r6)     // Catch: java.lang.Throwable -> L70
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.o.g(r6, r0)     // Catch: java.lang.Throwable -> L70
            yj2.o r0 = r2.f437371d     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L5e
            yj2.h0 r0 = (yj2.h0) r0     // Catch: java.lang.Throwable -> L70
            r0.c(r1, r6)     // Catch: java.lang.Throwable -> L70
        L5e:
            oh5.f0 r6 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L70
            goto L62
        L61:
            r6 = r4
        L62:
            if (r6 != 0) goto L6b
            java.lang.String r6 = r5.f432146m     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "LiveDanmaku_step2_updateDanmaku but adapter is null!"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r0, r4)     // Catch: java.lang.Throwable -> L70
        L6b:
            r1.clear()     // Catch: java.lang.Throwable -> L70
        L6e:
            monitor-exit(r5)
            return
        L70:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.xd.U3(java.lang.String):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f432146m, "onLiveActivate", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        U3("onLiveStart");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        ld2.u.p(this, null, null, new jd(this, null), 3, null);
        ld2.u.p(this, null, null, new ld(this, null), 3, null);
        ld2.u.p(this, null, null, new od(this, null), 3, null);
        ld2.u.p(this, null, null, new qd(this, null), 3, null);
        ld2.u.p(this, null, null, new sd(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Q3("onViewUnmount");
    }
}
