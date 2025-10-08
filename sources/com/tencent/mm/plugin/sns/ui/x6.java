package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class x6 extends xi {
    @Override // n55.d
    public View b(int i16, int i17, boolean z16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        final com.tencent.mm.plugin.sns.ui.widget.n nVar;
        View viewInflate;
        String str;
        CharSequence charSequenceI;
        SnsMethodCalculate.markStartTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter");
        SnsMethodCalculate.markStartTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        p04.o oVar = this.f161654f;
        int iN = oVar.n(i16);
        if (view == null) {
            int i18 = this.f161658j;
            LayoutInflater layoutInflater = this.f161657i;
            viewInflate = i18 == 1 ? layoutInflater.inflate(R.layout.cs_, (ViewGroup) null) : layoutInflater.inflate(R.layout.cs9, (ViewGroup) null);
            nVar = new com.tencent.mm.plugin.sns.ui.widget.n();
            nVar.f161357a = (TextView) viewInflate.findViewById(R.id.n9q);
            nVar.f161358b = (TextView) viewInflate.findViewById(R.id.n9p);
            nVar.f161359c = (TextView) viewInflate.findViewById(R.id.n9o);
            nVar.f161360d = (TextView) viewInflate.findViewById(R.id.n9n);
            nVar.f161361e = (ImageView) viewInflate.findViewById(R.id.n9h);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.n9m);
            nVar.f161362f = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.xi$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    String str2;
                    String str3;
                    xi xiVar = this;
                    xiVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$getRealChildView$0", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsLabelUIAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", xiVar, array);
                    zi ziVar = (view2.getTag() == null || !(view2.getTag() instanceof zi)) ? null : (zi) view2.getTag();
                    if (ziVar == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Sns.AnimatedExpandableListAdapter", "dividerIv tag is null.", null);
                        ie0.a.h(xiVar, "com/tencent/mm/plugin/sns/ui/SnsLabelUIAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        SnsMethodCalculate.markEndTimeMs("lambda$getRealChildView$0", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                        return;
                    }
                    yi yiVar = xiVar.f161668t;
                    if (yiVar != null) {
                        SnsMethodCalculate.markStartTimeMs("onInnerViewClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$1");
                        int i19 = ziVar.f161825a;
                        int i26 = ziVar.f161826b;
                        int i27 = BaseSelectVisibleRangeUI.E;
                        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        BaseSelectVisibleRangeUI baseSelectVisibleRangeUI = ((p04.d) yiVar).f323567a;
                        baseSelectVisibleRangeUI.getClass();
                        SnsMethodCalculate.markStartTimeMs("gotoEditTag", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        if (baseSelectVisibleRangeUI.f160818r != null) {
                            str2 = "lambda$getRealChildView$0";
                            str3 = "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter";
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseSelectVisibleRangeUI", "gotoEditTag: groupPosition:%d, childPosition:%d", Integer.valueOf(i19), Integer.valueOf(i26));
                            Object child = baseSelectVisibleRangeUI.f160818r.getChild(i19, i26);
                            if (child != null && (child instanceof String)) {
                                String str4 = (String) child;
                                String strE = ((kz2.b) lz2.a.a()).e(str4);
                                Intent intent = new Intent();
                                intent.putExtra("label_id", strE);
                                intent.putExtra("label_name", str4);
                                intent.putExtra("is_show_delete", false);
                                intent.putExtra("key_label_click_source", 3);
                                intent.putExtra("last_page_source_type", 1);
                                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_new_contact_label_ui, 1) == 1) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseSelectVisibleRangeUI", "startActivity ContactEditLabel ", null);
                                    oq4.l.n(baseSelectVisibleRangeUI.getContext(), "label", ".ui.ContactEditLabel", intent, 4002);
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseSelectVisibleRangeUI", "startActivity ContactLabelEditUI ", null);
                                    oq4.l.n(baseSelectVisibleRangeUI.getContext(), "label", ".ui.ContactLabelEditUI", intent, 4002);
                                }
                            }
                        } else {
                            str2 = "lambda$getRealChildView$0";
                            str3 = "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter";
                        }
                        SnsMethodCalculate.markEndTimeMs("gotoEditTag", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI");
                        SnsMethodCalculate.markEndTimeMs("onInnerViewClick", "com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI$1");
                    } else {
                        str2 = "lambda$getRealChildView$0";
                        str3 = "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter";
                    }
                    ie0.a.h(xiVar, "com/tencent/mm/plugin/sns/ui/SnsLabelUIAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs(str2, str3);
                }
            });
            viewInflate.setTag(nVar);
        } else {
            nVar = (com.tencent.mm.plugin.sns.ui.widget.n) view.getTag();
            viewInflate = view;
        }
        boolean zA = oVar.a(iN, i17, xi.f161649x);
        Context context = this.f161656h;
        if (zA) {
            nVar.f161357a.setVisibility(8);
            nVar.f161358b.setVisibility(8);
            nVar.f161361e.setVisibility(8);
            nVar.f161362f.setVisibility(8);
            nVar.f161359c.setVisibility(0);
            nVar.f161360d.setVisibility(0);
            int i19 = xi.f161649x;
            SnsMethodCalculate.markStartTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter");
            SnsMethodCalculate.markEndTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter");
            nVar.f161359c.setText(is4.a.r(context, oVar.e(iN, i19)));
            nVar.f161360d.setTextColor(is4.a.d(context, R.color.FG_1));
            nVar.f161360d.setSingleLine(false);
            if (oVar.o(iN, 2)) {
                if (this.f161664p.isEmpty()) {
                    nVar.f161360d.setText(is4.a.r(context, oVar.d(iN, i19)));
                } else {
                    nVar.f161360d.setTextColor(context.getResources().getColor(R.color.FG_2));
                    if (!TextUtils.isEmpty(this.f161669u)) {
                        nVar.f161360d.setText(this.f161669u);
                        nVar.f161360d.setVisibility(0);
                    } else if (this.f161664p.size() < 500) {
                        CharSequence charSequenceJ = j(this.f161664p, context.getResources().getColor(R.color.a6d));
                        this.f161669u = charSequenceJ;
                        nVar.f161360d.setText(charSequenceJ);
                        nVar.f161360d.setVisibility(0);
                    } else {
                        final cj3.f fVar = new cj3.f();
                        fVar.b(context, false, R.string.zq, new xi$$b());
                        final ArrayList arrayList = this.f161664p;
                        final int color = context.getResources().getColor(R.color.a6d);
                        final aj ajVar = new aj() { // from class: com.tencent.mm.plugin.sns.ui.xi$$c
                            @Override // com.tencent.mm.plugin.sns.ui.aj
                            public final void a(final CharSequence charSequence) {
                                final xi xiVar = this;
                                final com.tencent.mm.plugin.sns.ui.widget.n nVar2 = nVar;
                                final cj3.f fVar2 = fVar;
                                xiVar.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$getRealChildView$3", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.xi$$h
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        xi xiVar2 = xiVar;
                                        xiVar2.getClass();
                                        SnsMethodCalculate.markStartTimeMs("lambda$getRealChildView$2", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                        CharSequence charSequence2 = charSequence;
                                        xiVar2.f161669u = charSequence2;
                                        com.tencent.mm.plugin.sns.ui.widget.n nVar3 = nVar2;
                                        nVar3.f161360d.setText(charSequence2);
                                        nVar3.f161360d.setVisibility(0);
                                        fVar2.a();
                                        SnsMethodCalculate.markEndTimeMs("lambda$getRealChildView$2", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                    }
                                });
                                SnsMethodCalculate.markEndTimeMs("lambda$getRealChildView$3", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                            }
                        };
                        SnsMethodCalculate.markStartTimeMs("packageContactName", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                        ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.xi$$f
                            @Override // java.lang.Runnable
                            public final void run() {
                                xi xiVar = this;
                                xiVar.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$packageContactName$7", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                CharSequence charSequenceJ2 = xiVar.j(arrayList, color);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AnimatedExpandableListAdapter", "packageContactName cost:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                ajVar.a(charSequenceJ2);
                                SnsMethodCalculate.markEndTimeMs("lambda$packageContactName$7", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                            }
                        });
                        SnsMethodCalculate.markEndTimeMs("packageContactName", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                    }
                }
            } else if (oVar.o(iN, 3)) {
                if (this.f161665q.isEmpty()) {
                    nVar.f161360d.setTextColor(is4.a.d(context, R.color.BW_50));
                    String strR = is4.a.r(context, oVar.d(iN, i19));
                    nVar.f161360d.setText(strR);
                    if (strR.isEmpty()) {
                        nVar.f161360d.setVisibility(8);
                    } else {
                        nVar.f161360d.setVisibility(0);
                    }
                } else {
                    nVar.f161360d.setVisibility(0);
                    nVar.f161360d.setTextColor(context.getResources().getColor(R.color.FG_2));
                    if (!TextUtils.isEmpty(this.f161670v)) {
                        nVar.f161360d.setText(this.f161670v);
                        nVar.f161360d.setVisibility(0);
                    } else if (this.f161665q.size() < 500) {
                        CharSequence charSequenceJ2 = j(this.f161665q, context.getResources().getColor(R.color.a6e));
                        this.f161670v = charSequenceJ2;
                        nVar.f161360d.setText(charSequenceJ2);
                        nVar.f161360d.setVisibility(0);
                    } else {
                        final cj3.f fVar2 = new cj3.f();
                        fVar2.b(context, false, R.string.zq, new xi$$d());
                        final ArrayList arrayList2 = this.f161665q;
                        final int color2 = context.getResources().getColor(R.color.a6e);
                        final aj ajVar2 = new aj() { // from class: com.tencent.mm.plugin.sns.ui.xi$$e
                            @Override // com.tencent.mm.plugin.sns.ui.aj
                            public final void a(final CharSequence charSequence) {
                                final xi xiVar = this;
                                final com.tencent.mm.plugin.sns.ui.widget.n nVar2 = nVar;
                                final cj3.f fVar3 = fVar2;
                                xiVar.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$getRealChildView$6", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.xi$$g
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        xi xiVar2 = xiVar;
                                        xiVar2.getClass();
                                        SnsMethodCalculate.markStartTimeMs("lambda$getRealChildView$5", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                        CharSequence charSequence2 = charSequence;
                                        xiVar2.f161670v = charSequence2;
                                        com.tencent.mm.plugin.sns.ui.widget.n nVar3 = nVar2;
                                        nVar3.f161360d.setText(charSequence2);
                                        nVar3.f161360d.setVisibility(0);
                                        fVar3.a();
                                        SnsMethodCalculate.markEndTimeMs("lambda$getRealChildView$5", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                    }
                                });
                                SnsMethodCalculate.markEndTimeMs("lambda$getRealChildView$6", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                            }
                        };
                        SnsMethodCalculate.markStartTimeMs("packageContactName", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                        ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: com.tencent.mm.plugin.sns.ui.xi$$f
                            @Override // java.lang.Runnable
                            public final void run() {
                                xi xiVar = this;
                                xiVar.getClass();
                                SnsMethodCalculate.markStartTimeMs("lambda$packageContactName$7", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                CharSequence charSequenceJ22 = xiVar.j(arrayList2, color2);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AnimatedExpandableListAdapter", "packageContactName cost:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                ajVar2.a(charSequenceJ22);
                                SnsMethodCalculate.markEndTimeMs("lambda$packageContactName$7", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                            }
                        });
                        SnsMethodCalculate.markEndTimeMs("packageContactName", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                    }
                }
            }
        } else if (oVar.a(iN, i17, xi.f161648w)) {
            nVar.f161357a.setVisibility(8);
            nVar.f161361e.setVisibility(8);
            nVar.f161362f.setVisibility(8);
            nVar.f161359c.setVisibility(0);
            nVar.f161358b.setVisibility(8);
            nVar.f161360d.setVisibility(0);
            int i26 = xi.f161648w;
            SnsMethodCalculate.markStartTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter");
            SnsMethodCalculate.markEndTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter");
            nVar.f161359c.setText(is4.a.r(context, oVar.e(iN, i26)));
            nVar.f161360d.setTextColor(is4.a.d(context, R.color.FG_1));
            nVar.f161360d.setSingleLine(false);
            ArrayList arrayList3 = this.f161663o;
            BaseSelectVisibleRangeUI.O6(arrayList3);
            if (!oVar.o(iN, 3)) {
                ArrayList arrayList4 = this.f161662n;
                BaseSelectVisibleRangeUI.O6(arrayList4);
                if (arrayList4.isEmpty()) {
                    nVar.f161360d.setText(is4.a.r(context, oVar.d(iN, i26)));
                } else {
                    nVar.f161360d.setTextColor(context.getResources().getColor(R.color.FG_2));
                    nVar.f161360d.setText(xi.k(arrayList4, true, R.color.a6d));
                }
            } else if (arrayList3.isEmpty()) {
                nVar.f161360d.setText(is4.a.r(context, oVar.d(iN, i26)));
            } else {
                nVar.f161360d.setTextColor(context.getResources().getColor(R.color.FG_2));
                nVar.f161360d.setText(xi.k(arrayList3, true, R.color.a6e));
            }
        } else {
            if (!this.f161652d || !oVar.a(iN, i17, xi.f161650y)) {
                int iF = i17 - f();
                ImageView imageView2 = nVar.f161362f;
                SnsMethodCalculate.markStartTimeMs("initMoreBtnIndicator", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                Object tag = imageView2.getTag();
                if (tag == null || !(tag instanceof zi)) {
                    zi ziVar = new zi(this);
                    ziVar.f161825a = i16;
                    ziVar.f161826b = iF;
                    imageView2.setTag(ziVar);
                } else {
                    zi ziVar2 = (zi) imageView2.getTag();
                    ziVar2.f161825a = i16;
                    ziVar2.f161826b = iF;
                }
                SnsMethodCalculate.markEndTimeMs("initMoreBtnIndicator", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                nVar.f161357a.setVisibility(0);
                nVar.f161358b.setVisibility(0);
                nVar.f161361e.setVisibility(0);
                nVar.f161362f.setVisibility(0);
                nVar.f161359c.setVisibility(8);
                nVar.f161360d.setVisibility(8);
                String str2 = (String) this.f161655g.get(iF);
                TextView textView = nVar.f161357a;
                ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
                TextView textView2 = nVar.f161358b;
                SnsMethodCalculate.markStartTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                List<String> listJ = ((kz2.b) lz2.a.a()).j(((kz2.b) lz2.a.a()).e(str2));
                if (listJ == null || listJ.size() == 0) {
                    str = "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter";
                    SnsMethodCalculate.markEndTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                    charSequenceI = "";
                } else {
                    str = "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter";
                    ArrayList arrayList5 = new ArrayList(listJ.size());
                    for (String str3 : listJ) {
                        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                        ((o53.a) u0Var).getClass();
                        arrayList5.add(nt0.x1.c(str3));
                    }
                    String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList5, ",");
                    ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                    charSequenceI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC1);
                    SnsMethodCalculate.markEndTimeMs("getDisplayNamesByLabel", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                }
                textView2.setText(charSequenceI);
                nVar.f161362f.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.sns_label_more_btn, context.getResources().getColor(R.color.BW_50)));
                if (this.f161658j == 1) {
                    if (oVar.o(iN, 2)) {
                        if (h(1, str2)) {
                            nVar.f161361e.setImageResource(R.raw.sight_list_checkbox_selected);
                        } else {
                            nVar.f161361e.setImageResource(R.raw.sight_list_checkbox_unselected);
                        }
                    } else if (oVar.o(iN, 3)) {
                        if (this.f161659k != i16) {
                            nVar.f161361e.setImageResource(R.raw.sight_list_checkbox_unselected_red);
                        } else {
                            nVar.f161361e.setImageResource(R.raw.sight_list_checkbox_selected_red);
                        }
                        if (h(2, str2)) {
                            nVar.f161361e.setImageResource(R.raw.sight_list_checkbox_selected_red);
                        } else {
                            nVar.f161361e.setImageResource(R.raw.sight_list_checkbox_unselected_red);
                        }
                    }
                } else if (oVar.o(iN, 2)) {
                    if (h(1, str2)) {
                        nVar.f161361e.setImageResource(R.raw.checkbox_selected);
                    } else {
                        nVar.f161361e.setImageResource(R.drawable.oo);
                    }
                } else if (oVar.o(iN, 3)) {
                    if (h(2, str2)) {
                        nVar.f161361e.setImageResource(R.raw.checkbox_selected_red);
                    } else {
                        nVar.f161361e.setImageResource(R.drawable.oo);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                viewInflate.setPadding(is4.a.h(context, R.dimen.dj), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom());
                SnsMethodCalculate.markEndTimeMs("getRealChildView", str);
                return viewInflate;
            }
            int i27 = xi.f161650y;
            nVar.f161359c.setVisibility(0);
            nVar.f161359c.setText(is4.a.r(context, oVar.e(iN, i27)));
            nVar.f161360d.setTextColor(context.getResources().getColor(R.color.a6e));
            if (oVar.o(iN, 3)) {
                nVar.f161360d.setText(is4.a.r(context, oVar.d(iN, i27)));
                if (this.f161653e) {
                    nVar.f161360d.setVisibility(0);
                } else {
                    nVar.f161360d.setVisibility(8);
                }
            }
        }
        str = "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter";
        SnsMethodCalculate.markEndTimeMs("getRealChildView", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        viewInflate.setPadding(is4.a.h(context, R.dimen.dj), viewInflate.getPaddingTop(), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom());
        SnsMethodCalculate.markEndTimeMs("getRealChildView", str);
        return viewInflate;
    }
}
