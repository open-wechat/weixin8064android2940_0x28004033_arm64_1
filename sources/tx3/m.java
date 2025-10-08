package tx3;

import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;

/* loaded from: classes4.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContentFragment f368026d;

    public m(ContentFragment contentFragment) {
        this.f368026d = contentFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0034  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r10 = this;
            java.lang.String r0 = "run"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment$7"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment r2 = r10.f368026d
            tx3.q r3 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment.P(r2)
            if (r3 != 0) goto L14
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L14:
            java.lang.String r3 = "access$700"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            mx3.g0 r5 = r2.B
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            boolean r5 = r5.f307530b
            if (r5 != 0) goto L34
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            mx3.g0 r5 = r2.B
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            java.lang.String r3 = r5.backgroundCoverUrl
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Le5
        L34:
            java.lang.String r3 = "access$1500"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            boolean r5 = r2.F
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            if (r5 != 0) goto Le5
            java.lang.String r3 = "access$1502"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            r5 = 1
            r2.F = r5
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            tx3.q r3 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment.P(r2)
            android.widget.LinearLayout r3 = tx3.q.a(r3)
            r4 = 0
            r3.setVisibility(r4)
            tx3.q r3 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment.P(r2)
            android.widget.ImageView r3 = r3.f368030b
            android.widget.ImageView$ScaleType r5 = android.widget.ImageView.ScaleType.CENTER_CROP
            r3.setScaleType(r5)
            tx3.q r3 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment.P(r2)
            android.widget.LinearLayout r3 = tx3.q.a(r3)
            android.view.ViewTreeObserver r3 = r3.getViewTreeObserver()
            tx3.l r5 = new tx3.l
            r5.<init>(r10)
            r3.addOnPreDrawListener(r5)
            tx3.b r3 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment.O(r2)
            tx3.q r2 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment.P(r2)
            android.widget.LinearLayout r2 = tx3.q.a(r2)
            r3.getClass()
            java.lang.String r5 = "getPageHeight"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r6)
        L8c:
            mx3.g0 r7 = r3.f368005d
            java.util.LinkedList r7 = r7.f307531c
            int r7 = r7.size()
            if (r4 >= r7) goto Le2
            mx3.g0 r7 = r3.f368005d
            java.util.LinkedList r7 = r7.f307531c
            java.lang.Object r7 = r7.get(r4)
            nx3.d0 r7 = (nx3.d0) r7
            android.content.Context r8 = r2.getContext()
            int r9 = r3.f368007f
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 r7 = com.tencent.mm.plugin.sns.ui.sa.a(r8, r7, r2, r9)
            android.view.View r8 = r7.v()
            android.view.ViewParent r8 = r8.getParent()
            if (r8 == 0) goto Ld1
            android.view.View r8 = r7.v()
            android.view.ViewParent r8 = r8.getParent()
            boolean r8 = r8 instanceof android.view.ViewGroup
            if (r8 == 0) goto Ld1
            android.view.View r8 = r7.v()
            android.view.ViewParent r8 = r8.getParent()
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            android.view.View r9 = r7.v()
            r8.removeView(r9)
        Ld1:
            android.view.View r8 = r7.v()
            r8.setTag(r7)
            android.view.View r7 = r7.v()
            r2.addView(r7)
            int r4 = r4 + 1
            goto L8c
        Le2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r6)
        Le5:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tx3.m.run():void");
    }
}
