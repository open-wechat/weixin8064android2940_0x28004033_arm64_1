package com.tencent.mm.plugin.finder.biz;

import android.view.View;
import android.view.animation.TranslateAnimation;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.feed.t0;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileFeedUIC;
import com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import d05.z;
import d32.a;
import d32.g;
import d32.q;
import d32.s;
import d32.t;
import d32.u;
import d32.v;
import d32.x;
import di5.l;
import iw1.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import oa.b;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ba;
import pp2.l4;
import wk5.i0;
import wq4.al2;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/biz/FinderBizProfileFragment;", "Lpp2/ba;", "Lpp2/l4;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Ld32/g;", "Ld32/a;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderBizProfileFragment extends FinderBaseGridFeedFragment<g, a> implements ba, l4 {
    public static final /* synthetic */ int K = 0;
    public boolean A;
    public long B;
    public boolean C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public boolean H;
    public final l I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f97270J;

    /* renamed from: u, reason: collision with root package name */
    public final String f97271u;

    /* renamed from: v, reason: collision with root package name */
    public final long f97272v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f97273w;

    /* renamed from: x, reason: collision with root package name */
    public a f97274x;

    /* renamed from: y, reason: collision with root package name */
    public g f97275y;

    /* renamed from: z, reason: collision with root package name */
    public FinderBizProfileLoader f97276z;

    public FinderBizProfileFragment(String bizUsername, long j16) {
        o.g(bizUsername, "bizUsername");
        this.f97271u = bizUsername;
        this.f97272v = j16;
        this.f97273w = h.a(new q(this));
        this.D = h.a(new s(this));
        this.E = h.a(new t(this));
        this.F = h.a(new u(this));
        this.G = h.a(new v(this));
        this.I = new x(this);
    }

    @Override // pp2.l4
    public boolean B() {
        return true;
    }

    @Override // pp2.l4
    public void D() {
        g gVar = this.f97275y;
        if (gVar == null) {
            o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = gVar.getRecyclerView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "onAppBarLayoutExpand", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "onAppBarLayoutExpand", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment, com.tencent.mm.ui.component.UIComponentFragment
    public void V(HashSet set) {
        o.g(set, "set");
        super.V(set);
        if (((Boolean) ((n) this.f97273w).getValue()).booleanValue()) {
            set.remove(FinderProfileFeedUIC.class);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public t0 e0() {
        a aVar = this.f97274x;
        if (aVar != null) {
            return aVar;
        }
        o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public j1 f0() {
        g gVar = this.f97275y;
        if (gVar != null) {
            return gVar;
        }
        o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.aeb;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j0(android.view.View r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.biz.FinderBizProfileFragment.j0(android.view.View):void");
    }

    public final void l0(boolean z16) {
        if (o0().getVisibility() == 0) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, o0().getWidth(), 0.0f, 0.0f);
            translateAnimation.setDuration(300L);
            o0().startAnimation(translateAnimation);
            View viewO0 = o0();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewO0, arrayList.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "btnGone", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewO0.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewO0, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "btnGone", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (!z16) {
                View viewP0 = p0();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewP0, arrayList2.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "btnGone", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewP0.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewP0, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "btnGone", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewQ0 = q0();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewQ0, arrayList3.toArray(), "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "btnGone", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewQ0.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewQ0, "com/tencent/mm/plugin/finder/biz/FinderBizProfileFragment", "btnGone", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.f97270J = false;
            n0().f97284n = false;
        }
    }

    public final FinderBizProfileLoader n0() {
        FinderBizProfileLoader finderBizProfileLoader = this.f97276z;
        if (finderBizProfileLoader != null) {
            return finderBizProfileLoader;
        }
        o.o("feedLoader");
        throw null;
    }

    public final View o0() {
        Object value = ((n) this.D).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        MMActivity context = d0();
        o.g(context, "context");
        jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
        if (jzVar != null) {
            jzVar.onPreDestroyed();
        }
    }

    public final View p0() {
        Object value = ((n) this.E).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View q0() {
        Object value = ((n) this.F).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void r0() throws JSONException {
        String string;
        String string2;
        int i16;
        long jC;
        MMActivity context = d0();
        o.g(context, "context");
        jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (al2VarJ3 == null || (string = al2VarJ3.getString(0)) == null) {
            string = "";
        }
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(1)) == null) {
            string2 = "";
        }
        int integer = al2VarJ3 != null ? al2VarJ3.getInteger(7) : 0;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        JSONObject jSONObject = new JSONObject();
        boolean z16 = this.A;
        int i17 = !z16 ? 1 : 0;
        if (z16) {
            jC = 0;
            i16 = integer;
        } else {
            i16 = integer;
            jC = kc.c() - this.B;
        }
        jSONObject.put("biz_username", this.f97271u);
        g0 g0Var = g0.INSTANCE;
        String string3 = jSONObject.toString();
        o.f(string3, "toString(...)");
        g0Var.c(21874, string, string2, 119, Integer.valueOf(i17), strValueOf, np2.c.f(al2VarJ3), i0.r(string3, ",", ";", false), "", Integer.valueOf(i16), Long.valueOf(jC));
    }

    public final void s0(String str, int i16, int i17) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(b.SOURCE, i17);
        jSONObject.put("watching_feedid", this.f97272v);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        String stringExtra = d0().getIntent().getStringExtra("key_context_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        g0.INSTANCE.c(21875, strYa, stringExtra, 119, Integer.valueOf(i16), String.valueOf(System.currentTimeMillis()), str, strR);
    }

    public void t0() throws JSONException {
        g gVar = this.f97275y;
        if (gVar == null) {
            return;
        }
        if (gVar == null) {
            o.o("viewCallback");
            throw null;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = gVar.f101166n;
        if (gVar == null) {
            o.o("viewCallback");
            throw null;
        }
        refreshLoadMoreLayout.onStopNestedScroll(gVar.getRecyclerView());
        if (this.A) {
            this.A = false;
            MMActivity context = d0();
            o.g(context, "context");
            jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
            if (jzVar != null) {
                jzVar.onUserVisibleUnFocused();
            }
            r0();
        }
    }

    public void u0() throws JSONException {
        if (this.A) {
            return;
        }
        if (this.f97274x == null) {
            this.C = true;
            return;
        }
        this.A = true;
        MMActivity context = d0();
        o.g(context, "context");
        jz jzVar = (jz) z.f207384a.a(context).a(jz.class);
        if (jzVar != null) {
            jzVar.onUserVisibleFocused();
        }
        this.B = kc.c();
        r0();
    }
}
