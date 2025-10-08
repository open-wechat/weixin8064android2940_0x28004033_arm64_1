package k04;

import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class u implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public int f285497d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f285498e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f285499f;

    /* renamed from: g, reason: collision with root package name */
    public int f285500g;

    /* renamed from: h, reason: collision with root package name */
    public int f285501h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ DynamicGridView f285502i;

    public u(DynamicGridView dynamicGridView) {
        this.f285502i = dynamicGridView;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        Boolean bool;
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$10", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        this.f285499f = i16;
        this.f285500g = i17;
        int i19 = this.f285497d;
        if (i19 == -1) {
            i19 = i16;
        }
        this.f285497d = i19;
        int i26 = this.f285498e;
        if (i26 == -1) {
            i26 = i17;
        }
        this.f285498e = i26;
        SnsMethodCalculate.markStartTimeMs("checkAndHandleFirstVisibleCellChange", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
        int i27 = this.f285499f;
        int i28 = this.f285497d;
        DynamicGridView dynamicGridView = this.f285502i;
        if (i27 != i28) {
            int i29 = DynamicGridView.f160271x0;
            SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            boolean z16 = dynamicGridView.f160290w;
            SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            if (z16 && DynamicGridView.b(dynamicGridView) != -1) {
                long jB = DynamicGridView.b(dynamicGridView);
                SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                dynamicGridView.B(jB);
                SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                dynamicGridView.p();
                SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkAndHandleFirstVisibleCellChange", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
        SnsMethodCalculate.markStartTimeMs("checkAndHandleLastVisibleCellChange", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
        if (this.f285499f + this.f285500g != this.f285497d + this.f285498e) {
            int i36 = DynamicGridView.f160271x0;
            SnsMethodCalculate.markStartTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            boolean z17 = dynamicGridView.f160290w;
            SnsMethodCalculate.markEndTimeMs("access$2300", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            if (z17 && DynamicGridView.b(dynamicGridView) != -1) {
                long jB2 = DynamicGridView.b(dynamicGridView);
                SnsMethodCalculate.markStartTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                dynamicGridView.B(jB2);
                SnsMethodCalculate.markEndTimeMs("access$2800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                SnsMethodCalculate.markStartTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                dynamicGridView.p();
                SnsMethodCalculate.markEndTimeMs("access$2900", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkAndHandleLastVisibleCellChange", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
        this.f285497d = this.f285499f;
        this.f285498e = this.f285500g;
        int i37 = DynamicGridView.f160271x0;
        SnsMethodCalculate.markStartTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.s();
        SnsMethodCalculate.markEndTimeMs("access$1700", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markStartTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        boolean z18 = dynamicGridView.E;
        SnsMethodCalculate.markEndTimeMs("access$1800", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        if (z18) {
            SnsMethodCalculate.markStartTimeMs("updateWobbleState", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
            for (int i38 = 0; i38 < i17; i38++) {
                View childAt = dynamicGridView.getChildAt(i38);
                if (childAt != null) {
                    if (DynamicGridView.b(dynamicGridView) != -1 && (bool = Boolean.TRUE) != childAt.getTag(R.id.cxa)) {
                        if (i38 % 2 == 0) {
                            SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                            dynamicGridView.i(childAt);
                            SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                        } else {
                            SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                            dynamicGridView.j(childAt);
                            SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                        }
                        childAt.setTag(R.id.cxa, bool);
                    } else if (DynamicGridView.b(dynamicGridView) == -1 && childAt.getRotation() != 0.0f) {
                        childAt.setRotation(0.0f);
                        childAt.setTag(R.id.cxa, Boolean.FALSE);
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("updateWobbleState", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
        }
        if (DynamicGridView.d(dynamicGridView) != null) {
            DynamicGridView.d(dynamicGridView).onScroll(absListView, i16, i17, i18);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$10", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0070  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(android.widget.AbsListView r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "onScrollStateChanged"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$10"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$10"
            java.lang.String r3 = "android/widget/AbsListView$OnScrollListener"
            java.lang.String r4 = "onScrollStateChanged"
            java.lang.String r5 = "(Landroid/widget/AbsListView;I)V"
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.add(r9)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r6.add(r7)
            java.lang.Object[] r7 = r6.toArray()
            r6.clear()
            r6 = r8
            ie0.a.b(r2, r3, r4, r5, r6, r7)
            r8.f285501h = r10
            int r2 = com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView.f160271x0
            java.lang.String r2 = "access$2202"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView r4 = r8.f285502i
            r4.getClass()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            java.lang.String r2 = "isScrollCompleted"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            int r5 = r8.f285500g
            if (r5 <= 0) goto L78
            int r5 = r8.f285501h
            if (r5 != 0) goto L78
            java.lang.String r5 = "access$2300"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            boolean r6 = r4.f160290w
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            if (r6 == 0) goto L70
            java.lang.String r5 = "access$2400"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            boolean r6 = r4.f160292y
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            if (r6 == 0) goto L70
            java.lang.String r5 = "access$2500"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            r4.q()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
            goto L78
        L70:
            java.lang.String r5 = "access$2600"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r3)
        L78:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            android.widget.AbsListView$OnScrollListener r2 = com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView.d(r4)
            if (r2 == 0) goto L88
            android.widget.AbsListView$OnScrollListener r2 = com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView.d(r4)
            r2.onScrollStateChanged(r9, r10)
        L88:
            java.lang.String r9 = "(Landroid/widget/AbsListView;I)V"
            java.lang.String r10 = "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$10"
            java.lang.String r2 = "android/widget/AbsListView$OnScrollListener"
            ie0.a.h(r8, r10, r2, r0, r9)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k04.u.onScrollStateChanged(android.widget.AbsListView, int):void");
    }
}
