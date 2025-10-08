package wu3;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y implements RecyclerView.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f417528d;

    public y(k0 k0Var) {
        this.f417528d = k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    @Override // androidx.recyclerview.widget.RecyclerView.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V1(android.view.View r10) {
        /*
            r9 = this;
            java.lang.String r0 = "onChildViewDetachedFromWindow"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnChildAttachStateChangeListener$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "view"
            kotlin.jvm.internal.o.g(r10, r2)
            wu3.k0 r2 = r9.f417528d
            com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView r3 = wu3.k0.d(r2)
            r4 = 0
            if (r3 == 0) goto L1c
            androidx.recyclerview.widget.h3 r3 = r3.v0(r10)
            goto L1d
        L1c:
            r3 = r4
        L1d:
            boolean r5 = r3 instanceof wu3.b
            if (r5 == 0) goto L24
            wu3.b r3 = (wu3.b) r3
            goto L25
        L24:
            r3 = r4
        L25:
            boolean r5 = wu3.k0.b(r2)
            if (r3 == 0) goto L30
            android.widget.ImageView r6 = r3.i()
            goto L31
        L30:
            r6 = r4
        L31:
            java.lang.String r7 = "access$setVideoStatusIconVisibility"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r8)
            r2.n(r6, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r8)
            if (r3 == 0) goto L45
            android.widget.FrameLayout r3 = r3.h()
            goto L46
        L45:
            r3 = r4
        L46:
            java.lang.String r5 = "getVideoViewInContainer"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
            boolean r7 = bv3.y0.e(r3)
            if (r7 == 0) goto L67
            if (r3 == 0) goto L5b
            r7 = 0
            android.view.View r3 = r3.getChildAt(r7)
            goto L5c
        L5b:
            r3 = r4
        L5c:
            boolean r7 = r3 instanceof com.tencent.mm.plugin.sns.ui.OnlineVideoView
            if (r7 == 0) goto L67
            r4 = r3
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r4 = (com.tencent.mm.plugin.sns.ui.OnlineVideoView) r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
            goto L6a
        L67:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
        L6a:
            if (r4 != 0) goto L6d
            goto L71
        L6d:
            r3 = 0
            r4.setAlpha(r3)
        L71:
            com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView r2 = wu3.k0.d(r2)
            if (r2 == 0) goto L7a
            r2.t0(r10)
        L7a:
            r10.hashCode()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.y.V1(android.view.View):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void h2(View view) {
        c2 adapter;
        SnsMethodCalculate.markStartTimeMs("onChildViewAttachedToWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnChildAttachStateChangeListener$1");
        kotlin.jvm.internal.o.g(view, "view");
        k0 k0Var = this.f417528d;
        OverScrollRecyclerView overScrollRecyclerViewD = k0.d(k0Var);
        int iT0 = overScrollRecyclerViewD != null ? overScrollRecyclerViewD.t0(view) : -1;
        OverScrollRecyclerView overScrollRecyclerViewD2 = k0.d(k0Var);
        boolean z16 = false;
        int itemCount = (overScrollRecyclerViewD2 == null || (adapter = overScrollRecyclerViewD2.getAdapter()) == null) ? 0 : adapter.getItemCount();
        view.hashCode();
        OverScrollRecyclerView overScrollRecyclerViewD3 = k0.d(k0Var);
        h3 h3VarV0 = overScrollRecyclerViewD3 != null ? overScrollRecyclerViewD3.v0(view) : null;
        boolean zB = k0.b(k0Var);
        boolean z17 = h3VarV0 instanceof b;
        b bVar = z17 ? (b) h3VarV0 : null;
        ImageView imageViewI = bVar != null ? bVar.i() : null;
        SnsMethodCalculate.markStartTimeMs("access$setVideoStatusIconVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        k0Var.n(imageViewI, zB);
        SnsMethodCalculate.markEndTimeMs("access$setVideoStatusIconVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        SnsMethodCalculate.markStartTimeMs("access$getMSplashVideoLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        h1 h1Var = k0Var.f417440t;
        SnsMethodCalculate.markEndTimeMs("access$getMSplashVideoLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        if (h1Var != null && h1Var.b()) {
            z16 = true;
        }
        if (!z16 && iT0 != -1 && iT0 != itemCount - 1) {
            k0.a(k0Var).i(iT0);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMIsSmoothMode$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        SnsMethodCalculate.markEndTimeMs("access$getMIsSmoothMode$p", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        if (k0Var.f417432l) {
            k0.E.f(z17 ? (b) h3VarV0 : null);
        }
        SnsMethodCalculate.markEndTimeMs("onChildViewAttachedToWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$mOnChildAttachStateChangeListener$1");
    }
}
