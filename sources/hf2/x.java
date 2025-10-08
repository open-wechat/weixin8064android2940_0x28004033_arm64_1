package hf2;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.bn;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.profile.uic.j2;
import com.tencent.mm.plugin.finder.profile.uic.n2;
import com.tencent.mm.plugin.finder.profile.widget.b4;
import com.tencent.mm.plugin.finder.profile.widget.s1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.qa;
import dz0.w6;
import fk2.q2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import md2.j4;
import oe2.o1;
import oe2.p1;
import org.json.JSONException;
import pp2.n7;
import pp2.za;
import rg0.j1;
import wd2.p4;
import wq4.al2;
import wq4.fb;
import wq4.jn0;
import wq4.kr2;
import wq4.rv1;
import wq4.sv1;
import wq4.t94;
import wq4.vm6;
import x52.nl;

/* loaded from: classes2.dex */
public final class x extends b22.q {
    public View A;
    public s1 B;
    public b4 C;
    public String D;
    public boolean E;
    public final HashMap F;
    public final oh5.g G;
    public final rj.l H;
    public boolean I;

    /* renamed from: J */
    public final oh5.g f261224J;

    /* renamed from: g */
    public View f261225g;

    /* renamed from: h */
    public TextView f261226h;

    /* renamed from: i */
    public RecyclerView f261227i;

    /* renamed from: m */
    public FinderCollapsibleTextView f261228m;

    /* renamed from: n */
    public ViewGroup f261229n;

    /* renamed from: o */
    public View f261230o;

    /* renamed from: p */
    public TextView f261231p;

    /* renamed from: q */
    public TextView f261232q;

    /* renamed from: r */
    public TextView f261233r;

    /* renamed from: s */
    public TextView f261234s;

    /* renamed from: t */
    public View f261235t;

    /* renamed from: u */
    public final ArrayList f261236u;

    /* renamed from: v */
    public View f261237v;

    /* renamed from: w */
    public ImageView f261238w;

    /* renamed from: x */
    public TextView f261239x;

    /* renamed from: y */
    public TextView f261240y;

