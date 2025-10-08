package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.ScrollView;
import com.tencent.mm.view.RCConstraintLayout;

/* loaded from: classes9.dex */
public final class qd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ze f102957d;

    public qd(ze zeVar) {
        this.f102957d = zeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ze zeVar = this.f102957d;
        ScrollView scrollView = zeVar.H;
        if (scrollView == null) {
            kotlin.jvm.internal.o.o("sv");
            throw null;
        }
        int height = scrollView.getHeight();
        ScrollView scrollView2 = zeVar.H;
        if (scrollView2 == null) {
            kotlin.jvm.internal.o.o("sv");
            throw null;
        }
        int width = scrollView2.getWidth();
        String str = zeVar.f105391d;
        StringBuilder sb6 = new StringBuilder("#fixContentLayoutSize realSpace=");
        sb6.append(height);
        sb6.append(" height=");
        RCConstraintLayout rCConstraintLayout = zeVar.f105396i;
        if (rCConstraintLayout == null) {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
        sb6.append(rCConstraintLayout.getHeight());
        sb6.append(" realWidthSpace=");
        sb6.append(width);
        sb6.append(" width=");
        RCConstraintLayout rCConstraintLayout2 = zeVar.f105396i;
        if (rCConstraintLayout2 == null) {
            kotlin.jvm.internal.o.o("concertTicketViewRoot");
            throw null;
        }
        sb6.append(rCConstraintLayout2.getWidth());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (height > 0) {
            View view = zeVar.f105395h;
            if (view == null) {
                kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                throw null;
            }
            if (view.getHeight() <= 0 || width <= 0) {
                return;
            }
            View view2 = zeVar.f105395h;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                throw null;
            }
            if (view2.getWidth() > 0) {
                float f16 = height;
                if (zeVar.f105395h == null) {
                    kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                    throw null;
                }
                float height2 = f16 / r4.getHeight();
                float f17 = width;
                if (zeVar.f105395h == null) {
                    kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                    throw null;
                }
                float fMin = Math.min(height2, f17 / r4.getWidth());
                com.tencent.mm.sdk.platformtools.m2.j(zeVar.f105391d, "#fixContentLayoutScale " + fMin, null);
                if (fMin >= 1.0f) {
                    View view3 = zeVar.f105395h;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                        throw null;
                    }
                    view3.setScaleX(1.0f);
                    View view4 = zeVar.f105395h;
                    if (view4 != null) {
                        view4.setScaleY(1.0f);
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                        throw null;
                    }
                }
                View view5 = zeVar.f105395h;
                if (view5 == null) {
                    kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                    throw null;
                }
                view5.setPivotY(0.0f);
                View view6 = zeVar.f105395h;
                if (view6 == null) {
                    kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                    throw null;
                }
                view6.setScaleX(fMin);
                View view7 = zeVar.f105395h;
                if (view7 != null) {
                    view7.setScaleY(fMin);
                } else {
                    kotlin.jvm.internal.o.o("ticketAndBottomJumpArea");
                    throw null;
                }
            }
        }
    }
}
