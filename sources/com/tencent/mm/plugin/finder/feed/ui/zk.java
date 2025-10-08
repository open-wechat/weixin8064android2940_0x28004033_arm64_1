package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class zk implements com.google.android.material.appbar.g {

    /* renamed from: a */
    public final /* synthetic */ FinderTopicFeedUI f104971a;

    public zk(FinderTopicFeedUI finderTopicFeedUI) {
        this.f104971a = finderTopicFeedUI;
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout view, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        ConcurrentHashMap concurrentHashMap = FinderTopicFeedUI.F;
        FinderTopicFeedUI finderTopicFeedUI = this.f104971a;
        finderTopicFeedUI.getClass();
        float fAbs = (Math.abs(i16) * 1.0f) / view.getTotalScrollRange();
        if (fAbs == finderTopicFeedUI.E) {
            return;
        }
        finderTopicFeedUI.E = fAbs;
        if (fAbs < 0.5f) {
            finderTopicFeedUI.W6();
            finderTopicFeedUI.X6();
            return;
        }
        int color = finderTopicFeedUI.getResources().getColor(R.color.c);
        int i17 = (int) (((fAbs - 0.5f) / 0.5f) * 255);
        RelativeLayout relativeLayout = finderTopicFeedUI.f103840x;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(com.tencent.mm.ui.gk.a(color, i17));
        }
        finderTopicFeedUI.getController().H0(com.tencent.mm.ui.gk.a(color, i17));
        WeImageView weImageView = finderTopicFeedUI.f103842z;
        if (weImageView != null) {
            weImageView.setIconColor(finderTopicFeedUI.getResources().getColor(R.color.f5));
        }
        WeImageView weImageView2 = finderTopicFeedUI.f103841y;
        if (weImageView2 != null) {
            weImageView2.setIconColor(finderTopicFeedUI.getResources().getColor(R.color.f5));
        }
        TextView textView = finderTopicFeedUI.A;
        if (textView != null) {
            textView.setTextColor(finderTopicFeedUI.getResources().getColor(R.color.f5));
        }
    }
}
