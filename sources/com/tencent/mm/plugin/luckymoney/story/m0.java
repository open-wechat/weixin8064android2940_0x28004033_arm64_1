package com.tencent.mm.plugin.luckymoney.story;

import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import java.util.Set;

/* loaded from: classes4.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f137206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryVideoManager f137207e;

    public m0(EnvelopeStoryVideoManager envelopeStoryVideoManager, b1 b1Var) {
        this.f137207e = envelopeStoryVideoManager;
        this.f137206d = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set = EnvelopeStoryVideoManager.f137112o;
        this.f137207e.getClass();
        b1 b1Var = this.f137206d;
        if (b1Var.f137145n.getTop() < 0 || b1Var.f137145n.getTop() > oj.p(a3.f181960a)) {
            ((RelativeLayout.LayoutParams) b1Var.f137148q.getLayoutParams()).topMargin = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.f36462bl);
        } else {
            ((RelativeLayout.LayoutParams) b1Var.f137148q.getLayoutParams()).topMargin = (oj.p(a3.f181960a) - b1Var.f137145n.getTop()) + is4.a.b(a3.f181960a, 12);
        }
        b1Var.f137148q.requestLayout();
    }
}
