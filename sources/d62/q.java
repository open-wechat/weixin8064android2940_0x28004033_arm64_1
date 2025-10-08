package d62;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import bv4.n0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.box.viewpager.FinderLiveBoxViewPager;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.plugin.gi0;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nk;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import ld2.t;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.b1;
import ph5.c0;
import qb2.vc;
import tw4.u7;
import wq4.kg1;
import wq4.ku1;
import x52.c2;
import xb5.v;
import xd2.l0;
import y62.ju;
import y62.r7;
import y62.zt;
import yc2.p0;
import yc2.q3;
import yd2.h0;
import zd2.b2;
import zd2.e0;
import zd2.g0;
import zd2.t4;
import zd2.v0;
import zd2.x0;
import zd2.y;

/* loaded from: classes3.dex */
public final class q extends com.tencent.mm.plugin.finder.live.plugin.i {
    public final int A;
    public int B;
    public boolean C;
    public final k0 D;
    public final k0 E;
    public final n F;
    public final p G;

    /* renamed from: p */
    public final MMActivity f208377p;

    /* renamed from: q */
    public final aj0.c f208378q;

    /* renamed from: r */
    public final ViewGroup f208379r;

    /* renamed from: s */
    public final TabLayout f208380s;

    /* renamed from: t */
    public final FinderLiveBoxViewPager f208381t;

    /* renamed from: u */
    public vf f208382u;

    /* renamed from: v */
    public final f62.h f208383v;

    /* renamed from: w */
    public f62.f f208384w;

    /* renamed from: x */
    public boolean f208385x;

    /* renamed from: y */
    public int f208386y;

