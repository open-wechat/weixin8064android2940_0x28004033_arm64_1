package j25;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.ui.mogic.WxViewPager;
import h4.l;

/* loaded from: classes12.dex */
public class h extends g4.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxViewPager f276492e;

    public h(WxViewPager wxViewPager) {
        this.f276492e = wxViewPager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    @Override // g4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onInitializeAccessibilityEvent(android.view.View r4, android.view.accessibility.AccessibilityEvent r5) {
        /*
            r3 = this;
            super.onInitializeAccessibilityEvent(r4, r5)
            java.lang.Class<com.tencent.mm.ui.mogic.WxViewPager> r4 = com.tencent.mm.ui.mogic.WxViewPager.class
            java.lang.String r4 = r4.getName()
            r5.setClassName(r4)
            android.view.accessibility.AccessibilityRecord r4 = android.view.accessibility.AccessibilityRecord.obtain()
            com.tencent.mm.ui.mogic.WxViewPager r0 = r3.f276492e
            androidx.viewpager.widget.a r1 = com.tencent.mm.ui.mogic.WxViewPager.access$200(r0)
            if (r1 == 0) goto L24
            androidx.viewpager.widget.a r1 = com.tencent.mm.ui.mogic.WxViewPager.access$200(r0)
            int r1 = r1.getCount()
            r2 = 1
            if (r1 <= r2) goto L24
            goto L25
        L24:
            r2 = 0
        L25:
            r4.setScrollable(r2)
            int r5 = r5.getEventType()
            r1 = 4096(0x1000, float:5.74E-42)
            if (r5 != r1) goto L4f
            androidx.viewpager.widget.a r5 = com.tencent.mm.ui.mogic.WxViewPager.access$200(r0)
            if (r5 == 0) goto L4f
            androidx.viewpager.widget.a r5 = com.tencent.mm.ui.mogic.WxViewPager.access$200(r0)
            int r5 = r5.getCount()
            r4.setItemCount(r5)
            int r5 = com.tencent.mm.ui.mogic.WxViewPager.access$300(r0)
            r4.setFromIndex(r5)
            int r5 = com.tencent.mm.ui.mogic.WxViewPager.access$300(r0)
            r4.setToIndex(r5)
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j25.h.onInitializeAccessibilityEvent(android.view.View, android.view.accessibility.AccessibilityEvent):void");
    }

    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.n(WxViewPager.class.getName());
        WxViewPager wxViewPager = this.f276492e;
        lVar.t(wxViewPager.mAdapter != null && wxViewPager.mAdapter.getCount() > 1);
        if (wxViewPager.canScrollHorizontally(1)) {
            lVar.a(4096);
        }
        if (wxViewPager.canScrollHorizontally(-1)) {
            lVar.a(8192);
        }
    }

    @Override // g4.c
    public boolean performAccessibilityAction(View view, int i16, Bundle bundle) throws Resources.NotFoundException {
        if (super.performAccessibilityAction(view, i16, bundle)) {
            return true;
        }
        WxViewPager wxViewPager = this.f276492e;
        if (i16 == 4096) {
            if (!wxViewPager.canScrollHorizontally(1)) {
                return false;
            }
            wxViewPager.setCurrentItem(wxViewPager.mCurItem + 1);
            return true;
        }
        if (i16 != 8192 || !wxViewPager.canScrollHorizontally(-1)) {
            return false;
        }
        wxViewPager.setCurrentItem(wxViewPager.mCurItem - 1);
        return true;
    }
}
