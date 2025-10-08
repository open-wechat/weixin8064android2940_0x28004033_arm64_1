package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMarqueeTextView;
import wq4.rv1;

/* renamed from: com.tencent.mm.plugin.finder.live.widget.do, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Cdo implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveNoticeBannerView f111610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f111611e;

    public Cdo(FinderLiveNoticeBannerView finderLiveNoticeBannerView, rv1 rv1Var) {
        this.f111610d = finderLiveNoticeBannerView;
        this.f111611e = rv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        FinderLiveNoticeBannerView finderLiveNoticeBannerView = this.f111610d;
        FinderLiveMarqueeTextView finderLiveMarqueeTextView = finderLiveNoticeBannerView.f111160e;
        if (finderLiveMarqueeTextView == null) {
            kotlin.jvm.internal.o.o("noticeItemTxt");
            throw null;
        }
        rv1 rv1Var = this.f111611e;
        if (rv1Var != null) {
            string = (finderLiveNoticeBannerView.f111162g != finderLiveNoticeBannerView.f111161f || rv1Var.getInteger(5) <= 0) ? rv1Var.getInteger(20) == 1 ? finderLiveNoticeBannerView.getContext().getString(R.string.nli, md2.j4.f304079a.v(rv1Var.getInteger(0) * 1000)) : finderLiveNoticeBannerView.getContext().getString(R.string.nli, md2.j4.r(md2.j4.f304079a, rv1Var.getInteger(0) * 1000, null, false, false, 14, null)) : finderLiveNoticeBannerView.getContext().getString(R.string.m8v, Integer.valueOf(rv1Var.getInteger(5)));
        } else {
            finderLiveNoticeBannerView.getClass();
            string = null;
        }
        if (string == null) {
            string = md2.k4.f304092a.A1() ? finderLiveNoticeBannerView.getContext().getString(R.string.f47253cs4) : "";
            kotlin.jvm.internal.o.d(string);
        }
        finderLiveMarqueeTextView.d(string, false);
        FinderLiveMarqueeTextView finderLiveMarqueeTextView2 = finderLiveNoticeBannerView.f111160e;
        if (finderLiveMarqueeTextView2 != null) {
            finderLiveMarqueeTextView2.e();
        } else {
            kotlin.jvm.internal.o.o("noticeItemTxt");
            throw null;
        }
    }
}
