package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class od extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedMegaVideoBtnAnimUIC f127294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od(FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC) {
        super(0);
        this.f127294d = finderFeedMegaVideoBtnAnimUIC;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f127294d;
        View view = finderFeedMegaVideoBtnAnimUIC.f125524e;
        if (view != null) {
            View view2 = view.getVisibility() == 0 ? view : null;
            if (view2 != null) {
                ValueAnimator valueAnimator = finderFeedMegaVideoBtnAnimUIC.f125527h;
                if (valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                ((TextView) view2.findViewById(R.id.iqr)).setAlpha(0.0f);
                View viewFindViewById = view2.findViewById(R.id.f39779v2);
                int color = view2.getContext().getResources().getColor(R.color.f36076tz);
                int color2 = view2.getContext().getResources().getColor(R.color.f36087ua);
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.removeAllListeners();
                valueAnimator.addUpdateListener(new nd(view2, finderFeedMegaVideoBtnAnimUIC, viewFindViewById, color2, color));
                valueAnimator.start();
            }
        }
        finderFeedMegaVideoBtnAnimUIC.f125524e = null;
        return oh5.f0.f319900a;
    }
}
