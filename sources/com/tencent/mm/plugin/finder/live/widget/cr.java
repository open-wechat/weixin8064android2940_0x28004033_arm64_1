package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.a72;
import wq4.o60;

/* loaded from: classes3.dex */
public final class cr extends d0 {
    public final tb2.e H;
    public final String I;

    /* renamed from: J */
    public boolean f111473J;
    public boolean K;
    public TextView L;
    public View M;
    public MMEditText N;
    public TextView P;
    public View Q;
    public WeImageView R;
    public TextView S;
    public FinderLiveLocSingleTagLayout T;
    public View U;
    public TextView V;
    public View W;
    public WeImageView X;
    public TextView Y;
    public View Z;

    /* renamed from: l1 */
    public final oh5.g f111474l1;

    /* renamed from: p0 */
    public View f111475p0;

    /* renamed from: p1 */
    public final oh5.g f111476p1;

    /* renamed from: q1 */
    public a72 f111477q1;

    /* renamed from: r1 */
    public final oh5.g f111478r1;

    /* renamed from: s1 */
    public final oh5.g f111479s1;

    /* renamed from: t1 */
    public View.OnClickListener f111480t1;

    /* renamed from: x0 */
    public String f111481x0;

    /* renamed from: y0 */
    public final oh5.g f111482y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(Context context, tb2.e buContext) {
        super(context, false, null, -1.0f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.H = buContext;
        this.I = "FinderLivePostStrengthenPanel";
        this.f111481x0 = "";
        this.f111482y0 = oh5.h.a(new xq(context));
        this.f111474l1 = oh5.h.a(new wq(context));
        this.f111476p1 = oh5.h.a(new oq(context));
        this.f111478r1 = oh5.h.a(new uq(this, context));
        this.f111479s1 = oh5.h.a(new sq(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        Context context = this.f111497e;
        M(context.getDrawable(R.drawable.czl));
        View viewFindViewById = rootView.findViewById(R.id.tnh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f111475p0 = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.tns);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.L = textView;
        com.tencent.mm.ui.sj.a(textView);
        View viewFindViewById3 = rootView.findViewById(R.id.tnk);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.M = viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.tnj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.N = (MMEditText) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.tnl);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.P = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.tnq);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.Q = viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R.id.tnr);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.R = (WeImageView) viewFindViewById7;
        View viewFindViewById8 = rootView.findViewById(R.id.tnp);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.S = (TextView) viewFindViewById8;
        View viewFindViewById9 = rootView.findViewById(R.id.tnm);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout = (FinderLiveLocSingleTagLayout) viewFindViewById9;
        this.T = finderLiveLocSingleTagLayout;
        finderLiveLocSingleTagLayout.U = Boolean.TRUE;
        finderLiveLocSingleTagLayout.setTagView(R.layout.e5_);
        View viewFindViewById10 = rootView.findViewById(R.id.tni);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.U = viewFindViewById10;
        View viewFindViewById11 = rootView.findViewById(R.id.tnd);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById11;
        this.V = textView2;
        com.tencent.mm.ui.sj.a(textView2);
        View viewFindViewById12 = rootView.findViewById(R.id.fg_);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.W = viewFindViewById12;
        View viewFindViewById13 = rootView.findViewById(R.id.t1k);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.X = (WeImageView) viewFindViewById13;
        View viewFindViewById14 = rootView.findViewById(R.id.t1w);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById14;
        this.Y = textView3;
        com.tencent.mm.ui.sj.a(textView3);
        View viewFindViewById15 = rootView.findViewById(R.id.tnf);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.Z = viewFindViewById15;
        View viewFindViewById16 = rootView.findViewById(R.id.tng);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        com.tencent.mm.ui.sj.a((TextView) viewFindViewById16);
        TextView textView4 = this.P;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("descEdtTips");
            throw null;
        }
        textView4.setText("16");
        MMEditText mMEditText = this.N;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descEdt");
            throw null;
        }
        mMEditText.addTextChangedListener(new pq(this));
        View view = this.Z;
        if (view == null) {
            kotlin.jvm.internal.o.o("confirmBtnSingle");
            throw null;
        }
        view.setOnClickListener((View.OnClickListener) ((oh5.n) this.f111478r1).getValue());
        TextView textView5 = this.V;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        textView5.setOnClickListener((View.OnClickListener) ((oh5.n) this.f111479s1).getValue());
        com.tencent.mm.sdk.platformtools.d2.a(context);
        View view2 = this.M;
        if (view2 != null) {
            view2.setOnClickListener(new qq(this));
        } else {
            kotlin.jvm.internal.o.o("descEdtGroup");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean D() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0748  */
    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 r33, boolean r34, int r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.cr.I(com.tencent.mm.plugin.finder.live.widget.d0, boolean, int):void");
    }

    public final void Q(int i16) {
        oh5.g gVar = this.f111482y0;
        int iIntValue = (i16 <= 0 || md2.k4.f304092a.Z1(this.f111497e)) ? ((Number) ((oh5.n) gVar).getValue()).intValue() : i16 + ((Number) ((oh5.n) this.f111474l1).getValue()).intValue();
        View view = this.f111475p0;
        if (view == null) {
            kotlin.jvm.internal.o.o("panelContent");
            throw null;
        }
        com.tencent.mm.ui.wj.f(view, iIntValue);
        View view2 = this.f111475p0;
        if (view2 != null) {
            view2.post(new vq(this));
        } else {
            kotlin.jvm.internal.o.o("panelContent");
            throw null;
        }
    }

    public final void R(boolean z16) {
        Context context = this.f111497e;
        if (z16) {
            View view = this.W;
            if (view == null) {
                kotlin.jvm.internal.o.o("confirmBtnInDouble");
                throw null;
            }
            view.setOnClickListener((View.OnClickListener) ((oh5.n) this.f111478r1).getValue());
            View view2 = this.W;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("confirmBtnInDouble");
                throw null;
            }
            view2.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.a0f));
            WeImageView weImageView = this.X;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("confirmBtnInDoubleIcon");
                throw null;
            }
            weImageView.setIconColor(context.getResources().getColor(R.color.ab0));
            TextView textView = this.Y;
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.ab0));
                return;
            } else {
                kotlin.jvm.internal.o.o("confirmBtnInDoubleTxt");
                throw null;
            }
        }
        View view3 = this.W;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("confirmBtnInDouble");
            throw null;
        }
        view3.setOnClickListener(null);
        View view4 = this.W;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("confirmBtnInDouble");
            throw null;
        }
        view4.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.d2a));
        WeImageView weImageView2 = this.X;
        if (weImageView2 == null) {
            kotlin.jvm.internal.o.o("confirmBtnInDoubleIcon");
            throw null;
        }
        weImageView2.setIconColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
        TextView textView2 = this.Y;
        if (textView2 != null) {
            textView2.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
        } else {
            kotlin.jvm.internal.o.o("confirmBtnInDoubleTxt");
            throw null;
        }
    }

    public final void S(a72 a72Var) {
        Context context = this.f111497e;
        if (a72Var == null) {
            TextView textView = this.S;
            if (textView == null) {
                kotlin.jvm.internal.o.o("poiTxt");
                throw null;
            }
            textView.setText("");
            TextView textView2 = this.S;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("poiTxt");
                throw null;
            }
            textView2.setTextColor(context.getResources().getColor(R.color.FG_0));
            WeImageView weImageView = this.R;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("poiIcon");
                throw null;
            }
            weImageView.s(R.raw.icons_outlined_location, R.color.FG_0);
            FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout = this.T;
            if (finderLiveLocSingleTagLayout == null) {
                kotlin.jvm.internal.o.o("poiFlow");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(finderLiveLocSingleTagLayout, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(finderLiveLocSingleTagLayout, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel", "refreshOnLocPick", "(Lcom/tencent/mm/protocal/protobuf/FinderLocation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderLiveLocSingleTagLayout.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(finderLiveLocSingleTagLayout, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel", "refreshOnLocPick", "(Lcom/tencent/mm/protocal/protobuf/FinderLocation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(finderLiveLocSingleTagLayout, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        TextView textView3 = this.S;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("poiTxt");
            throw null;
        }
        String string = a72Var.getString(3);
        textView3.setText(string != null ? string : "");
        TextView textView4 = this.S;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("poiTxt");
            throw null;
        }
        textView4.setTextColor(context.getResources().getColor(R.color.pt));
        WeImageView weImageView2 = this.R;
        if (weImageView2 == null) {
            kotlin.jvm.internal.o.o("poiIcon");
            throw null;
        }
        weImageView2.s(R.raw.icons_filled_location, R.color.pt);
        FinderLiveLocSingleTagLayout finderLiveLocSingleTagLayout2 = this.T;
        if (finderLiveLocSingleTagLayout2 == null) {
            kotlin.jvm.internal.o.o("poiFlow");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(finderLiveLocSingleTagLayout2, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(iIntValue2));
        Collections.reverse(arrayList4);
        ie0.a.d(finderLiveLocSingleTagLayout2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel", "refreshOnLocPick", "(Lcom/tencent/mm/protocal/protobuf/FinderLocation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        finderLiveLocSingleTagLayout2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(finderLiveLocSingleTagLayout2, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel", "refreshOnLocPick", "(Lcom/tencent/mm/protocal/protobuf/FinderLocation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(finderLiveLocSingleTagLayout2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void T(int i16) {
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o("show_poi_guide", this.K ? 1 : 0);
        gVar.o("show_topic_guide", this.f111473J ? 1 : 0);
        gVar.o("display_mode", ((kotlinx.coroutines.flow.g3) ((zd2.x0) this.H.a(zd2.x0.class)).D).getValue() == o60.CREATELIVEPAGEMODE_DEFAULT_MODE ? 0 : 1);
        com.tencent.mm.sdk.platformtools.m2.j(this.I, "[report] json = " + gVar, null);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 62L, gVar.toString(), null, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public boolean k() {
        return md2.k4.f304092a.Z1(this.f111497e);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.e5d;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int x() {
        return 48;
    }
}
