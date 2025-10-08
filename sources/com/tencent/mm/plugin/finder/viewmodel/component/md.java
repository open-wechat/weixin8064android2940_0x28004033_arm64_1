package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class md extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedMegaVideoBtnAnimUIC f127103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(c75.s0 s0Var, FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC) {
        super(0);
        this.f127102d = s0Var;
        this.f127103e = finderFeedMegaVideoBtnAnimUIC;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        c75.s0 s0Var = this.f127102d;
        View viewN = s0Var.n(R.id.eft);
        if (viewN == null) {
            ViewStub viewStub = (ViewStub) s0Var.n(R.id.ipv);
            viewN = viewStub != null ? viewStub.inflate() : null;
        }
        if (viewN != null) {
            FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f127103e;
            if (finderFeedMegaVideoBtnAnimUIC.f125527h.isRunning() || viewN.getVisibility() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMegaVideoBtnAnimUIC", "startAppearAnim: the guide view is showing", null);
            } else {
                finderFeedMegaVideoBtnAnimUIC.f125524e = viewN;
                viewN.setOnClickListener(new id(s0Var));
                finderFeedMegaVideoBtnAnimUIC.f125525f = s0Var.n(R.id.ipz).getWidth();
                TextView textView = (TextView) viewN.findViewById(R.id.iqq);
                if (textView != null) {
                    textView.setText(((TextView) s0Var.n(R.id.f42113iq1)).getText());
                    textView.setTextColor(viewN.getContext().getResources().getColor(R.color.BW_100));
                }
                ((WeImageView) viewN.findViewById(R.id.iqs)).setIconColor(viewN.getContext().getResources().getColor(R.color.BW_100));
                ((TextView) viewN.findViewById(R.id.iqr)).setAlpha(0.0f);
                View viewFindViewById = viewN.findViewById(R.id.f39779v2);
                viewFindViewById.getLayoutParams().width = finderFeedMegaVideoBtnAnimUIC.f125525f;
                viewFindViewById.requestLayout();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMegaVideoBtnAnimUIC$startAppearAnim$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMegaVideoBtnAnimUIC$startAppearAnim$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                Context context = s0Var.f20431e;
                int color = context.getResources().getColor(R.color.f36076tz);
                int color2 = context.getResources().getColor(R.color.f36087ua);
                ValueAnimator valueAnimator = finderFeedMegaVideoBtnAnimUIC.f125527h;
                valueAnimator.removeAllUpdateListeners();
                valueAnimator.removeAllListeners();
                valueAnimator.addUpdateListener(new jd(finderFeedMegaVideoBtnAnimUIC, viewN, viewFindViewById, color, color2));
                valueAnimator.addListener(new kd(viewFindViewById));
                valueAnimator.start();
                ah0.v.T(5000L, new ld(finderFeedMegaVideoBtnAnimUIC));
            }
        }
        return oh5.f0.f319900a;
    }
}