    /* renamed from: z */
    public boolean f208387z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MMActivity context, ViewGroup root, aj0.c statusMonitor, ViewGroup viewGroup) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f208377p = context;
        this.f208378q = statusMonitor;
        this.f208379r = viewGroup;
        this.f208380s = (TabLayout) root.findViewById(R.id.nv8);
        this.f208381t = (FinderLiveBoxViewPager) root.findViewById(R.id.c8a);
        this.f208383v = new f62.h(context, S0(), statusMonitor, this);
        this.f208385x = true;
        this.f208386y = is4.a.b(context, 240);
        this.A = (int) a3.f181960a.getResources().getDimension(R.dimen.c4);
        this.B = 2;
        this.D = new j(this);
        this.E = new l(this);
        K0(8);
        this.F = new n();
        this.G = new p(this);
    }

    public final void A1() {
        f62.h hVar = this.f208383v;
        Iterator it = hVar.f226097e.iterator();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (((c62.a) it.next()).f19814g instanceof gi0) {
                break;
            } else {
                i16++;
            }
        }
        Integer numValueOf = Integer.valueOf(i16);
        int iIntValue = numValueOf.intValue();
        if (iIntValue >= 0 && iIntValue < hVar.f226097e.size()) {
            z16 = true;
        }
        if (!z16) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.B = numValueOf.intValue();
        }
    }

    public final void B1() {
        ea.i iVarK = this.f208380s.k(this.B);
        Object obj = iVarK != null ? iVarK.f219935a : null;
        f62.e eVar = obj instanceof f62.e ? (f62.e) obj : null;
        if (eVar != null) {
            ImageView imageView = eVar.f226089d;
            if (imageView != null && imageView.getVisibility() == 0) {
                return;
            }
            eVar.c(true);
            ku1 ku1Var = new ku1();
            ku1Var.set(3, 100002);
            ku1Var.set(2, this.f208377p.getString(R.string.mox));
            ku1Var.set(15, Boolean.TRUE);
            ku1Var.set(16, 1);
            ((t4) P0(t4.class)).f444091o.add(new vc(ku1Var));
        }
    }

    public final void C1() throws Resources.NotFoundException {
        String str;
        String str2;
        zt ztVar = ju.f431037w;
        ju juVar = (ju) T0(ju.class);
        if (juVar != null) {
            str = juVar.f431039n;
            if (str == null) {
                str = "";
            }
        } else {
            str = null;
        }
        ztVar.a(6, b1.d(new oh5.l("sessionid", String.valueOf(str))));
        int i16 = this.B;
        TabLayout tabLayout = this.f208380s;
        ea.i iVarK = tabLayout.k(i16);
        if (iVarK != null && !iVarK.a()) {
            iVarK.b();
        }
        ea.i iVarK2 = tabLayout.k(this.B);
        Object obj = iVarK2 != null ? iVarK2.f219935a : null;
        f62.e eVar = obj instanceof f62.e ? (f62.e) obj : null;
        if (eVar != null) {
            eVar.c(false);
        }
        FinderLiveBoxViewPager finderLiveBoxViewPager = this.f208381t;
        int currentItem = finderLiveBoxViewPager.getCurrentItem();
        int i17 = this.B;
        if (currentItem != i17) {
            finderLiveBoxViewPager.setCurrentItem(i17);
        }
        ju juVar2 = (ju) T0(ju.class);
        if (juVar2 != null && (str2 = juVar2.f431039n) != null) {
            rf2.e eVarR3 = juVar2.R3();
            eVarR3.getClass();
            String strConcat = "[updateMsgRead] sessionId = ".concat(str2);
            String str3 = eVarR3.f344920b;
            m2.j(str3, strConcat, null);
            try {
                cj0.c cVar = new cj0.c();
                cVar.f23975h = Boolean.TRUE;
                Table table = eVarR3.f344922d;
                if (table == null) {
                    kotlin.jvm.internal.o.o("msgTable");
                    throw null;
                }
                Field field = cj0.a.f23955j;
                table.updateObject((Table) cVar, (Field<Table>) field, cj0.a.f23949d.eq(str2).and(field.eq(false)));
            } catch (Exception e16) {
                m2.j(str3, "[updateMsgRead] e:" + e16.getMessage(), null);
            }
        }
        e0 e0Var = (e0) P0(e0.class);
        StringBuilder sb6 = new StringBuilder("LiveBoxSlice enterShopMsgBox: ");
        kg1 kg1Var = (kg1) e0Var.f443734m.getValue();
        sb6.append(kg1Var != null ? kg1Var.getString(1) : null);
        String str4 = sb6.toString();
        kotlin.jvm.internal.o.g(str4, "str");
        m2.j("Finder.LiveBoxSlice", "mainFlowLog ".concat(str4), null);
        kg1 kg1Var2 = (kg1) e0Var.f443734m.getValue();
        if (!(kg1Var2 != null && kg1Var2.getInteger(0) == 2)) {
            StringBuilder sb7 = new StringBuilder("LiveBoxSlice stopPollingMsg: ");
            kg1 kg1Var3 = (kg1) e0Var.f443734m.getValue();
            sb7.append(kg1Var3 != null ? kg1Var3.getString(1) : null);
            String str5 = sb7.toString();
            kotlin.jvm.internal.o.g(str5, "str");
            m2.j("Finder.LiveBoxSlice", "mainFlowLog ".concat(str5), null);
            h0 h0Var = e0Var.f443740s;
            if (h0Var != null) {
                m2.j("Finder.BoxDataStore", "stopPollingMsg", null);
                l0 l0Var = h0Var.f434912g;
                if (l0Var != null) {
                    q2 q2Var = l0Var.f422688d;
                    if (q2Var != null) {
                        o2.a(q2Var, null, 1, null);
                    }
                    l0Var.f422688d = null;
                }
            }
            kg1 kg1Var4 = new kg1();
            kg1Var4.set(0, 2);
            kg1Var4.set(1, "shopbox-" + ((x0) e0Var.business(x0.class)).f444317q.getLong(0));
            e0Var.f443734m.setValue(kg1Var4);
            e0Var.f443735n = 0L;
        }
        aj0.b bVar = aj0.b.V4;
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShow", true);
        this.f208378q.statusChange(bVar, bundle);
    }

    public final void D1(int i16) throws Resources.NotFoundException {
        m2.j("FinderLiveViewPagerComm", "switchTabLayoutAndViewPager " + i16, null);
        ea.i iVarK = this.f208380s.k(i16);
        if (iVarK != null && !iVarK.a()) {
            iVarK.b();
        }
        FinderLiveBoxViewPager finderLiveBoxViewPager = this.f208381t;
        if (finderLiveBoxViewPager.getCurrentItem() != i16) {
            finderLiveBoxViewPager.setCurrentItem(i16);
        }
        if (i16 != 1) {
            e0 e0Var = (e0) P0(e0.class);
            m2.j("Finder.LiveBoxSlice", "redDotFlowLog ".concat("resumeRedDotPolling"), null);
            h0 h0Var = e0Var.f443740s;
            if (h0Var == null) {
                return;
            }
            h0Var.f434911f = true;
            return;
        }
        e0 e0Var2 = (e0) P0(e0.class);
        m2.j("Finder.LiveBoxSlice", "redDotFlowLog ".concat("pauseRedDotPolling"), null);
        h0 h0Var2 = e0Var2.f443740s;
        if (h0Var2 != null) {
            h0Var2.f434911f = false;
        }
        m2.j("FinderLiveViewPagerComm", "redDotFlowLog ".concat("dismiss reddot"), null);
        h0 h0Var3 = ((e0) P0(e0.class)).f443740s;
        j0 j0Var = h0Var3 != null ? h0Var3.f434910e : null;
        if (j0Var != null) {
            y yVar = y.f444344d;
            Object value = j0Var.getValue();
            if (value != null) {
                yVar.invoke(value);
                j0Var.setValue(value);
            }
        }
    }

    public final void E1() throws Resources.NotFoundException {
        D1(0);
        xb xbVar = (xb) W0(xb.class);
        if (xbVar == null) {
            return;
        }
        m2.j("FinderLiveViewPagerComm", "mainFlowLog ".concat("status FINDER_LIVE_SWITCH_BOX false"), null);
        aj0.b bVar = aj0.b.V4;
        Bundle bundle = new Bundle();
        bundle.putBoolean("isShow", false);
        this.f208378q.statusChange(bVar, bundle);
        xbVar.v1();
    }

    public final void F1(String src) throws JSONException {
        kotlin.jvm.internal.o.g(src, "src");
        m2.j("FinderLiveViewPagerComm", src.concat(" switchToPublicForDanmaku"), null);
        kg1 kg1Var = (kg1) ((e0) P0(e0.class)).f443734m.getValue();
        boolean z16 = false;
        if (kg1Var != null) {
            int integer = kg1Var.getInteger(0);
            int i16 = v.f422314a;
            if (integer == 1) {
                z16 = true;
            }
        }
        if (z16) {
            ViewGroup viewGroup = this.f3734d;
            u7.m(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.d7z));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 6);
            bv4.m mVarC = n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0.Ma((p0) mVarC, q3.P1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
        v1("switchToPublicForDanmaku");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    public final void G1(Bundle bundle) {
        this.f208383v.a(bundle);
        t1();
        f62.f fVar = this.f208384w;
        if (fVar != null) {
            fVar.a();
        }
        f62.f fVar2 = this.f208384w;
        if (fVar2 != null) {
            fVar2.notifyDataSetChanged();
        }
        H1();
        A1();
    }

    public final void H1() {
        TabLayout tabLayout = this.f208380s;
        int selectedTabPosition = tabLayout.getSelectedTabPosition();
        tabLayout.n();
        Iterator it = this.f208383v.f226097e.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                w1(null);
                return;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            c62.a aVar = (c62.a) next;
            ea.i iVarL = tabLayout.l();
            boolean z16 = true;
            Integer num = 1;
            Integer num2 = num.intValue() == 0 ? num : null;
            f62.e eVar = new f62.e(iVarL, num2 != null ? num2.intValue() : 2, new o(aVar, this));
            String title = aVar.f19812e;
            kotlin.jvm.internal.o.g(title, "title");
            TextView textView = eVar.f226088c;
            if (textView != null) {
                if ((eVar.f226087b == 0 && kotlin.jvm.internal.o.b(title, textView.getContext().getString(R.string.dg7))) || kotlin.jvm.internal.o.b(title, textView.getContext().getString(R.string.dg4)) || kotlin.jvm.internal.o.b(title, textView.getContext().getString(R.string.mol))) {
                    textView.setText(title);
                } else {
                    Context context = textView.getContext();
                    Object[] objArr = new Object[1];
                    objArr[0] = t.f297797a.f(textView, title, js4.e.f284028g <= 1.0f ? 6 : 2);
                    textView.setText(context.getString(R.string.dg_, objArr));
                }
            }
            eVar.f226087b = i16;
            if (i16 != selectedTabPosition) {
                z16 = false;
            }
            tabLayout.d(eVar.f226086a, z16);
            i16 = i17;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (!((b2) P0(b2.class)).D3(v0())) {
            super.K0(i16);
            return;
        }
        super.K0(8);
        this.f106922i = i16;
        m2.j("FinderLiveViewPagerComm", "danmaku intercept visible:" + i16, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        com.tencent.mm.plugin.finder.assist.p0 p0Var = com.tencent.mm.plugin.finder.assist.p0.f96971a;
        if (iOrdinal == 42) {
            if (!p0Var.a(S0())) {
                ju juVar = (ju) T0(ju.class);
                if (!(juVar != null && juVar.S3())) {
                    return;
                }
            }
            boolean z16 = bundle != null ? bundle.getBoolean("PARAM_IS_ENTERING_COMMENT") : false;
            w1(Boolean.valueOf(z16));
            boolean z17 = !z16;
            this.f208385x = z17;
            FinderLiveBoxViewPager finderLiveBoxViewPager = this.f208381t;
            finderLiveBoxViewPager.setCanScroll(z17);
            finderLiveBoxViewPager.setEventTransferOnCantScroll(z16 ? new m(this) : null);
            return;
        }
        k0 k0Var = this.D;
        n nVar = this.F;
        TabLayout tabLayout = this.f208380s;
        aj0.c cVar = this.f208378q;
        if (iOrdinal == 238) {
            K0(0);
            s1(bundle);
            y1();
            H1();
            tabLayout.setTabIndicatorFullWidth(false);
            tabLayout.a(nVar);
            aj0.b bVar = aj0.b.V4;
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("isShow", false);
            cVar.statusChange(bVar, bundle2);
            E1();
            z1();
            ea.i iVarK = tabLayout.k(tabLayout.getSelectedTabPosition());
            if (iVarK != null) {
                ea.i iVar = iVarK.a() ^ true ? iVarK : null;
                if (iVar != null) {
                    iVar.b();
                }
            }
            ((e0) P0(e0.class)).f443734m.removeObserver(k0Var);
            ((e0) P0(e0.class)).f443734m.observe(this, k0Var);
            if (bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SHOW_REDDOT_ON_BOX_TAB_INIT", false) : false) {
                B1();
                return;
            }
            return;
        }
        if (iOrdinal != 235) {
            if (iOrdinal == 236 && p0Var.a(S0())) {
                G1(bundle);
                return;
            }
            return;
        }
        K0(0);
        s1(bundle);
        y1();
        H1();
        tabLayout.setTabIndicatorFullWidth(false);
        tabLayout.a(nVar);
        String str = "status FINDER_LIVE_SWITCH_BOX " + ((e0) P0(e0.class)).D3();
        kotlin.jvm.internal.o.g(str, "str");
        m2.j("FinderLiveViewPagerComm", "mainFlowLog ".concat(str), null);
        aj0.b bVar2 = aj0.b.V4;
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean("isShow", ((e0) P0(e0.class)).D3());
        cVar.statusChange(bVar2, bundle3);
        this.f208387z = true;
        if (!((e0) P0(e0.class)).D3()) {
            m2.j("FinderLiveViewPagerComm", "liveDataLog ".concat("curBoxObserver manually switchToPublic"), null);
            E1();
        } else if (((b2) P0(b2.class)).D3(v0())) {
            F1("initData");
        } else {
            g0 g0Var = (g0) P0(g0.class);
            if (((v0) g0Var.business(v0.class)).c5() && ((g0) g0Var.business(g0.class)).B3()) {
                m2.j("FinderLiveViewPagerComm", "change to public for charge live", null);
                v1("initData");
            }
        }
        ((e0) P0(e0.class)).f443734m.removeObserver(k0Var);
        ((e0) P0(e0.class)).f443734m.observe(this, k0Var);
        h0 h0Var = ((e0) P0(e0.class)).f443740s;
        j0 j0Var = h0Var != null ? h0Var.f434910e : null;
        if (j0Var != null) {
            j0Var.observe(this, this.E);
        }
        z1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        K0(8);
        this.f208385x = true;
        e62.a.f218978b = "";
        this.f208380s.n();
        this.f208383v.f226097e.clear();
        f62.f fVar = this.f208384w;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
        this.C = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return v0() || this.f208385x;
    }

    public final void s1(Bundle bundle) throws Resources.NotFoundException {
        vf vfVar = this.f208382u;
        if (vfVar == null) {
            return;
        }
        kotlin.jvm.internal.o.d(vfVar);
        f62.h hVar = this.f208383v;
        hVar.getClass();
        ArrayList arrayList = hVar.f226097e;
        arrayList.clear();
        String string = hVar.f226093a.getResources().getString(R.string.dg7);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        arrayList.add(0, new c62.a("", string, 0L, vfVar));
        hVar.a(bundle);
        A1();
        m2.j("FinderLiveViewPagerComm", "adjustLayout", null);
        ViewGroup viewGroup = this.f3734d;
        ViewParent parent = viewGroup.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) ((ViewGroup) parent).findViewById(R.id.f39)).getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.addRule(2, viewGroup.getId());
        }
        boolean zY = ah0.v.y(((v0) P0(v0.class)).W1, 8);
        vf vfVar2 = this.f208382u;
        if (vfVar2 != null) {
            vfVar2.K0(0);
        }
        FinderLiveBoxViewPager finderLiveBoxViewPager = this.f208381t;
        if (!zY) {
            if (v0()) {
                ViewGroup.LayoutParams layoutParams3 = finderLiveBoxViewPager.getLayoutParams();
                if (layoutParams3 != null) {
                    int iB = is4.a.b(this.f208377p, 50);
                    vf vfVar3 = this.f208382u;
                    int i16 = iB + (vfVar3 != null ? vfVar3.L : this.f208386y);
                    m2.j("FinderLiveViewPagerComm", "adjustLayout commentHeight: " + i16, null);
                    layoutParams3.height = i16;
                    this.f208386y = i16;
                    layoutParams3.width = vf.f108684y0.a();
                    ViewGroup.LayoutParams layoutParams4 = this.f208380s.getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.width = layoutParams3.width;
                    }
                }
                k4.f304092a.f(this, true);
            } else {
                ViewGroup viewGroup2 = this.f208379r;
                View viewFindViewById = viewGroup2 != null ? viewGroup2.findViewById(R.id.fox) : null;
                if (viewFindViewById != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/box/plugin/FinderLiveViewPagerCommentPlugin", "adjustLayout", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/box/plugin/FinderLiveViewPagerCommentPlugin", "adjustLayout", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.removeRule(2);
                    layoutParams6.addRule(2, viewFindViewById != null ? viewFindViewById.getId() : 0);
                    layoutParams6.bottomMargin = -is4.a.b(a3.f181960a, 16);
                }
                t1();
            }
        }
        finderLiveBoxViewPager.setOnSingleTouListener(i.f208369d);
    }

    public final void t1() {
        int i16 = nk.b(a3.f181960a).x;
        int size = this.f208383v.f226097e.size();
        FinderLiveBoxViewPager finderLiveBoxViewPager = this.f208381t;
        if (size == 1) {
            ViewGroup.LayoutParams layoutParams = finderLiveBoxViewPager.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
                this.f208386y = -2;
                layoutParams.width = i16;
            }
        } else {
            ViewGroup.LayoutParams layoutParams2 = finderLiveBoxViewPager.getLayoutParams();
            if (layoutParams2 != null) {
                int iB = is4.a.b(this.f208377p, 50);
                vf vfVar = this.f208382u;
                int i17 = iB + (vfVar != null ? vfVar.L : this.f208386y);
                StringBuilder sb6 = new StringBuilder("adjustLayout commentHeight: ");
                sb6.append(i17);
                sb6.append(" , commentPlugin?.getMaxHeight():");
                vf vfVar2 = this.f208382u;
                sb6.append(vfVar2 != null ? Integer.valueOf(vfVar2.L) : null);
                sb6.append(", contentMaxHeight\uff1a");
                sb6.append(this.f208386y);
                m2.j("FinderLiveViewPagerComm", sb6.toString(), null);
                layoutParams2.height = i17;
                this.f208386y = i17;
                layoutParams2.width = i16;
            }
        }
        finderLiveBoxViewPager.setMaxHeight(this.f208386y);
        finderLiveBoxViewPager.requestLayout();
        f62.f fVar = this.f208384w;
        if (fVar == null) {
            return;
        }
        fVar.f226091e = this.f208386y;
    }

    public final void u1(String boxId) {
        String string;
        if (!this.f208387z) {
            e62.a.f218977a.a(true);
        }
        this.f208387z = false;
        if (!(boxId == null || boxId.length() == 0)) {
            e0 e0Var = (e0) P0(e0.class);
            kotlin.jvm.internal.o.g(boxId, "boxId");
            kg1 kg1Var = new kg1();
            int i16 = v.f422314a;
            kg1Var.set(0, 1);
            kg1Var.set(1, boxId);
            e0Var.A3(kg1Var);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("event_type", 1);
                jSONObject.put("group_box_number", boxId);
                ((p0) n0.c(p0.class)).vb(jSONObject);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        kg1 kg1Var2 = (kg1) ((e0) P0(e0.class)).f443734m.getValue();
        if (kg1Var2 != null && (string = kg1Var2.getString(1)) != null) {
            if (string.length() > 0) {
                long j16 = ((e0) P0(e0.class)).f443735n;
                long jC = 0;
                if (j16 != 0) {
                    try {
                        jC = kc.c() - j16;
                    } catch (Throwable unused2) {
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("event_type", 2);
                jSONObject2.put("group_box_number", string);
                jSONObject2.put("box_stay_time", jC);
                ((p0) n0.c(p0.class)).vb(jSONObject2);
            }
        }
        ((e0) P0(e0.class)).B3();
    }

    public final void v1(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(S0(), "<this>");
        c2 c2Var = c2.f420104a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) c2.f420119p).getValue()).p()).intValue() == 1;
        m2.j("Finder.BoxCommon", "local enable:" + z16, null);
        if (!z16 || !((e0) P0(e0.class)).D3()) {
            m2.j("FinderLiveViewPagerComm", source.concat(" changeToPublic"), null);
        } else {
            m2.j("FinderLiveViewPagerComm", source.concat(" changeToPublic in box!"), null);
            u1("");
        }
    }

    public final boolean w1(Boolean bool) {
        TabLayout tabLayout = this.f208380s;
        int visibility = tabLayout.getVisibility();
        if (!(bool != null ? bool.booleanValue() : ah0.v.y(((v0) P0(v0.class)).W1, 8)) && this.f208383v.f226097e.size() > 1) {
            tabLayout.setVisibility(0);
        } else {
            tabLayout.setVisibility(8);
        }
        if (visibility != tabLayout.getVisibility()) {
            com.tencent.mm.plugin.finder.live.plugin.i.a1(this, null, "FinderLiveViewPagerComm", false, 4, null);
        }
        return tabLayout.getVisibility() == 0;
    }

    public final Integer x1() {
        TabLayout tabLayout = this.f208380s;
        if (!(tabLayout.getVisibility() == 0)) {
            tabLayout = null;
        }
        if (tabLayout == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(tabLayout.getHeight());
        if (numValueOf.intValue() > 0) {
            return numValueOf;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }

    public final void y1() throws Resources.NotFoundException {
        f62.f fVar = new f62.f(this.f208383v.f226097e, this.f208386y);
        this.f208384w = fVar;
        fVar.a();
        f62.f fVar2 = this.f208384w;
        FinderLiveBoxViewPager finderLiveBoxViewPager = this.f208381t;
        finderLiveBoxViewPager.setAdapter(fVar2);
        p pVar = this.G;
        finderLiveBoxViewPager.removeOnPageChangeListener(pVar);
        finderLiveBoxViewPager.addOnPageChangeListener(pVar);
    }

    public final void z1() {
        LiveMutableData liveMutableData;
        if (this.C) {
            return;
        }
        this.C = true;
        r7 r7Var = (r7) T0(r7.class);
        if (r7Var == null || (liveMutableData = r7Var.A) == null) {
            return;
        }
        liveMutableData.observe(this, new k(this));
    }
}
