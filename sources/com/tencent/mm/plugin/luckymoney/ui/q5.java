package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class q5 extends c75.r {

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138703e;

    public q5(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f138703e = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // c75.r
    public c75.s0 d(RecyclerView recyclerView, View view) {
        return new t5(this.f138703e, view);
    }

    @Override // c75.r
    public int e() {
        return R.layout.bui;
    }

    @Override // c75.r
    public void h(c75.s0 s0Var, c75.c cVar, int i16, int i17, boolean z16, List list) throws Throwable {
        Integer num;
        ListScrollPAGView listScrollPAGView;
        View view;
        int i18;
        f5 f5Var = (f5) cVar;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma((ImageView) s0Var.n(R.id.ij7), nt0.w1.s(), 0.06f);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138703e;
        s0Var.q(R.id.ikt, luckyMoneyHistoryEnvelopeUI.getString(R.string.god, ((w90.e) xVar).Ia(luckyMoneyHistoryEnvelopeUI.getContext(), nt0.w1.m(), is4.a.h(luckyMoneyHistoryEnvelopeUI.getContext(), R.dimen.a9))));
        em3 em3Var = f5Var.f138257d;
        View viewN = s0Var.n(R.id.ik_);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetEnvelopeDecoration", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetEnvelopeDecoration", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((ImageView) s0Var.n(R.id.ik_)).setImageBitmap(null);
        View viewN2 = s0Var.n(R.id.ikh);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetEnvelopeDecoration", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetEnvelopeDecoration", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        s0Var.n(R.id.ikg).setBackgroundResource(R.drawable.am4);
        View viewN3 = s0Var.n(R.id.ikj);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetEnvelopeDecoration", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetEnvelopeDecoration", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN4 = s0Var.n(R.id.ikm);
        ListScrollPAGView listScrollPAGView2 = (ListScrollPAGView) s0Var.n(R.id.ikl);
        View viewN5 = s0Var.n(R.id.ikp);
        ListScrollPAGView listScrollPAGView3 = (ListScrollPAGView) s0Var.n(R.id.iko);
        if (viewN4 != null) {
            listScrollPAGView2.n();
            if (s0Var instanceof t5) {
                t5 t5Var = (t5) s0Var;
                listScrollPAGView2.i(t5Var.f138822n);
                t5Var.f138822n = null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            num = 8;
            listScrollPAGView = listScrollPAGView3;
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetPagView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetPagView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view = viewN5;
        } else {
            num = 8;
            listScrollPAGView = listScrollPAGView3;
            view = viewN5;
        }
        if (view != null) {
            listScrollPAGView.n();
            if (s0Var instanceof t5) {
                t5 t5Var2 = (t5) s0Var;
                ListScrollPAGView listScrollPAGView4 = listScrollPAGView;
                listScrollPAGView4.i(t5Var2.f138823o);
                listScrollPAGView4.j(t5Var2.f138824p);
                t5Var2.f138823o = null;
                t5Var2.f138824p = null;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(num);
            Collections.reverse(arrayList5);
            View view2 = view;
            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetPagView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "resetPagView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (em3Var.f398299g != null) {
            ImageView imageView = (ImageView) s0Var.n(R.id.ikj);
            View viewN6 = s0Var.n(R.id.ikm);
            View viewN7 = s0Var.n(R.id.ikp);
            if (n(s0Var, em3Var.f398299g)) {
                imageView.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = luckyMoneyHistoryEnvelopeUI.f137436p;
                layoutParams.height = luckyMoneyHistoryEnvelopeUI.f137437q;
                imageView.setLayoutParams(layoutParams);
                fm3 fm3Var = em3Var.f398299g;
                if ((s0Var.n(R.id.ikp) == null || fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399184x) || fm3Var.D != 2) ? false : true) {
                    i18 = 8;
                    float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
                    if (viewN7 != null) {
                        viewN7.setOutlineProvider(new t55.a(true, true, fB));
                    }
                    if (viewN7 != null) {
                        viewN7.setClipToOutline(true);
                    }
                    ViewGroup.LayoutParams layoutParams2 = viewN7.getLayoutParams();
                    layoutParams2.width = luckyMoneyHistoryEnvelopeUI.f137436p;
                    layoutParams2.height = luckyMoneyHistoryEnvelopeUI.f137437q;
                    viewN7.setLayoutParams(layoutParams2);
                } else {
                    i18 = 8;
                    if (viewN7 != null) {
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(8);
                        Collections.reverse(arrayList6);
                        ie0.a.d(viewN7, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN7.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(viewN7, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.add(8);
                        Collections.reverse(arrayList7);
                        ie0.a.d(viewN6, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewN6.setVisibility(((Integer) arrayList7.get(0)).intValue());
                        ie0.a.f(viewN6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) s0Var.n(R.id.ikg).getLayoutParams();
                layoutParams3.width = luckyMoneyHistoryEnvelopeUI.f137434n;
                int i19 = luckyMoneyHistoryEnvelopeUI.f137435o;
                layoutParams3.height = i19;
                layoutParams3.topMargin = (luckyMoneyHistoryEnvelopeUI.f137437q - i19) / 2;
                s0Var.n(R.id.ikg).setLayoutParams(layoutParams3);
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) s0Var.n(R.id.ikq).getLayoutParams();
                layoutParams4.width = luckyMoneyHistoryEnvelopeUI.f137434n;
                int i26 = luckyMoneyHistoryEnvelopeUI.f137435o;
                layoutParams4.height = i26;
                layoutParams4.topMargin = (luckyMoneyHistoryEnvelopeUI.f137437q - i26) / 2;
                s0Var.n(R.id.ikq).setLayoutParams(layoutParams4);
                ViewGroup.LayoutParams layoutParams5 = s0Var.n(R.id.ik_).getLayoutParams();
                layoutParams5.width = luckyMoneyHistoryEnvelopeUI.f137434n;
                layoutParams5.height = luckyMoneyHistoryEnvelopeUI.f137435o;
                s0Var.n(R.id.ik_).setLayoutParams(layoutParams5);
                ViewGroup.LayoutParams layoutParams6 = s0Var.n(R.id.ikh).getLayoutParams();
                layoutParams6.width = luckyMoneyHistoryEnvelopeUI.f137434n;
                layoutParams6.height = luckyMoneyHistoryEnvelopeUI.f137438r;
                s0Var.n(R.id.ikh).setLayoutParams(layoutParams6);
                ViewGroup.LayoutParams layoutParams7 = s0Var.n(R.id.ikf).getLayoutParams();
                int i27 = luckyMoneyHistoryEnvelopeUI.f137439s;
                layoutParams7.width = i27;
                layoutParams7.height = i27;
                s0Var.n(R.id.ikf).setLayoutParams(layoutParams7);
                RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) s0Var.n(R.id.ikd).getLayoutParams();
                layoutParams8.addRule(3, R.id.ikj);
                layoutParams8.topMargin = 0;
                s0Var.n(R.id.ikd).setLayoutParams(layoutParams8);
            } else {
                i18 = 8;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                LinearLayout.LayoutParams layoutParams9 = (LinearLayout.LayoutParams) s0Var.n(R.id.ikg).getLayoutParams();
                layoutParams9.width = luckyMoneyHistoryEnvelopeUI.f137430g;
                layoutParams9.height = luckyMoneyHistoryEnvelopeUI.f137431h;
                layoutParams9.topMargin = 0;
                s0Var.n(R.id.ikg).setLayoutParams(layoutParams9);
                RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) s0Var.n(R.id.ikq).getLayoutParams();
                layoutParams10.width = luckyMoneyHistoryEnvelopeUI.f137430g;
                layoutParams10.height = luckyMoneyHistoryEnvelopeUI.f137431h;
                layoutParams10.topMargin = 0;
                s0Var.n(R.id.ikq).setLayoutParams(layoutParams10);
                ViewGroup.LayoutParams layoutParams11 = s0Var.n(R.id.ik_).getLayoutParams();
                layoutParams11.width = luckyMoneyHistoryEnvelopeUI.f137430g;
                layoutParams11.height = luckyMoneyHistoryEnvelopeUI.f137431h;
                s0Var.n(R.id.ik_).setLayoutParams(layoutParams11);
                fm3 fm3Var2 = em3Var.f398299g;
                if ((s0Var.n(R.id.ikm) == null || fm3Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var2.f399184x) || fm3Var2.D != 1) ? false : true) {
                    float fB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);
                    if (viewN6 != null) {
                        viewN6.setOutlineProvider(new t55.a(true, true, fB2));
                    }
                    if (viewN6 != null) {
                        viewN6.setClipToOutline(true);
                    }
                    ViewGroup.LayoutParams layoutParams12 = viewN6.getLayoutParams();
                    layoutParams12.width = luckyMoneyHistoryEnvelopeUI.f137430g;
                    layoutParams12.height = luckyMoneyHistoryEnvelopeUI.f137431h;
                    viewN6.setLayoutParams(layoutParams12);
                } else if (viewN6 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(8);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewN6, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN6.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewN6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(8);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewN7, arrayList9.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN7.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewN7, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "recalculateItemSize", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ViewGroup.LayoutParams layoutParams13 = s0Var.n(R.id.ikh).getLayoutParams();
                layoutParams13.width = luckyMoneyHistoryEnvelopeUI.f137430g;
                layoutParams13.height = luckyMoneyHistoryEnvelopeUI.f137432i;
                s0Var.n(R.id.ikh).setLayoutParams(layoutParams13);
                ViewGroup.LayoutParams layoutParams14 = s0Var.n(R.id.ikf).getLayoutParams();
                int i28 = luckyMoneyHistoryEnvelopeUI.f137433m;
                layoutParams14.width = i28;
                layoutParams14.height = i28;
                s0Var.n(R.id.ikf).setLayoutParams(layoutParams14);
            }
            o(s0Var, em3Var, false, f5Var);
        } else {
            i18 = 8;
        }
        s0Var.n(R.id.ikz).setOnClickListener(new g5(this, s0Var, em3Var, f5Var));
        if (em3Var.f398304o == 2) {
            View viewN8 = s0Var.n(R.id.iky);
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(viewN8, arrayList10.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN8.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewN8, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) s0Var.n(R.id.iky)).setTextSize(1, 11.0f);
        } else {
            View viewN9 = s0Var.n(R.id.iky);
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(Integer.valueOf(i18));
            Collections.reverse(arrayList11);
            ie0.a.d(viewN9, arrayList11.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN9.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewN9, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        s0Var.q(R.id.ike, em3Var.f398296d);
        TextView textView = (TextView) s0Var.n(R.id.ik9);
        if (em3Var.f398305p == 1) {
            textView.setText(em3Var.f398306q);
        } else if (em3Var.f398301i == 1) {
            textView.setText(em3Var.f398300h);
        } else {
            if (((ArrayList) luckyMoneyHistoryEnvelopeUI.f137445y).contains(em3Var.f398298f)) {
                textView.setText(R.string.gkb);
            }
        }
        String str = luckyMoneyHistoryEnvelopeUI.f137446z;
        if (str == null || str.length() <= 0 || !(luckyMoneyHistoryEnvelopeUI.f137446z.equals("zh_CN") || luckyMoneyHistoryEnvelopeUI.f137446z.equals("zh_TW") || luckyMoneyHistoryEnvelopeUI.f137446z.equals("zh_HK"))) {
            s0Var.n(R.id.ikf).setBackgroundResource(R.drawable.ccz);
            s0Var.p(R.id.ikf, R.string.gmm);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 s0Var, int i16) {
        ViewGroup.LayoutParams layoutParams = s0Var.itemView.getLayoutParams();
        LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138703e;
        layoutParams.width = luckyMoneyHistoryEnvelopeUI.f137428e;
        s0Var.itemView.setMinimumHeight(luckyMoneyHistoryEnvelopeUI.f137429f);
        s0Var.itemView.setLayoutParams(layoutParams);
        int iA = ba5.c.a(8);
        s0Var.itemView.setPadding(iA, iA, iA, iA);
        ViewGroup.LayoutParams layoutParams2 = s0Var.n(R.id.ikg).getLayoutParams();
        layoutParams2.width = luckyMoneyHistoryEnvelopeUI.f137430g;
        layoutParams2.height = luckyMoneyHistoryEnvelopeUI.f137431h;
        s0Var.n(R.id.ikg).setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = s0Var.n(R.id.ikq).getLayoutParams();
        layoutParams3.width = luckyMoneyHistoryEnvelopeUI.f137430g;
        layoutParams3.height = luckyMoneyHistoryEnvelopeUI.f137431h;
        s0Var.n(R.id.ikq).setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = s0Var.n(R.id.ik_).getLayoutParams();
        layoutParams4.width = luckyMoneyHistoryEnvelopeUI.f137430g;
        layoutParams4.height = luckyMoneyHistoryEnvelopeUI.f137431h;
        s0Var.n(R.id.ik_).setLayoutParams(layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = s0Var.n(R.id.ikh).getLayoutParams();
        layoutParams5.width = luckyMoneyHistoryEnvelopeUI.f137430g;
        layoutParams5.height = luckyMoneyHistoryEnvelopeUI.f137432i;
        s0Var.n(R.id.ikh).setLayoutParams(layoutParams5);
        ViewGroup.LayoutParams layoutParams6 = s0Var.n(R.id.ikf).getLayoutParams();
        int i17 = luckyMoneyHistoryEnvelopeUI.f137433m;
        layoutParams6.width = i17;
        layoutParams6.height = i17;
        s0Var.n(R.id.ikf).setLayoutParams(layoutParams6);
    }

    @Override // c75.r
    public void l(c75.s0 s0Var) {
        View viewN = s0Var.n(R.id.ikm);
        ListScrollPAGView listScrollPAGView = (ListScrollPAGView) s0Var.n(R.id.ikl);
        View viewN2 = s0Var.n(R.id.ikp);
        ListScrollPAGView listScrollPAGView2 = (ListScrollPAGView) s0Var.n(R.id.iko);
        if (viewN != null && viewN.getVisibility() == 0) {
            listScrollPAGView.n();
            if (s0Var instanceof t5) {
                t5 t5Var = (t5) s0Var;
                listScrollPAGView.i(t5Var.f138822n);
                t5Var.f138822n = null;
            }
        }
        if (viewN2 == null || viewN2.getVisibility() != 0) {
            return;
        }
        listScrollPAGView2.n();
        if (s0Var instanceof t5) {
            t5 t5Var2 = (t5) s0Var;
            listScrollPAGView2.i(t5Var2.f138823o);
            listScrollPAGView2.j(t5Var2.f138824p);
            t5Var2.f138823o = null;
            t5Var2.f138824p = null;
        }
    }

    public final boolean n(c75.s0 s0Var, fm3 fm3Var) {
        return (s0Var.n(R.id.ikj) == null || fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399175o) || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399176p)) ? false : true;
    }

    public final void o(c75.s0 s0Var, em3 em3Var, boolean z16, f5 f5Var) throws Throwable {
        if (z16) {
            View viewN = s0Var.n(R.id.iks);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN2 = s0Var.n(R.id.ij6);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN3 = s0Var.n(R.id.ikx);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN4 = s0Var.n(R.id.ikr);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "tryLoadCoverImage", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;ZLcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((ImageView) s0Var.n(R.id.ik_)).setImageBitmap(null);
        ((ImageView) s0Var.n(R.id.ik_)).setVisibility(0);
        ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Fa((ImageView) s0Var.n(R.id.ik_), em3Var, new i5(this, s0Var), 0, 0, 0);
        View viewN5 = s0Var.n(R.id.ikm);
        ListScrollPAGView listScrollPAGView = (ListScrollPAGView) s0Var.n(R.id.ikl);
        View viewN6 = s0Var.n(R.id.ikp);
        ListScrollPAGView listScrollPAGView2 = (ListScrollPAGView) s0Var.n(R.id.iko);
        if (!this.f138703e.C && viewN5 != null && viewN6 != null) {
            fm3 fm3Var = em3Var.f398299g;
            if (fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399184x)) {
                listScrollPAGView.n();
                listScrollPAGView2.n();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewN5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewN6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (em3Var.f398299g.D == 2) {
                if (s0Var instanceof t5) {
                    t5 t5Var = (t5) s0Var;
                    j5 j5Var = new j5(this, viewN6);
                    t5Var.f138823o = j5Var;
                    listScrollPAGView2.a(j5Var);
                    listScrollPAGView2.setRepeatCount(0);
                    listScrollPAGView2.setScaleMode(3);
                    k5 k5Var = new k5(this, f5Var, listScrollPAGView2, s0Var);
                    t5Var.f138824p = k5Var;
                    listScrollPAGView2.b(k5Var);
                }
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(viewN5, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN5.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(viewN5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                listScrollPAGView.n();
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, 1, s0Var.f20430d, new l5(this, f5Var, listScrollPAGView2, em3Var, viewN6));
            } else {
                if (s0Var instanceof t5) {
                    m5 m5Var = new m5(this, viewN5);
                    ((t5) s0Var).f138822n = m5Var;
                    listScrollPAGView.a(m5Var);
                }
                listScrollPAGView.b(new n5(this));
                listScrollPAGView.setRepeatCount(0);
                listScrollPAGView.setScaleMode(3);
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(8);
                Collections.reverse(arrayList8);
                ie0.a.d(viewN6, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN6.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(viewN6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertItem", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyHistoryEnvelopeUI$EnvelopeConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                listScrollPAGView2.n();
                viewN5.setOutlineProvider(new t55.a(true, true, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4)));
                viewN5.setClipToOutline(true);
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, 1, s0Var.f20430d, new o5(this, listScrollPAGView, em3Var, viewN5));
            }
        }
        if (n(s0Var, em3Var.f398299g)) {
            ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Ia((ImageView) s0Var.n(R.id.ikj), em3Var, new p5(this), 0, 0);
        }
    }
}
