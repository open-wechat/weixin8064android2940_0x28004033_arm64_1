package vv3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public class k extends g {

    /* renamed from: h */
    public boolean f386969h;

    /* renamed from: i */
    public View f386970i;

    /* renamed from: j */
    public int f386971j;

    /* renamed from: k */
    public j f386972k;

    public k(int i16, int i17) {
        super(i16, i17);
        this.f386969h = true;
        this.f386971j = 0;
        is4.a.b(a3.f181960a, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0169 A[PHI: r3
  0x0169: PHI (r3v21 int) = (r3v20 int), (r3v25 int) binds: [B:116:0x00a6, B:118:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // vv3.g, vv3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r25, float r26, android.view.View r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vv3.k.b(int, float, android.view.View, int, int, int):void");
    }

    public final boolean g(int i16) {
        SnsMethodCalculate.markStartTimeMs("isLastVisibleView", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
        CardLayoutManager cardLayoutManagerE = e();
        if (cardLayoutManagerE == null) {
            SnsMethodCalculate.markEndTimeMs("isLastVisibleView", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
            return false;
        }
        boolean z16 = cardLayoutManagerE.r() + i16 == cardLayoutManagerE.s();
        SnsMethodCalculate.markEndTimeMs("isLastVisibleView", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
        return z16;
    }
}
