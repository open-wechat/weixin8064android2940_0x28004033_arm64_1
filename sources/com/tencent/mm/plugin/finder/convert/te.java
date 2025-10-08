package com.tencent.mm.plugin.finder.convert;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderFeedLiveRecommendView;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class te implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.f1 f98906e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f98907f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xe f98908g;

    public te(c75.s0 s0Var, sf2.f1 f1Var, int i16, xe xeVar) {
        this.f98905d = s0Var;
        this.f98906e = f1Var;
        this.f98907f = i16;
        this.f98908g = xeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c75.s0 s0Var = this.f98905d;
        FinderFeedLiveRecommendView finderFeedLiveRecommendView = (FinderFeedLiveRecommendView) s0Var.n(R.id.efr);
        sf2.f1 f1Var = this.f98906e;
        jp1 liveInfo = f1Var.getFeedObject().getLiveInfo();
        finderFeedLiveRecommendView.getClass();
        StringBuilder sb6 = new StringBuilder("update liveStatus=");
        int i16 = this.f98907f;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveRecommendView", sb6.toString(), null);
        if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).we(liveInfo)) {
            boolean zA = liveInfo != null ? qd2.a.f335566a.a(liveInfo, "") : false;
            StringBuilder sb7 = new StringBuilder("update live is charge live:");
            sb7.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
            sb7.append(",chargeLiveCanPlay:");
            sb7.append(zA);
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveRecommendView", sb7.toString(), null);
            if (zA) {
                TextView textView = finderFeedLiveRecommendView.f123310f;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("entryTextView");
                    throw null;
                }
                textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dcn));
            } else {
                TextView textView2 = finderFeedLiveRecommendView.f123310f;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("entryTextView");
                    throw null;
                }
                textView2.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dco));
            }
        } else if (i16 == 1) {
            TextView textView3 = finderFeedLiveRecommendView.f123310f;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("entryTextView");
                throw null;
            }
            textView3.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dcm));
        } else {
            TextView textView4 = finderFeedLiveRecommendView.f123310f;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("entryTextView");
                throw null;
            }
            textView4.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dcj));
        }
        int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.nl.H6).getValue()).p()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveRecommendView", "updateStyle style=" + iIntValue, null);
        if (iIntValue == 1) {
            TextView textView5 = finderFeedLiveRecommendView.f123310f;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("entryTextView");
                throw null;
            }
            textView5.setTextSize(17.0f);
            textView5.setTextColor(textView5.getResources().getColor(R.color.adh));
            textView5.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            View view = finderFeedLiveRecommendView.f123311g;
            if (view == null) {
                kotlin.jvm.internal.o.o("entryBg");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = ah0.v.R(48);
            layoutParams.width = ah0.v.R(184);
            view.setLayoutParams(layoutParams);
            view.setBackgroundResource(R.drawable.czb);
        } else if (iIntValue != 2) {
            View view2 = finderFeedLiveRecommendView.f123311g;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("entryBg");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.height = ah0.v.R(56);
            layoutParams2.width = ah0.v.R(188);
            view2.setLayoutParams(layoutParams2);
            view2.setBackground(view2.getContext().getDrawable(R.drawable.f38423ya));
            TextView textView6 = finderFeedLiveRecommendView.f123310f;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("entryTextView");
                throw null;
            }
            textView6.setTextSize(20.0f);
            textView6.setTextColor(textView6.getResources().getColor(R.color.f35393an));
            textView6.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            TextView textView7 = finderFeedLiveRecommendView.f123310f;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("entryTextView");
                throw null;
            }
            textView7.setTextSize(17.0f);
            textView7.setTextColor(textView7.getResources().getColor(R.color.f35393an));
            textView7.setShadowLayer(0.25f, 0.0f, 0.0f, Color.parseColor("#80000000"));
            View view3 = finderFeedLiveRecommendView.f123311g;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("entryBg");
                throw null;
            }
            view3.setBackground(view3.getContext().getDrawable(R.drawable.b7w));
        }
        FinderFeedLiveRecommendView finderFeedLiveRecommendView2 = (FinderFeedLiveRecommendView) s0Var.n(R.id.efr);
        xe xeVar = this.f98908g;
        finderFeedLiveRecommendView2.setOnClickListener(new re(xeVar, s0Var, f1Var));
        ((FinderFeedLiveRecommendView) s0Var.n(R.id.efr)).setOnLongClickListener(new se(xeVar, s0Var));
    }
}
