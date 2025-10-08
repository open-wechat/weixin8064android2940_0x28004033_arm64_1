package vv3;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.w2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g extends d {

    /* renamed from: e */
    public final int f386966e;

    /* renamed from: f */
    public final int f386967f;

    /* renamed from: g */
    public f f386968g;

    public g(int i16, int i17) {
        this.f386966e = i16;
        this.f386967f = i17;
    }

    @Override // vv3.d
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("doChildLayoutParam", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
        CardLayoutManager cardLayoutManagerE = e();
        f fVar = this.f386968g;
        if (cardLayoutManagerE == null || view == null || view.getTag(R.id.n32) != null) {
            SnsMethodCalculate.markEndTimeMs("doChildLayoutParam", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || fVar == null) {
            SnsMethodCalculate.markEndTimeMs("doChildLayoutParam", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
            return;
        }
        layoutParams.width = fVar.f386964a;
        layoutParams.height = fVar.f386965b;
        view.setLayoutParams(layoutParams);
        view.setTag(R.id.n32, Boolean.TRUE);
        SnsMethodCalculate.markEndTimeMs("doChildLayoutParam", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x003d  */
    @Override // vv3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r9, float r10, android.view.View r11, int r12, int r13, int r14) {
        /*
            r8 = this;
            java.lang.String r14 = "doLayoutAndAnimation"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r14, r0)
            com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager r1 = r8.e()
            if (r1 == 0) goto L9f
            int r2 = r8.f386958b
            if (r2 <= 0) goto L9f
            int r2 = r8.f386957a
            if (r2 > 0) goto L17
            goto L9f
        L17:
            r2 = 0
            if (r12 != 0) goto L2d
            int r3 = r8.f(r9)
            int r9 = r8.f386957a
            int r5 = r3 + r9
            int r9 = r8.f386958b
            int r6 = r9 + 0
            r4 = 0
            r2 = r11
            r1.layoutDecorated(r2, r3, r4, r5, r6)
            goto L9b
        L2d:
            java.lang.String r9 = "canRelayoutNotFirstView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            if (r13 == 0) goto L3d
            r8.d()
            r3 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 < 0) goto L3e
        L3d:
            r2 = 1
        L3e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            if (r2 == 0) goto L9b
            java.lang.String r9 = "getAfterVisibleViewStartOffset"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            int r2 = r8.f386966e
            float r2 = (float) r2
            java.lang.String r3 = "computeOffsetFactor"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r0)
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 1073741824(0x40000000, float:2.0)
            if (r13 != 0) goto L5c
            float r6 = (float) r12
            float r6 = r6 - r10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r0)
            goto L64
        L5c:
            float r6 = (float) r12
            float r7 = r10 * r5
            float r6 = r6 - r7
            float r6 = r6 + r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r0)
        L64:
            float r2 = r2 * r6
            int r6 = java.lang.Math.round(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            java.lang.String r9 = "getAfterVisibleViewTopOffset"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            int r2 = r8.f386967f
            float r2 = (float) r2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r0)
            if (r13 != 0) goto L7f
            float r12 = (float) r12
            float r12 = r12 - r10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r0)
            goto L86
        L7f:
            float r12 = (float) r12
            float r10 = r10 * r5
            float r12 = r12 - r10
            float r12 = r12 + r4
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r0)
        L86:
            float r2 = r2 * r12
            int r4 = java.lang.Math.round(r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            int r9 = r8.f386957a
            int r5 = r6 + r9
            int r9 = r8.f386958b
            int r9 = r9 + r4
            r2 = r11
            r3 = r6
            r6 = r9
            r1.layoutDecorated(r2, r3, r4, r5, r6)
        L9b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r14, r0)
            return
        L9f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vv3.g.b(int, float, android.view.View, int, int, int):void");
    }

    @Override // vv3.d
    public boolean c(w2 w2Var, e3 e3Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doMeasure", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
        CardLayoutManager cardLayoutManagerE = e();
        if (cardLayoutManagerE == null) {
            SnsMethodCalculate.markEndTimeMs("doMeasure", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
            return false;
        }
        int size = View.MeasureSpec.getSize(i16);
        if (this.f386968g == null) {
            this.f386968g = new f();
        }
        f fVar = this.f386968g;
        int i18 = size - (this.f386966e * 2);
        fVar.f386964a = i18;
        int i19 = (int) ((i18 * 0.75f) + 0.5f);
        fVar.f386965b = i19;
        cardLayoutManagerE.setMeasuredDimension(size, i19);
        SnsMethodCalculate.markEndTimeMs("doMeasure", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
        return true;
    }

    @Override // vv3.d
    public float d() {
        SnsMethodCalculate.markStartTimeMs("getFixedScrollPercentExtent", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
        SnsMethodCalculate.markEndTimeMs("getFixedScrollPercentExtent", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
        return 0.5f;
    }

    public int f(int i16) {
        SnsMethodCalculate.markStartTimeMs("getFirstVisibleViewStartOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
        int i17 = this.f386957a;
        if (i17 == 0 || this.f386958b == 0) {
            SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewStartOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
            return 0;
        }
        if (i16 >= 0) {
            int i18 = (-i16) % i17;
            SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewStartOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
            return i18;
        }
        if (i16 % i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewStartOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
            return 0;
        }
        int i19 = ((-i16) % i17) - i17;
        SnsMethodCalculate.markEndTimeMs("getFirstVisibleViewStartOffset", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.DefaultCardLayoutHelper");
        return i19;
    }
}
