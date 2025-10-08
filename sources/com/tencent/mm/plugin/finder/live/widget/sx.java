package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class sx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f113167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveTaskBannerViewNew f113168e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx(boolean z16, FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew) {
        super(0);
        this.f113167d = z16;
        this.f113168e = finderLiveTaskBannerViewNew;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f113167d;
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew = this.f113168e;
        if (z16) {
            View view = finderLiveTaskBannerViewNew.f111179f;
            if (view == null) {
                kotlin.jvm.internal.o.o("bgView");
                throw null;
            }
            view.setBackground(finderLiveTaskBannerViewNew.getContext().getDrawable(R.drawable.f38573cv1));
        } else {
            View view2 = finderLiveTaskBannerViewNew.f111179f;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("bgView");
                throw null;
            }
            view2.setBackground(finderLiveTaskBannerViewNew.getContext().getDrawable(R.drawable.f38572cv0));
        }
        return oh5.f0.f319900a;
    }
}