    /* renamed from: z */
    public ImageView f261241z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f261236u = new ArrayList();
        this.D = "";
        this.F = new HashMap();
        this.G = oh5.h.a(new h(activity));
        this.H = new rj.l(1);
        this.f261224J = oh5.h.a(new q(activity));
    }

    @Override // b22.q
    public void E3() throws JSONException {
        super.E3();
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.D = stringExtra;
        this.E = getIntent().getBooleanExtra("key_self_flag", false);
        View viewFindViewById = findViewById(R.id.jf1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f261225g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.jet);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f261226h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.raa);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f261227i = (RecyclerView) viewFindViewById3;
        TextView textView = this.f261226h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("memberTitle");
            throw null;
        }
        oj.o0(textView.getPaint(), 1.0f);
        View viewFindViewById4 = findViewById(R.id.jer);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        FinderCollapsibleTextView finderCollapsibleTextView = (FinderCollapsibleTextView) viewFindViewById4;
        this.f261228m = finderCollapsibleTextView;
        finderCollapsibleTextView.setLocalExpanText(R.string.cl4);
        FinderCollapsibleTextView finderCollapsibleTextView2 = this.f261228m;
        if (finderCollapsibleTextView2 == null) {
            kotlin.jvm.internal.o.o("memberDesc");
            throw null;
        }
        finderCollapsibleTextView2.setExpanText(R.string.cl4);
        FinderCollapsibleTextView finderCollapsibleTextView3 = this.f261228m;
        if (finderCollapsibleTextView3 == null) {
            kotlin.jvm.internal.o.o("memberDesc");
            throw null;
        }
        finderCollapsibleTextView3.setLimitLine(4);
        FinderCollapsibleTextView finderCollapsibleTextView4 = this.f261228m;
        if (finderCollapsibleTextView4 == null) {
            kotlin.jvm.internal.o.o("memberDesc");
            throw null;
        }
        finderCollapsibleTextView4.getContentTextView().k(0.0f, 1.4f);
        FinderCollapsibleTextView finderCollapsibleTextView5 = this.f261228m;
        if (finderCollapsibleTextView5 == null) {
            kotlin.jvm.internal.o.o("memberDesc");
            throw null;
        }
        finderCollapsibleTextView5.e(true, false);
        View viewFindViewById5 = findViewById(R.id.rwx);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f261229n = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.jfp);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f261237v = viewFindViewById6;
        View viewFindViewById7 = viewFindViewById6.findViewById(R.id.i6m);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f261238w = (ImageView) viewFindViewById7;
        View view = this.f261237v;
        if (view == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        View viewFindViewById8 = view.findViewById(R.id.cnv);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f261239x = (TextView) viewFindViewById8;
        View view2 = this.f261237v;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        View viewFindViewById9 = view2.findViewById(R.id.cnw);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f261240y = (TextView) viewFindViewById9;
        View view3 = this.f261237v;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("curLiveLayout");
            throw null;
        }
        View viewFindViewById10 = view3.findViewById(R.id.cnt);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f261241z = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.jev);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f261230o = viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.q8f);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f261231p = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.pyx);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f261232q = (TextView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.jfl);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f261233r = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.jfj);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f261234s = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.l_a);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.A = viewFindViewById16;
        TextView textView2 = this.f261232q;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("postDynamicBtn");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        TextView textView3 = this.f261233r;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("postVideoBtn");
            throw null;
        }
        oj.o0(textView3.getPaint(), 0.8f);
        TextView textView4 = this.f261234s;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("postLiveBtn");
            throw null;
        }
        oj.o0(textView4.getPaint(), 0.8f);
        View viewFindViewById17 = findViewById(R.id.jfr);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.f261235t = viewFindViewById17;
        viewFindViewById17.setOnClickListener(new k(this));
        TextView textView5 = this.f261232q;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("postDynamicBtn");
            throw null;
        }
        textView5.setOnClickListener(new l(this));
        RecyclerView recyclerView = this.f261227i;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("memberStatRecycleView");
            throw null;
        }
        final Activity context = getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(context) { // from class: com.tencent.mm.plugin.finder.member.area.uic.FinderMemberAreaHeaderUIC$initStatList$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollVertically */
            public boolean getF116385r() {
                return false;
            }
        });
        RecyclerView recyclerView2 = this.f261227i;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("memberStatRecycleView");
            throw null;
        }
        recyclerView2.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.area.uic.FinderMemberAreaHeaderUIC$initStatList$2
            @Override // c75.s
            public r getItemConvert(int type) {
                return new bn();
            }
        }, this.f261236u, false));
        if (kotlin.jvm.internal.o.b(this.D, np2.c.e(getContext()))) {
            View view4 = this.f261230o;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("authorLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView6 = this.f261233r;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("postVideoBtn");
                throw null;
            }
            textView6.setOnClickListener(new m(this));
            TextView textView7 = this.f261234s;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("postLiveBtn");
                throw null;
            }
            textView7.setOnClickListener(new n(this));
            if (((Number) nl.I4.p()).intValue() != 1 && oj.A()) {
                TextView textView8 = this.f261234s;
                if (textView8 == null) {
                    kotlin.jvm.internal.o.o("postLiveBtn");
                    throw null;
                }
                textView8.setVisibility(8);
            }
        }
        String str = this.D;
        AppCompatActivity activity = getActivity();
        boolean zB = kotlin.jvm.internal.o.b(this.D, np2.c.e(getContext()));
        oh5.g gVar = this.G;
        al2 al2Var = (al2) ((oh5.n) gVar).getValue();
        rj.l lVar = this.H;
        b4 b4Var = new b4(str, activity, zB, al2Var, 101, false, true, lVar, "204", null, 512, null);
        b4Var.f117651x = new i(b4Var, this);
        this.C = b4Var;
        View view5 = this.f261225g;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("memberContainer");
            throw null;
        }
        s1 s1Var = new s1(view5, getActivity(), (al2) ((oh5.n) gVar).getValue(), false, lVar, "204", null, 64, null);
        s1Var.f117855h = new j(this);
        s1Var.D = true;
        this.B = s1Var;
        s1Var.k(this.D);
        d05.u uVar = d05.u.f207372a;
        ((p4) ((n7) uVar.c(getActivity()).c(n7.class))).f391031p = new o(this);
        ((p4) ((n7) uVar.c(getActivity()).c(n7.class))).f391032q = new p();
        if (kotlin.jvm.internal.o.b(this.D, np2.c.e(getActivity()))) {
            if (this.E) {
                kr2 kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("AuthorProfileMemberShipZone");
                ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("AuthorProfileMemberShipZone");
                if (kr2VarG0 != null && raVarI0 != null) {
                    q2.f230565a.e("3", raVarI0, kr2VarG0, 2, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
                }
            }
            ((w6) bv4.n0.c(w6.class)).ke().Q("AuthorProfileMemberShipZone");
            ((w6) bv4.n0.c(w6.class)).ke().R0("FinderMyTab", new int[]{32});
            ((w6) bv4.n0.c(w6.class)).ke().R0("ProfileEntrance", new int[]{32});
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(getActivity(), qq1.c.FinderMemberAreaUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(getActivity(), 12, 27010);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        AppCompatActivity activity2 = getActivity();
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("finder_username", this.D);
        lVarArr[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr[2] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        ff2.b bVar = (ff2.b) uVar.b(getContext()).e(ff2.b.class);
        lVarArr[3] = new oh5.l("member_inlet_source", Integer.valueOf(bVar != null ? bVar.f228662d : 0));
        lVarArr[4] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr[5] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((kq1.a) vVar).Xd(activity2, ph5.c1.j(lVarArr));
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view6 = this.A;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("liveNoticeLayout");
            throw null;
        }
        ((kq1.a) vVar2).pe(view6, "appointment_live");
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view7 = this.A;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("liveNoticeLayout");
            throw null;
        }
        ((kq1.a) vVar3).ae(view7, 40, 25496);
        lq1.v vVar4 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view8 = this.A;
        if (view8 == null) {
            kotlin.jvm.internal.o.o("liveNoticeLayout");
            throw null;
        }
        oh5.l[] lVarArr2 = new oh5.l[6];
        ff2.b bVar2 = (ff2.b) uVar.b(getContext()).e(ff2.b.class);
        lVarArr2[0] = new oh5.l("member_inlet_source", Integer.valueOf(bVar2 != null ? bVar2.f228662d : 0));
        lVarArr2[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr2[2] = new oh5.l("finder_username", this.D);
        lVarArr2[3] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        lVarArr2[4] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr2[5] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((kq1.a) vVar4).Xd(view8, ph5.c1.j(lVarArr2));
        lq1.v vVar5 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view9 = this.f261235t;
        if (view9 == null) {
            kotlin.jvm.internal.o.o("memberRightLayout");
            throw null;
        }
        ((kq1.a) vVar5).pe(view9, "member_rights");
        lq1.v vVar6 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view10 = this.f261235t;
        if (view10 == null) {
            kotlin.jvm.internal.o.o("memberRightLayout");
            throw null;
        }
        ((kq1.a) vVar6).ae(view10, 40, 25496);
        lq1.v vVar7 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view11 = this.f261235t;
        if (view11 == null) {
            kotlin.jvm.internal.o.o("memberRightLayout");
            throw null;
        }
        oh5.l[] lVarArr3 = new oh5.l[6];
        ff2.b bVar3 = (ff2.b) uVar.b(getContext()).e(ff2.b.class);
        lVarArr3[0] = new oh5.l("member_inlet_source", Integer.valueOf(bVar3 != null ? bVar3.f228662d : 0));
        lVarArr3[1] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr3[2] = new oh5.l("finder_username", this.D);
        lVarArr3[3] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
        lVarArr3[4] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
        lVarArr3[5] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        ((kq1.a) vVar7).Xd(view11, ph5.c1.j(lVarArr3));
    }

    @Override // b22.q
    public void I3() throws Resources.NotFoundException {
        sv1 sv1Var;
        fb fbVar;
        a3();
        b32.g gVar = b32.h.f11556a;
        if (gVar.b(this.D) == null) {
            jn0 jn0Var = (jn0) this.f11289d;
            b32.g.m(gVar, jn0Var != null ? jn0Var.f402555p : null, false, 2, null);
        }
        TextView textView = this.f261226h;
        if (textView == null) {
            kotlin.jvm.internal.o.o("memberTitle");
            throw null;
        }
        jn0 jn0Var2 = (jn0) this.f11289d;
        textView.setText(jn0Var2 != null ? jn0Var2.f402547e : null);
        jn0 jn0Var3 = (jn0) this.f11289d;
        String str = jn0Var3 != null ? jn0Var3.f402548f : null;
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            FinderCollapsibleTextView finderCollapsibleTextView = this.f261228m;
            if (finderCollapsibleTextView == null) {
                kotlin.jvm.internal.o.o("memberDesc");
                throw null;
            }
            finderCollapsibleTextView.setVisibility(8);
        } else {
            FinderCollapsibleTextView finderCollapsibleTextView2 = this.f261228m;
            if (finderCollapsibleTextView2 == null) {
                kotlin.jvm.internal.o.o("memberDesc");
                throw null;
            }
            finderCollapsibleTextView2.setVisibility(0);
            FinderCollapsibleTextView finderCollapsibleTextView3 = this.f261228m;
            if (finderCollapsibleTextView3 == null) {
                kotlin.jvm.internal.o.o("memberDesc");
                throw null;
            }
            jn0 jn0Var4 = (jn0) this.f11289d;
            finderCollapsibleTextView3.setText(jn0Var4 != null ? jn0Var4.f402548f : null);
        }
        jn0 jn0Var5 = (jn0) this.f11289d;
        if (jn0Var5 != null && ff2.a.a(Long.valueOf(jn0Var5.f402560u))) {
            TextView textView2 = this.f261232q;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("postDynamicBtn");
                throw null;
            }
            textView2.setVisibility(0);
        }
        jn0 jn0Var6 = (jn0) this.f11289d;
        if (jn0Var6 != null) {
            if (jn0Var6.f402546d == 2) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).mf(getActivity(), new Intent(), this.D, jn0Var6.f402546d, jn0Var6.f402549g);
                getActivity().finish();
                return;
            }
            if (jn0Var6.A == 1) {
                ViewGroup viewGroup = this.f261229n;
                if (viewGroup == null) {
                    kotlin.jvm.internal.o.o("blackListBlockLayout");
                    throw null;
                }
                viewGroup.setVisibility(0);
                TextView textView3 = this.f261232q;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("postDynamicBtn");
                    throw null;
                }
                textView3.setVisibility(8);
                View view = this.A;
                if (view == null) {
                    kotlin.jvm.internal.o.o("liveNoticeLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            int i16 = jn0Var6.f402549g;
            if (i16 == 0) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).zf(getContext(), new Intent(), this.D);
                getActivity().finish();
                return;
            }
            if (i16 == 1) {
                K3(jn0Var6 != null ? jn0Var6.f402562w : null);
                View view2 = this.f261235t;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("memberRightLayout");
                    throw null;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView4 = this.f261231p;
                if (textView4 == null) {
                    kotlin.jvm.internal.o.o("memberStatistic");
                    throw null;
                }
                textView4.setVisibility(8);
                vm6 vm6Var = jn0Var6.f402550h;
                J3(vm6Var != null ? vm6Var.f412659e : null, jn0Var6.f402549g == 2);
            } else if (i16 == 2) {
                fb fbVar2 = jn0Var6.f402552m;
                View view3 = this.f261235t;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("memberRightLayout");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateAuthorInfo", "(Lcom/tencent/mm/protocal/protobuf/AuthorMemberInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateAuthorInfo", "(Lcom/tencent/mm/protocal/protobuf/AuthorMemberInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView5 = this.f261231p;
                if (textView5 == null) {
                    kotlin.jvm.internal.o.o("memberStatistic");
                    throw null;
                }
                textView5.setVisibility(0);
                View view4 = this.f261230o;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("authorLayout");
                    throw null;
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateAuthorInfo", "(Lcom/tencent/mm/protocal/protobuf/AuthorMemberInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateAuthorInfo", "(Lcom/tencent/mm/protocal/protobuf/AuthorMemberInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                jn0 jn0Var7 = (jn0) this.f11289d;
                String str2 = (jn0Var7 == null || (fbVar = jn0Var7.f402552m) == null) ? null : fbVar.f398945f;
                if (str2 == null || str2.length() == 0) {
                    TextView textView6 = this.f261231p;
                    if (textView6 == null) {
                        kotlin.jvm.internal.o.o("memberStatistic");
                        throw null;
                    }
                    Resources resources = getResources();
                    Object[] objArr = new Object[1];
                    objArr[0] = Long.valueOf(fbVar2 != null ? fbVar2.f398943d : 0L);
                    textView6.setText(resources.getString(R.string.elj, objArr));
                    TextView textView7 = this.f261231p;
                    if (textView7 == null) {
                        kotlin.jvm.internal.o.o("memberStatistic");
                        throw null;
                    }
                    textView7.setOnClickListener(new u(this));
                } else {
                    TextView textView8 = this.f261231p;
                    if (textView8 == null) {
                        kotlin.jvm.internal.o.o("memberStatistic");
                        throw null;
                    }
                    textView8.setText(getResources().getString(R.string.lk1));
                    TextView textView9 = this.f261231p;
                    if (textView9 == null) {
                        kotlin.jvm.internal.o.o("memberStatistic");
                        throw null;
                    }
                    textView9.setOnClickListener(new v(str2, this));
                }
                jn0 jn0Var8 = (jn0) this.f11289d;
                K3(jn0Var8 != null ? jn0Var8.f402562w : null);
                fb fbVar3 = jn0Var6.f402552m;
                J3(fbVar3 != null ? fbVar3.f398944e : null, jn0Var6.f402549g == 2);
            }
            FinderObject finderObject = jn0Var6.f402556q;
            int i17 = jn0Var6.f402553n;
            int i18 = jn0Var6.f402559t;
            if (finderObject == null) {
                return;
            }
            View view5 = this.f261237v;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("curLiveLayout");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateCurLive", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateCurLive", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            p1 p1Var = p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(finderItemA.getAvatarUrl(), null, 2, null);
            ImageView imageView = this.f261238w;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("curLiveAvatar");
                throw null;
            }
            dVarA.c(wVar, imageView, p1Var.h(o1.f319029h));
            View view6 = this.f261237v;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("curLiveLayout");
                throw null;
            }
            view6.setOnClickListener(new w(this, i18, i17, finderItemA));
            SpannableString descriptionSpan = finderItemA.getDescriptionSpan();
            if (descriptionSpan == null || descriptionSpan.length() == 0) {
                TextView textView10 = this.f261239x;
                if (textView10 == null) {
                    kotlin.jvm.internal.o.o("curLiveDesc");
                    throw null;
                }
                textView10.setVisibility(8);
                TextView textView11 = this.f261240y;
                if (textView11 == null) {
                    kotlin.jvm.internal.o.o("curLiveTime");
                    throw null;
                }
                oj.p0(textView11.getPaint());
            } else {
                TextView textView12 = this.f261239x;
                if (textView12 == null) {
                    kotlin.jvm.internal.o.o("curLiveDesc");
                    throw null;
                }
                textView12.setText(finderItemA.getDescriptionSpan());
                TextView textView13 = this.f261239x;
                if (textView13 == null) {
                    kotlin.jvm.internal.o.o("curLiveDesc");
                    throw null;
                }
                oj.p0(textView13.getPaint());
                TextView textView14 = this.f261240y;
                if (textView14 == null) {
                    kotlin.jvm.internal.o.o("curLiveTime");
                    throw null;
                }
                oj.q0(textView14.getPaint());
            }
            j2 j2Var = (j2) this.H.get(this.D);
            LinkedList list = (j2Var == null || (sv1Var = j2Var.f116969l) == null) ? null : sv1Var.getList(0);
            View view7 = this.f261237v;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("curLiveLayout");
                throw null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view7.getLayoutParams();
            if (list != null && !list.isEmpty()) {
                z16 = false;
            }
            if (z16) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = getActivity().getResources().getDimensionPixelOffset(R.dimen.cz);
                }
            } else if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = 0;
            }
            View view8 = this.f261237v;
            if (view8 == null) {
                kotlin.jvm.internal.o.o("curLiveLayout");
                throw null;
            }
            view8.setLayoutParams(marginLayoutParams);
            TextView textView15 = this.f261239x;
            if (textView15 == null) {
                kotlin.jvm.internal.o.o("curLiveDesc");
                throw null;
            }
            sj.a(textView15);
            TextView textView16 = this.f261240y;
            if (textView16 == null) {
                kotlin.jvm.internal.o.o("curLiveTime");
                throw null;
            }
            textView16.setText(getContext().getString(R.string.elx, j4.r(j4.f304079a, finderItemA.getCreateTime() * 1000, Boolean.FALSE, false, false, 12, null)));
            s1 s1Var = this.B;
            if (s1Var != null) {
                s1Var.j(this.D);
            } else {
                kotlin.jvm.internal.o.o("headerLiveWidget");
                throw null;
            }
        }
    }

    public final void J3(sv1 sv1Var, boolean z16) throws Resources.NotFoundException {
        String string;
        String string2;
        LinkedList list;
        LinkedList list2;
        LinkedList<rv1> list3;
        int size = 0;
        LinkedList list4 = sv1Var != null ? sv1Var.getList(0) : null;
        boolean z17 = list4 == null || list4.isEmpty();
        rj.l lVar = this.H;
        if (z17) {
            j2 j2Var = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
            j2Var.f116969l = null;
            lVar.put(this.D, j2Var);
            View view = this.A;
            if (view == null) {
                kotlin.jvm.internal.o.o("liveNoticeLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateLiveNotice", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeListInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC", "updateLiveNotice", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveNoticeListInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            j2 j2Var2 = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
            j2Var2.f116969l = sv1Var;
            lVar.put(this.D, j2Var2);
            if (sv1Var != null && (list3 = sv1Var.getList(0)) != null) {
                for (rv1 rv1Var : list3) {
                    qa qaVar = (qa) bv4.n0.c(qa.class);
                    String str = this.D;
                    String string3 = rv1Var.getString(4);
                    if (string3 == null) {
                        string3 = "";
                    }
                    if (((f12.a1) qaVar).Ia(str, string3) == null) {
                        qa qaVar2 = (qa) bv4.n0.c(qa.class);
                        String str2 = this.D;
                        String string4 = rv1Var.getString(4);
                        ((f12.a1) qaVar2).da(str2, string4 != null ? string4 : "", rv1Var);
                    } else {
                        qa qaVar3 = (qa) bv4.n0.c(qa.class);
                        String str3 = this.D;
                        String string5 = rv1Var.getString(4);
                        rv1 rv1VarIa = ((f12.a1) qaVar3).Ia(str3, string5 != null ? string5 : "");
                        if (rv1VarIa != null) {
                            rv1VarIa.set(1, Integer.valueOf(rv1Var.getInteger(1)));
                        }
                    }
                }
            }
            if ((sv1Var == null || (list2 = sv1Var.getList(0)) == null || !(list2.isEmpty() ^ true)) ? false : true) {
                ImageView imageView = this.f261241z;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("curLiveBottomLive");
                    throw null;
                }
                imageView.setVisibility(8);
                j2 j2Var3 = (j2) lVar.get(this.D);
                s1 s1Var = this.B;
                if (s1Var == null) {
                    kotlin.jvm.internal.o.o("headerLiveWidget");
                    throw null;
                }
                LinkedList list5 = sv1Var.getList(0);
                rv1 rv1Var2 = list5 != null ? (rv1) list5.get(0) : null;
                s1Var.a(rv1Var2);
                j2Var3.f116962e = rv1Var2;
            }
        }
        this.I = getIntent().getBooleanExtra("KEY_FINDER_PROFILE_UI_AFTER_SHOW_NOTICE_LIST", false);
        s1 s1Var2 = this.B;
        if (s1Var2 == null) {
            kotlin.jvm.internal.o.o("headerLiveWidget");
            throw null;
        }
        String str4 = this.D;
        b32.s1 s1VarB = b32.h.f11556a.b(str4);
        if (sv1Var == null || (string = sv1Var.getString(5)) == null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            string = ((a0) d05.z.f207384a.a(activity).a(a0.class)).f261097z;
        }
        String str5 = string;
        kotlin.jvm.internal.o.d(str5);
        s1Var2.e("onSceneEnd:FinderFetchMemberShipDetailInfoCgi", str4, false, z16, z16, s1VarB, (128 & 64) != 0 ? "" : str5, (128 & 128) != 0 ? "" : null);
        if (!this.I) {
            s1 s1Var3 = this.B;
            if (s1Var3 != null) {
                s1Var3.b();
                return;
            } else {
                kotlin.jvm.internal.o.o("headerLiveWidget");
                throw null;
            }
        }
        this.I = false;
        if (sv1Var != null && (list = sv1Var.getList(0)) != null) {
            size = list.size();
        }
        if (size <= 1) {
            s1 s1Var4 = this.B;
            if (s1Var4 != null) {
                s1Var4.b();
                return;
            } else {
                kotlin.jvm.internal.o.o("headerLiveWidget");
                throw null;
            }
        }
        b4 b4Var = this.C;
        if (b4Var == null) {
            kotlin.jvm.internal.o.o("moreLiveListWidget");
            throw null;
        }
        if (sv1Var == null || (string2 = sv1Var.getString(5)) == null) {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            string2 = ((a0) d05.z.f207384a.a(activity2).a(a0.class)).f261097z;
        }
        za.a(b4Var, sv1Var, string2, false, null, 0, 0, null, 124, null);
    }

    public final void K3(LinkedList linkedList) {
        if (linkedList == null) {
            return;
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119010ea).getValue()).p()).intValue() == 1) {
            linkedList.clear();
            int iRandom = (int) (10 * Math.random());
            if (iRandom >= 0) {
                int i16 = 0;
                while (true) {
                    t94 t94Var = new t94();
                    t94Var.f410595d = "\u6d4b\u8bd5\u6807\u9898" + i16;
                    t94Var.f410596e = "\u5185\u5bb9" + i16;
                    linkedList.add(t94Var);
                    if (i16 == iRandom) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
        }
        ArrayList arrayList = this.f261236u;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new kf2.f((t94) it.next()));
        }
        arrayList.addAll(arrayList2);
        if (linkedList.isEmpty()) {
            RecyclerView recyclerView = this.f261227i;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("memberStatRecycleView");
                throw null;
            }
            recyclerView.setVisibility(8);
        } else {
            RecyclerView recyclerView2 = this.f261227i;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("memberStatRecycleView");
                throw null;
            }
            recyclerView2.setVisibility(0);
        }
        RecyclerView recyclerView3 = this.f261227i;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("memberStatRecycleView");
            throw null;
        }
        c2 adapter = recyclerView3.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        super.onActivityResult(i16, i17, intent);
        if (intent == null) {
            return;
        }
        if (i16 != 100) {
            if (i16 == 10011 && i17 == 1000 && (stringExtra = intent.getStringExtra("ACTIVITY_RESULT_REMOVE_NOTICE_KEY")) != null) {
                if (!(stringExtra.length() > 0)) {
                    stringExtra = null;
                }
                if (stringExtra != null) {
                    b4 b4Var = this.C;
                    if (b4Var == null) {
                        kotlin.jvm.internal.o.o("moreLiveListWidget");
                        throw null;
                    }
                    b4Var.f(stringExtra);
                    AppCompatActivity activity = getActivity();
                    kotlin.jvm.internal.o.g(activity, "activity");
                    ((a0) d05.z.f207384a.a(activity).a(a0.class)).v4();
                    return;
                }
                return;
            }
            return;
        }
        rj.l lVar = n2.f117144s;
        rj.l lVar2 = n2.f117144s;
        j2 j2Var = (j2) lVar2.get(this.D);
        if (j2Var == null) {
            j2Var = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
        }
        byte[] byteArrayExtra = intent.getByteArrayExtra("KEY_FINDER_LIVE_NOTICE_INFO");
        if (byteArrayExtra != null) {
            rv1 rv1Var = new rv1();
            rv1Var.parseFrom(byteArrayExtra);
            if (rv1Var.getInteger(14) == 1) {
                rv1 rv1Var2 = j2Var.f116962e;
                if ((rv1Var2 != null ? rv1Var2.getInteger(0) : Integer.MAX_VALUE) > rv1Var.getInteger(0)) {
                    j2Var.f116962e = rv1Var;
                }
            }
        }
        lVar2.put(this.D, j2Var);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((a0) d05.z.f207384a.a(activity2).a(a0.class)).v4();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        s1 s1Var = this.B;
        if (s1Var != null) {
            j1.d().s(6276, s1Var.f117847J);
        } else {
            kotlin.jvm.internal.o.o("headerLiveWidget");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws Resources.NotFoundException {
        String string;
        sv1 sv1Var;
        sv1 sv1Var2;
        LinkedList<rv1> list;
        sv1 sv1Var3;
        LinkedList list2;
        rj.l lVar = this.H;
        j2 j2Var = (j2) lVar.get(this.D);
        if ((j2Var == null || (sv1Var3 = j2Var.f116969l) == null || (list2 = sv1Var3.getList(0)) == null || !(list2.isEmpty() ^ true)) ? false : true) {
            j2 j2Var2 = (j2) lVar.get(this.D);
            if (j2Var2 != null && (sv1Var2 = j2Var2.f116969l) != null && (list = sv1Var2.getList(0)) != null) {
                for (rv1 rv1Var : list) {
                    qa qaVar = (qa) bv4.n0.c(qa.class);
                    String str = this.D;
                    String string2 = rv1Var.getString(4);
                    if (string2 == null) {
                        string2 = "";
                    }
                    rv1 rv1VarIa = ((f12.a1) qaVar).Ia(str, string2);
                    Integer numValueOf = rv1VarIa != null ? Integer.valueOf(rv1VarIa.getInteger(1)) : null;
                    if (numValueOf != null) {
                        rv1Var.set(1, Integer.valueOf(numValueOf.intValue()));
                    }
                }
            }
            jn0 jn0Var = (jn0) this.f11289d;
            boolean z16 = jn0Var != null && jn0Var.f402549g == 2;
            s1 s1Var = this.B;
            if (s1Var == null) {
                kotlin.jvm.internal.o.o("headerLiveWidget");
                throw null;
            }
            String str2 = this.D;
            b32.s1 s1VarB = b32.h.f11556a.b(str2);
            j2 j2Var3 = (j2) lVar.get(this.D);
            if (j2Var3 == null || (sv1Var = j2Var3.f116969l) == null || (string = sv1Var.getString(5)) == null) {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                string = ((a0) d05.z.f207384a.a(activity).a(a0.class)).f261097z;
            }
            String str3 = string;
            kotlin.jvm.internal.o.d(str3);
            s1Var.e("onSceneEnd:MemberOnResume", str2, false, z16, z16, s1VarB, (128 & 64) != 0 ? "" : str3, (128 & 128) != 0 ? "" : null);
        }
    }
}
