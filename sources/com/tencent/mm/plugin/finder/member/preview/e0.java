package com.tencent.mm.plugin.finder.member.preview;

import android.app.Activity;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.playlist.FinderPlayListDrawer;
import com.tencent.mm.plugin.finder.playlist.x1;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Collections;
import pb0.s3;
import ph5.c1;
import wq4.jn0;

/* loaded from: classes2.dex */
public final class e0 extends ff2.j {

    /* renamed from: e, reason: collision with root package name */
    public View f114288e;

    /* renamed from: f, reason: collision with root package name */
    public ViewGroup f114289f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f114290g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f114291h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f114292i;

    /* renamed from: m, reason: collision with root package name */
    public View f114293m;

    /* renamed from: n, reason: collision with root package name */
    public String f114294n;

    /* renamed from: o, reason: collision with root package name */
    public int f114295o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f114294n = "";
    }

    public static void J3(e0 e0Var, View view, di5.l lVar, int i16, Object obj) {
        FinderPlayListDrawer finderPlayListDrawerG3;
        View view2 = (i16 & 1) != 0 ? null : view;
        di5.l lVar2 = (i16 & 2) != 0 ? null : lVar;
        d05.u uVar = d05.u.f207372a;
        n0 n0Var = (n0) uVar.b(e0Var.getContext()).e(n0.class);
        if (n0Var != null) {
            m0 m0Var = n0Var.f114341d;
            if (m0Var != null) {
                m0Var.a();
            }
            m0 m0Var2 = n0Var.f114342e;
            if (m0Var2 != null) {
                m0Var2.a();
            }
        }
        x1 x1Var = (x1) uVar.b(e0Var.getContext()).e(x1.class);
        if (x1Var != null && (finderPlayListDrawerG3 = x1Var.G3()) != null) {
            finderPlayListDrawerG3.u();
        }
        ff2.b bVar = (ff2.b) uVar.b(e0Var.getContext()).e(ff2.b.class);
        int i17 = bVar != null ? bVar.f228662d : 0;
        hf2.y0 y0Var = (hf2.y0) uVar.b(e0Var.getContext()).e(hf2.y0.class);
        if (y0Var != null) {
            jn0 jn0Var = (jn0) e0Var.f228684d;
            Integer numValueOf = jn0Var != null ? Integer.valueOf(jn0Var.f402553n) : null;
            jn0 jn0Var2 = (jn0) e0Var.f228684d;
            Integer numValueOf2 = jn0Var2 != null ? Integer.valueOf(jn0Var2.f402559t) : null;
            jn0 jn0Var3 = (jn0) e0Var.f228684d;
            y0Var.E3(numValueOf, numValueOf2, jn0Var3 != null ? Integer.valueOf(jn0Var3.f402561v) : null, e0Var.f114294n, view2, i17, e0Var.f114295o, lVar2);
        }
    }

    @Override // ff2.j
    public void B3() {
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f114294n = stringExtra;
        this.f114295o = getIntent().getIntExtra("key_member_preview_mode", 0);
        b32.h.f11556a.b(this.f114294n);
    }

    @Override // ff2.j
    public void C3() throws Resources.NotFoundException {
        View viewFindViewById = findViewById(R.id.kqj);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f114288e = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rzt);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f114289f = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.krf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f114291h = textView;
        oj.o0(textView.getPaint(), 0.8f);
        oj.o0(((TextView) findViewById(R.id.kqh)).getPaint(), 0.8f);
        oj.o0(((TextView) findViewById(R.id.kqw)).getPaint(), 0.8f);
        TextView textView2 = this.f114291h;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("payTipsTitle");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        View viewFindViewById4 = findViewById(R.id.krd);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f114290g = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.kr6);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f114292i = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.kqi);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f114293m = viewFindViewById6;
        viewFindViewById6.setOnClickListener(new c0(this));
        TextView textView3 = this.f114292i;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("payPrice");
            throw null;
        }
        qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
        AppCompatActivity activity = getActivity();
        ((s3) g0Var).getClass();
        textView3.setTypeface(r1.H(activity, 4));
        if (oj.C()) {
            View view = this.f114288e;
            if (view == null) {
                kotlin.jvm.internal.o.o("payContainer");
                throw null;
            }
            view.setBackgroundColor(a3.a(R.color.f35359a0));
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view2 = this.f114293m;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("payBtn");
            throw null;
        }
        ((kq1.a) vVar).pe(view2, "become_member");
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view3 = this.f114293m;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("payBtn");
            throw null;
        }
        ((kq1.a) vVar2).ae(view3, 40, 25496);
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view4 = this.f114293m;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("payBtn");
            throw null;
        }
        oh5.l[] lVarArr = new oh5.l[6];
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ff2.b bVar = (ff2.b) zVar.a((AppCompatActivity) context).e(ff2.b.class);
        lVarArr[0] = new oh5.l("member_inlet_source", Integer.valueOf(bVar != null ? bVar.f228662d : 0));
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(getContext());
        lVarArr[1] = new oh5.l("comment_scene", jzVarF != null ? Integer.valueOf(jzVarF.f126830m) : null);
        lVarArr[2] = new oh5.l("finder_username", this.f114294n);
        jz jzVarF2 = fzVar.f(getContext());
        lVarArr[3] = new oh5.l("finder_tab_context_id", jzVarF2 != null ? jzVarF2.f126836q : null);
        jz jzVarF3 = fzVar.f(getContext());
        lVarArr[4] = new oh5.l("finder_context_id", jzVarF3 != null ? jzVarF3.f126832o : null);
        jz jzVarF4 = fzVar.f(getContext());
        lVarArr[5] = new oh5.l("behaviour_session_id", jzVarF4 != null ? jzVarF4.f126833p : null);
        ((kq1.a) vVar3).Xd(view4, c1.j(lVarArr));
        TextView textView4 = this.f114290g;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("payTips");
            throw null;
        }
        textView4.setTextColor(getResources().getColor(R.color.FG_0));
        TextView textView5 = this.f114290g;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("payTips");
            throw null;
        }
        textView5.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
        String string = getContext().getResources().getString(R.string.elw);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = getContext().getResources().getString(R.string.emq, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        int I = wk5.n0.I(string2, string, 0, false, 6, null);
        spannableString.setSpan(new rj(string2, getContext().getResources().getColor(R.color.f36137vo), getContext().getResources().getColor(R.color.a9e), false, false, new d0(this)), I, string.length() + I, 17);
        TextView textView6 = this.f114290g;
        if (textView6 != null) {
            textView6.setText(spannableString);
        } else {
            kotlin.jvm.internal.o.o("payTips");
            throw null;
        }
    }

    @Override // ff2.j
    public void I3() {
        jn0 jn0Var = (jn0) this.f228684d;
        if (jn0Var != null) {
            if (jn0Var.A == 1) {
                ViewGroup viewGroup = this.f114289f;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("payTipsLayout");
                    throw null;
                }
            }
            if (jn0Var.f402549g == 0) {
                View view = this.f114288e;
                if (view == null) {
                    kotlin.jvm.internal.o.o("payContainer");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewPayUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewPayUIC", "updateViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (oj.C()) {
                    View view2 = this.f114288e;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("payContainer");
                        throw null;
                    }
                    view2.setBackgroundColor(a3.a(R.color.f35359a0));
                }
            }
            int i16 = jn0Var.f402559t;
            if (i16 <= 0 || jn0Var.f402561v != 1) {
                i16 = jn0Var.f402553n;
            }
            TextView textView = this.f114292i;
            if (textView != null) {
                textView.setText(String.valueOf(i16));
            } else {
                kotlin.jvm.internal.o.o("payPrice");
                throw null;
            }
        }
    }
}
