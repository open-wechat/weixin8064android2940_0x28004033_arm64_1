package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.FinderGameEventListener;
import com.tencent.mm.plugin.finder.live.view.cd;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerView;
import com.tencent.mm.plugin.finder.live.widget.cq;
import com.tencent.mm.plugin.finder.live.widget.dq;
import com.tencent.mm.plugin.finder.live.widget.so;
import com.tencent.mm.plugin.finder.live.widget.vk;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import pp2.qa;
import qb2.be;
import qb2.nc;
import wq4.hu1;
import wq4.k52;
import wq4.nv1;
import wq4.ny2;
import wq4.rv1;
import wq4.xu4;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class w7 extends UIComponent implements View.OnClickListener, com.tencent.mm.modelbase.u0 {
    public tb2.e A;
    public int B;
    public di5.l C;
    public FinderGameEventListener D;
    public final d6 E;
    public long F;
    public final oh5.g G;
    public int H;
    public final f6 I;

    /* renamed from: J */
    public int f111023J;
    public final int K;
    public final int L;

    /* renamed from: d */
    public final int f111024d;

    /* renamed from: e */
    public final int f111025e;

    /* renamed from: f */
    public aj0.c f111026f;

    /* renamed from: g */
    public com.tencent.mm.plugin.finder.live.plugin.i f111027g;

    /* renamed from: h */
    public View f111028h;

    /* renamed from: i */
    public TextView f111029i;

    /* renamed from: m */
    public final oh5.g f111030m;

    /* renamed from: n */
    public vk f111031n;

    /* renamed from: o */
    public RelativeLayout f111032o;

    /* renamed from: p */
    public View f111033p;

    /* renamed from: q */
    public View f111034q;

    /* renamed from: r */
    public View f111035r;

    /* renamed from: s */
    public TextView f111036s;

    /* renamed from: t */
    public View f111037t;

    /* renamed from: u */
    public View f111038u;

    /* renamed from: v */
    public View f111039v;

    /* renamed from: w */
    public View f111040w;

    /* renamed from: x */
    public FinderLiveTaskBannerView f111041x;

    /* renamed from: y */
    public View f111042y;

    /* renamed from: z */
    public qp2.f f111043z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f111024d = 1;
        this.f111025e = 2;
        this.f111030m = oh5.h.a(new l6(this));
        this.B = 0;
        this.E = new d6(0, 0, 3, null);
        this.G = oh5.h.a(new t6(this));
        this.H = -1;
        this.I = new v7(this);
        this.f111023J = 8;
        this.K = -1;
        this.L = 1;
    }

    public static final void B3(w7 w7Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "adjustTopContainerMargin, " + nk.h(w7Var.getActivity()), null);
        RelativeLayout relativeLayout = w7Var.f111032o;
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = ((int) w7Var.getContext().getResources().getDimension(R.dimen.dv)) + nk.h(w7Var.getActivity());
        RelativeLayout relativeLayout2 = w7Var.f111032o;
        if (relativeLayout2 == null) {
            return;
        }
        relativeLayout2.setLayoutParams(marginLayoutParams);
    }

    public static final void N3(w7 w7Var, boolean z16, boolean z17) {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var;
        n82.b bVar;
        n82.c cVarCheckActiveAndGet;
        zd2.x0 x0Var = (zd2.x0) nc.f334681a.i(zd2.x0.class);
        boolean z18 = false;
        if (!(x0Var != null && x0Var.S3()) && !w7Var.G3() && !z16 && !z17) {
            vi0.d0 d0Var = vi0.d0.f381965a;
            vi0.k kVar = vi0.d0.f381967c;
            if (kVar != null && kVar.f382044a) {
                z18 = true;
            }
            if (!z18) {
                tw4.e1.z(w7Var.getContext(), w7Var.getContext().getString(R.string.mi_), "", w7Var.getContext().getString(R.string.mib), w7Var.getContext().getString(R.string.mia), new e7(z16, w7Var), f7.f110647d);
                View view = w7Var.f111038u;
                if (view == null) {
                    return;
                }
                view.setEnabled(true);
                return;
            }
        }
        ki0.w wVar = ki0.v.f289678a;
        int size = wVar.f289679a.size();
        wVar.f289680b = 1;
        wVar.f289681c = size;
        if ((!w7Var.G3() || z16) && (k0Var = nc.f334687d) != null) {
            aj0.c.e(k0Var, aj0.b.f3780m, null, 2, null);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
        if (k0Var2 != null && (cVarCheckActiveAndGet = k0Var2.checkActiveAndGet()) != null) {
            kotlinx.coroutines.l.b(cVarCheckActiveAndGet, kotlinx.coroutines.p1.f293216c, null, new i7(w7Var, null), 2, null);
        }
        tb2.e eVar = nc.E;
        if (eVar == null || (bVar = eVar.f363005i) == null) {
            return;
        }
        kotlinx.coroutines.l.d(bVar, null, null, new k7(w7Var, z16, null), 3, null);
    }

    public static final void O3(w7 w7Var) throws JSONException {
        kotlinx.coroutines.flow.i2 i2Var;
        ny2 ny2Var;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = w7Var.f111027g;
        zw2 zw2Var = (iVar == null || (i2Var = ((zd2.z0) iVar.P0(zd2.z0.class)).f444365i) == null || (ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null) ? null : (zw2) ny2Var.getCustom(1);
        if (zw2Var == null) {
            View view = w7Var.f111038u;
            if (view != null) {
                view.setEnabled(true);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "#screenCastGameModeWayExecute ScreenCastGameMode appInfo is null", null);
            return;
        }
        String string = zw2Var.getString(1);
        if (string == null) {
            string = "";
        }
        String string2 = zw2Var.getString(4);
        String str = string2 != null ? string2 : "";
        boolean zB = com.tencent.mm.plugin.finder.assist.b3.f96532a.b(w7Var.getContext(), str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "#screenCastGameModeWayExecute screen cast game mode appName=" + string + " pkgName=" + str + " isInstalled=" + zB, null);
        if (!(str.length() > 0) || zB) {
            cd cdVar = new cd(w7Var.getContext(), null, 2, null);
            cdVar.f109839m = n7.f110830d;
            cdVar.f109837h = new o7(w7Var);
            cdVar.f109838i = new q7(w7Var, zw2Var);
            cdVar.u();
            ((yc2.h0) ((qa) bv4.n0.c(qa.class))).Ra(5);
            return;
        }
        if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
            com.tencent.mm.plugin.finder.assist.x2.f97169a.b(7);
        }
        tw4.e1.z(w7Var.getContext(), w7Var.getContext().getString(R.string.f3_, string), "", w7Var.getContext().getString(R.string.x1), w7Var.getContext().getString(R.string.sg), new l7(w7Var, zw2Var), m7.f110801d);
        View view2 = w7Var.f111038u;
        if (view2 == null) {
            return;
        }
        view2.setEnabled(true);
    }

    public final void C3() {
        dq dqVar;
        Intent intent;
        com.tencent.mm.plugin.finder.live.plugin.i iVar;
        dq dqVar2;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "afterSelectTagOperation", null);
        tb2.e eVar = this.A;
        if (eVar != null) {
            if (J3() && (iVar = this.f111027g) != null && (dqVar2 = (dq) iVar.T0(dq.class)) != null) {
                ld2.u.p(dqVar2, null, null, new cq(dqVar2, null), 3, null);
            }
            com.tencent.mm.plugin.finder.live.plugin.i iVar2 = this.f111027g;
            if (iVar2 == null || (dqVar = (dq) iVar2.T0(dq.class)) == null) {
                return;
            }
            boolean z16 = !J3();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostLocationWidget", "#setIsCanSelectNone isCanSelectNone=" + z16, null);
            MMActivity mMActivityA3 = dqVar.A3();
            if (mMActivityA3 == null || (intent = mMActivityA3.getIntent()) == null) {
                return;
            }
            intent.putExtra("poi_show_none", z16);
        }
    }

    public final void D3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "checkState state:" + this.B, null);
        if (this.B == 0) {
            View view = this.f111042y;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "checkState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "checkState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f111042y;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "checkState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "checkState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final so E3() {
        return (so) ((oh5.n) this.f111030m).getValue();
    }

    public final b32.s1 F3() {
        tb2.e eVar = this.A;
        if (eVar != null) {
            return ((zd2.v0) eVar.a(zd2.v0.class)).B4;
        }
        return null;
    }

    public final boolean G3() {
        kotlinx.coroutines.flow.i2 i2Var;
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111027g;
        return k4Var.T1((iVar == null || (i2Var = ((zd2.z0) iVar.P0(zd2.z0.class)).f444362f) == null) ? null : (hu1) ((kotlinx.coroutines.flow.g3) i2Var).getValue());
    }

    public final boolean I3() {
        kotlinx.coroutines.flow.i2 i2Var;
        ny2 ny2Var;
        zw2 zw2Var;
        LinkedList list;
        kotlinx.coroutines.flow.i2 i2Var2;
        md2.k4 k4Var = md2.k4.f304092a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111027g;
        Object obj = null;
        if (!k4Var.T1((iVar == null || (i2Var2 = ((zd2.z0) iVar.P0(zd2.z0.class)).f444362f) == null) ? null : (hu1) ((kotlinx.coroutines.flow.g3) i2Var2).getValue())) {
            return false;
        }
        com.tencent.mm.plugin.finder.live.plugin.i iVar2 = this.f111027g;
        if (iVar2 != null && (i2Var = ((zd2.z0) iVar2.P0(zd2.z0.class)).f444365i) != null && (ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) != null && (zw2Var = (zw2) ny2Var.getCustom(1)) != null && (list = zw2Var.getList(19)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer num = (Integer) next;
                if (num != null && num.intValue() == 3) {
                    obj = next;
                    break;
                }
            }
            obj = (Integer) obj;
        }
        return obj != null;
    }

    public final boolean J3() {
        kotlinx.coroutines.flow.i2 i2Var;
        k52 k52Var;
        tb2.e eVar = this.A;
        return (eVar == null || (i2Var = ((zd2.z0) eVar.a(zd2.z0.class)).f444366m) == null || (k52Var = (k52) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) == null || k52Var.getInteger(5) != 1) ? false : true;
    }

    public final void K3() {
        View view = this.f111038u;
        if (view == null) {
            return;
        }
        view.setEnabled(true);
    }

    public final void L3(boolean z16) {
        oh5.f0 f0Var;
        tb2.e eVar;
        rv1 rv1Var;
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        if (v0Var != null && v0Var.W4()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "setLiveNoticeInfo: has started live", null);
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        tb2.e eVar2 = this.A;
        h0Var.f292782d = eVar2 != null ? ((zd2.v0) eVar2.a(zd2.v0.class)).f444132c6 : null;
        tb2.e eVar3 = this.A;
        rv1 rv1VarO4 = eVar3 != null ? ((zd2.v0) eVar3.a(zd2.v0.class)).o4() : null;
        if (z16 && (eVar = this.A) != null && (rv1Var = ((zd2.v0) eVar.a(zd2.v0.class)).W4) != null) {
            xu4 xu4Var = (xu4) rv1Var.getCustom(10);
            if (xu4Var != null && xu4Var.getBoolean(0)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "setLiveNoticeInfo: is pay notice", null);
                rv1VarO4 = rv1Var;
            }
        }
        rv1 rv1Var2 = rv1VarO4;
        StringBuilder sb6 = new StringBuilder("setLiveNoticeInfo: canChangeWhiteList=");
        sb6.append(z16);
        sb6.append(", noticeId=");
        sb6.append(rv1Var2 != null ? rv1Var2.getString(4) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", sb6.toString(), null);
        if (rv1Var2 != null) {
            String string = rv1Var2.getString(4);
            if ((string == null || string.length() == 0) || (rv1Var2.getInteger(6) & 1) != 1) {
                tb2.e eVar4 = this.A;
                zd2.v0 v0Var2 = eVar4 != null ? (zd2.v0) eVar4.a(zd2.v0.class) : null;
                if (v0Var2 != null) {
                    v0Var2.W4 = null;
                    v0Var2.V4 = null;
                }
                View view = this.f111035r;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                kotlinx.coroutines.l.d(getMainScope(), null, null, new b7(rv1Var2, this, z16, h0Var, null), 3, null);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            View view2 = this.f111035r;
            if (!(view2 != null && view2.getVisibility() == 0)) {
                nv1 nv1Var = (nv1) h0Var.f292782d;
                if ((nv1Var != null ? nv1Var.getInteger(0) : 0) != 0) {
                    View view3 = this.f111035r;
                    if (view3 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view4 = this.f111037t;
                    if (view4 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    TextView textView = this.f111036s;
                    if (textView == null) {
                        return;
                    }
                    Resources resources = getRootView().getContext().getResources();
                    Object[] objArr = new Object[1];
                    nv1 nv1Var2 = (nv1) h0Var.f292782d;
                    objArr[0] = nv1Var2 != null ? Integer.valueOf(nv1Var2.getInteger(0)) : null;
                    textView.setText(resources.getString(R.string.nhp, objArr));
                    return;
                }
            }
            View view5 = this.f111035r;
            if (view5 == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC", "setLiveNoticeInfo", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:242:0x0184, code lost:
    
        if (r6 == false) goto L244;
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M3() throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.w7.M3():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x036f  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P3() throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 894
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.w7.P3():void");
    }

    public final void Q3() throws JSONException, Resources.NotFoundException {
        cc2.l8 l8Var;
        com.tencent.mm.plugin.finder.live.widget.w3 w3Var;
        P3();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        cc2.p8 p8Var = ((t5) d05.z.f207384a.a(activity).a(t5.class)).f110961e;
        if (p8Var == null || (l8Var = p8Var.f22527g) == null || (w3Var = l8Var.f22422b) == null) {
            return;
        }
        w3Var.f113501b.i();
        w3Var.f113502c.f111805J = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException, Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "onActivityResult requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i17 == -1 && i16 == 1003) {
            boolean z16 = false;
            if (intent != null && intent.getBooleanExtra("KEY_START_LIVE", false)) {
                z16 = true;
            }
            if (!z16) {
                C3();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "onActivityResult REQUEST_CODE_SELECT_TAG startLive by selected tag result", null);
                P3();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0018  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPressed() {
        /*
            r6 = this;
            com.tencent.mm.plugin.finder.live.widget.vk r0 = r6.f111031n
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            android.view.ViewGroup r3 = r0.f113449b
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L13
            r0.a()
            r0 = r2
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 != r2) goto L18
            r0 = r2
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 == 0) goto L1c
            goto L4a
        L1c:
            int r0 = r6.B
            int r3 = r6.f111024d
            r4 = 2
            r5 = 0
            if (r0 != r3) goto L33
            r6.B = r1
            aj0.c r0 = r6.f111026f
            if (r0 == 0) goto L2f
            aj0.b r1 = aj0.b.Z2
            aj0.c.e(r0, r1, r5, r4, r5)
        L2f:
            r6.D3()
            goto L4a
        L33:
            int r3 = r6.f111025e
            if (r0 != r3) goto L46
            r6.B = r1
            aj0.c r0 = r6.f111026f
            if (r0 == 0) goto L42
            aj0.b r1 = aj0.b.f3773k2
            aj0.c.e(r0, r1, r5, r4, r5)
        L42:
            r6.D3()
            goto L4a
        L46:
            boolean r2 = super.onBackPressed()
        L4a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.w7.onBackPressed():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x004c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.w7.onClick(android.view.View):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        rg0.j1.d().a(5874, this);
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_NET_SPEED_TIMESTAMP_LONG_SYNC, 0L);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Long");
        this.F = ((Long) objM).longValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dq dqVar;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f111027g;
        if (iVar != null && (dqVar = (dq) iVar.T0(dq.class)) != null) {
            dqVar.f111614n = true;
        }
        rg0.j1.d().s(5874, this);
        FinderGameEventListener finderGameEventListener = this.D;
        if (finderGameEventListener != null) {
            finderGameEventListener.dead();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        FinderLiveTaskBannerView finderLiveTaskBannerView = this.f111041x;
        if (finderLiveTaskBannerView != null) {
            finderLiveTaskBannerView.f111173p = false;
            finderLiveTaskBannerView.f111175r.removeMessages(finderLiveTaskBannerView.f111170m);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (i16 == 80) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "onRequestPermissionsResult microphone granted", null);
                M3();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostUIC", "FinderLive request permission " + i16 + " failed", null);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(getContext());
            r1Var.t(getContext().getResources().getString(R.string.e42));
            r1Var.g(getContext().getResources().getString(R.string.e41));
            r1Var.n(getContext().getResources().getString(R.string.e40));
            r1Var.l(c7.f110538a);
            r1Var.o();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        tb2.e eVar;
        qb2.p pVarN3;
        ArrayList arrayList;
        Object next;
        tb2.e eVar2;
        qb2.p pVarN32;
        com.tencent.mm.plugin.finder.live.plugin.j8 j8Var;
        p62.j0 j0Var;
        com.tencent.mm.plugin.finder.live.plugin.j8 j8Var2;
        p62.j0 j0Var2;
        RelativeLayout relativeLayout = this.f111032o;
        if (relativeLayout != null) {
            relativeLayout.post(new u6(this));
        }
        FinderLiveTaskBannerView finderLiveTaskBannerView = this.f111041x;
        if (finderLiveTaskBannerView != null) {
            finderLiveTaskBannerView.f111173p = true;
            finderLiveTaskBannerView.d();
        }
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        if ((v0Var != null ? v0Var.W4() : false) || (eVar = this.A) == null || (pVarN3 = ((zd2.v0) eVar.a(zd2.v0.class)).N3()) == null || (arrayList = pVarN3.f334755f) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((be) next).f334207b == 2) {
                    break;
                }
            }
        }
        be beVar = (be) next;
        if (beVar == null || (eVar2 = this.A) == null || (pVarN32 = ((zd2.v0) eVar2.a(zd2.v0.class)).N3()) == null) {
            return;
        }
        int i16 = pVarN32.f334753d;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (j8Var2 = (com.tencent.mm.plugin.finder.live.plugin.j8) k0Var.getPlugin(com.tencent.mm.plugin.finder.live.plugin.j8.class)) != null && (j0Var2 = j8Var2.f107057q) != null) {
            ((p62.p1) j0Var2).k(beVar, i16);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
        if (k0Var2 == null || (j8Var = (com.tencent.mm.plugin.finder.live.plugin.j8) k0Var2.getPlugin(com.tencent.mm.plugin.finder.live.plugin.j8.class)) == null || (j0Var = j8Var.f107057q) == null) {
            return;
        }
        ((p62.p1) j0Var).o();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        qb2.p pVarN3;
        ArrayList arrayList;
        tb2.e eVar;
        qb2.p pVarN32;
        com.tencent.mm.plugin.finder.live.plugin.j8 j8Var;
        p62.j0 j0Var;
        com.tencent.mm.plugin.finder.live.plugin.j8 j8Var2;
        p62.j0 j0Var2;
        tb2.e eVar2 = this.A;
        if (eVar2 != null && ((zd2.v0) eVar2.a(zd2.v0.class)).P4) {
            tb2.e eVar3 = this.A;
            if ((eVar3 == null || ((zd2.x0) eVar3.a(zd2.x0.class)).R3()) ? false : true) {
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                Object obj = null;
                if (k0Var != null && (j8Var2 = (com.tencent.mm.plugin.finder.live.plugin.j8) k0Var.getPlugin(com.tencent.mm.plugin.finder.live.plugin.j8.class)) != null && (j0Var2 = j8Var2.f107057q) != null) {
                    aj0.c.e(((p62.p1) j0Var2).f325033f, aj0.b.f3767i2, null, 2, null);
                }
                tb2.e eVar4 = this.A;
                if (eVar4 == null || (pVarN3 = ((zd2.v0) eVar4.a(zd2.v0.class)).N3()) == null || (arrayList = pVarN3.f334755f) == null) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((be) next).f334207b == 1) {
                        obj = next;
                        break;
                    }
                }
                be beVar = (be) obj;
                if (beVar == null || (eVar = this.A) == null || (pVarN32 = ((zd2.v0) eVar.a(zd2.v0.class)).N3()) == null) {
                    return;
                }
                int i16 = pVarN32.f334753d;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
                if (k0Var2 == null || (j8Var = (com.tencent.mm.plugin.finder.live.plugin.j8) k0Var2.getPlugin(com.tencent.mm.plugin.finder.live.plugin.j8.class)) == null || (j0Var = j8Var.f107057q) == null) {
                    return;
                }
                ((p62.p1) j0Var).f(beVar, i16);
            }
        }
    }
}
