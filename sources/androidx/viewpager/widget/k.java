package androidx.viewpager.widget;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes12.dex */
public class k extends g4.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPager f8122e;

    public k(ViewPager viewPager) {
        this.f8122e = viewPager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // g4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onInitializeAccessibilityEvent(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
        /*
            r2 = this;
            super.onInitializeAccessibilityEvent(r3, r4)
            java.lang.Class<androidx.viewpager.widget.ViewPager> r3 = androidx.viewpager.widget.ViewPager.class
            java.lang.String r3 = r3.getName()
            r4.setClassName(r3)
            androidx.viewpager.widget.ViewPager r3 = r2.f8122e
            androidx.viewpager.widget.a r0 = r3.mAdapter
            if (r0 == 0) goto L1a
            int r0 = r0.getCount()
            r1 = 1
            if (r0 <= r1) goto L1a
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r4.setScrollable(r1)
            int r0 = r4.getEventType()
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 != r1) goto L3b
            androidx.viewpager.widget.a r0 = r3.mAdapter
            if (r0 == 0) goto L3b
            int r0 = r0.getCount()
            r4.setItemCount(r0)
            int r0 = r3.mCurItem
            r4.setFromIndex(r0)
            int r3 = r3.mCurItem
            r4.setToIndex(r3)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.k.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, h4.l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.n(ViewPager.class.getName());
        ViewPager viewPager = this.f8122e;
        a aVar = viewPager.mAdapter;
        lVar.t(aVar != null && aVar.getCount() > 1);
        if (viewPager.canScrollHorizontally(1)) {
            lVar.a(4096);
        }
        if (viewPager.canScrollHorizontally(-1)) {
            lVar.a(8192);
        }
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) throws Resources.NotFoundException {
        if (super.performAccessibilityAction(view, i16, bundle)) {
            return true;
        }
        ViewPager viewPager = this.f8122e;
        if (i16 == 4096) {
            if (!viewPager.canScrollHorizontally(1)) {
                return false;
            }
            viewPager.setCurrentItem(viewPager.mCurItem + 1);
            return true;
        }
        if (i16 != 8192 || !viewPager.canScrollHorizontally(-1)) {
            return false;
        }
        viewPager.setCurrentItem(viewPager.mCurItem - 1);
        return true;
    }
}
