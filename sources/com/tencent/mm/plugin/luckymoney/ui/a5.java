package com.tencent.mm.plugin.luckymoney.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class a5 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138035d;

    public a5(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI) {
        this.f138035d = luckyMoneyHistoryEnvelopeUI;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 c2Var, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws Throwable {
        MMPAGView mMPAGView;
        boolean z16;
        ImageView imageView;
        ImageView imageView2;
        ListScrollPAGView listScrollPAGView;
        q4 q4Var;
        int color;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "click envelope: %s", Integer.valueOf(i16));
        c75.c cVar = (c75.c) ((c75.s0) h3Var).f20435i;
        if (cVar instanceof f5) {
            em3 em3Var = ((f5) cVar).f138257d;
            int i17 = LuckyMoneyHistoryEnvelopeUI.D;
            LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138035d;
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(luckyMoneyHistoryEnvelopeUI.getContext()).inflate(R.layout.bv6, (ViewGroup) luckyMoneyHistoryEnvelopeUI.f137440t, false);
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.j69);
            View viewFindViewById = viewGroup.findViewById(R.id.j5w);
            TextView textView = (TextView) viewGroup.findViewById(R.id.j6c);
            ImageView imageView3 = (ImageView) viewGroup.findViewById(R.id.j67);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.j68);
            ViewGroup viewGroup3 = (ViewGroup) viewGroup.findViewById(R.id.j6e);
            ImageView imageView4 = (ImageView) viewGroup.findViewById(R.id.j5v);
            ImageView imageView5 = (ImageView) viewGroup.findViewById(R.id.j5z);
            View viewFindViewById2 = viewGroup.findViewById(R.id.j60);
            View viewFindViewById3 = viewGroup.findViewById(R.id.j5y);
            MMPAGView mMPAGView2 = (MMPAGView) viewGroup.findViewById(R.id.j5x);
            if (mMPAGView2 != null) {
                mMPAGView2.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
            }
            View viewFindViewById4 = viewGroup.findViewById(R.id.j62);
            MMPAGView mMPAGView3 = (MMPAGView) viewGroup.findViewById(R.id.j61);
            if (mMPAGView3 != null) {
                mMPAGView = mMPAGView2;
                z16 = true;
                mMPAGView3.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
            } else {
                mMPAGView = mMPAGView2;
                z16 = true;
            }
            MMPAGView mMPAGView4 = mMPAGView;
            p4 p4Var = new p4(luckyMoneyHistoryEnvelopeUI, em3Var, viewFindViewById4, viewFindViewById2, imageView4, viewFindViewById, viewGroup2, viewFindViewById3);
            View viewFindViewById5 = viewGroup.findViewById(R.id.quu);
            ListScrollPAGView listScrollPAGView2 = (ListScrollPAGView) viewGroup.findViewById(R.id.qut);
            q4 q4Var2 = new q4(luckyMoneyHistoryEnvelopeUI);
            WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.j6f);
            Button button = (Button) viewGroup.findViewById(R.id.j6g);
            textView.setText(R.string.gjq);
            textView2.setText(luckyMoneyHistoryEnvelopeUI.getString(R.string.god, ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(luckyMoneyHistoryEnvelopeUI.getContext(), nt0.w1.m(), is4.a.h(luckyMoneyHistoryEnvelopeUI.getContext(), R.dimen.a4r))));
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(imageView3, nt0.w1.s(), 0.06f);
            viewGroup3.setVisibility(8);
            imageView4.setVisibility(0);
            ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Fa(imageView4, em3Var, null, 0, 0, 0);
            fm3 fm3Var = em3Var.f398299g;
            if (fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399175o) || com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398299g.f399176p)) {
                imageView = imageView5;
                imageView.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) weImageView.getLayoutParams();
                layoutParams.topMargin = is4.a.b(luckyMoneyHistoryEnvelopeUI.getContext(), 24);
                weImageView.setLayoutParams(layoutParams);
            } else {
                ba5.c.b(imageView5);
                imageView = imageView5;
                imageView.setVisibility(0);
                ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Ia(imageView, em3Var, null, 0, 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) weImageView.getLayoutParams();
                layoutParams2.topMargin = 0;
                weImageView.setLayoutParams(layoutParams2);
            }
            kotlinx.coroutines.x0 x0VarB = com.tencent.mm.wallet_core.model.z1.f200684a.b();
            if (((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).sa()) {
                imageView2 = imageView;
                listScrollPAGView = listScrollPAGView2;
                LuckyMoneyNewReceiveUI.F1.a(em3Var, viewFindViewById3, mMPAGView4, viewFindViewById4, mMPAGView3, p4Var, x0VarB);
            } else {
                imageView2 = imageView;
                listScrollPAGView = listScrollPAGView2;
                LuckyMoneyNotHookReceiveUI.S6(em3Var, viewFindViewById3, mMPAGView4, viewFindViewById4, mMPAGView3, p4Var, x0VarB);
            }
            fm3 fm3Var2 = em3Var.f398299g;
            if (fm3Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var2.F)) {
                q4Var = q4Var2;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "[renderEnvelopeAtmosphereDynamic] data is null ,return ", null);
            } else {
                listScrollPAGView.a(q4Var2);
                listScrollPAGView.setScaleMode(3);
                listScrollPAGView.setRepeatCount(0);
                listScrollPAGView.b(new t4(luckyMoneyHistoryEnvelopeUI));
                q4Var = q4Var2;
                imageView4.postDelayed(new u4(luckyMoneyHistoryEnvelopeUI, viewFindViewById, em3Var, viewFindViewById5, listScrollPAGView, x0VarB, imageView4), 50L);
            }
            button.setClickable(false);
            String strN = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (strN == null || strN.length() <= 0 || !(strN.equals("zh_CN") || strN.equals("zh_TW") || strN.equals("zh_HK"))) {
                button.setBackgroundResource(R.drawable.ccz);
                button.setText(R.string.gmm);
            } else {
                button.setBackgroundResource(R.drawable.c3t);
            }
            viewGroup.setFocusable(false);
            viewGroup.setClickable(true);
            viewGroup.setImportantForAccessibility(2);
            viewGroup2.setFocusable(true);
            button.setImportantForAccessibility(2);
            weImageView.setEnableColorFilter(false);
            weImageView.setImageResource(R.drawable.alt);
            if (com.tencent.mm.ui.oj.C()) {
                color = luckyMoneyHistoryEnvelopeUI.getResources().getColor(R.color.BW_0_Alpha_0_8);
                viewGroup.setBackgroundResource(R.color.BW_0_Alpha_0_8);
            } else {
                color = luckyMoneyHistoryEnvelopeUI.getResources().getColor(R.color.x8);
                viewGroup.setBackgroundResource(R.color.x8);
            }
            com.tencent.mm.ui.widget.dialog.h2 h2Var = new com.tencent.mm.ui.widget.dialog.h2(luckyMoneyHistoryEnvelopeUI.getContext(), R.style.i7);
            h2Var.setContentView(viewGroup);
            h2Var.getWindow().setLayout(-1, -1);
            h2Var.getWindow().getDecorView().setSystemUiVisibility(h2Var.getWindow().getDecorView().getWindowSystemUiVisibility() | 1024);
            h2Var.getWindow().setStatusBarColor(color);
            h2Var.setOnShowListener(new r4(luckyMoneyHistoryEnvelopeUI, h2Var));
            h2Var.show();
            com.tencent.mm.plugin.luckymoney.model.z4.A(viewGroup2);
            com.tencent.mm.plugin.luckymoney.model.z4.A(imageView2);
            weImageView.setOnClickListener(new s4(luckyMoneyHistoryEnvelopeUI, h2Var, mMPAGView4, p4Var, mMPAGView3, listScrollPAGView, q4Var, x0VarB));
        }
    }
}
