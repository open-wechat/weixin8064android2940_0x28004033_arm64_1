package su3;

import android.graphics.Point;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b implements zv3.a {

    /* renamed from: a */
    public final /* synthetic */ e f359049a;

    public b(e eVar) {
        this.f359049a = eVar;
    }

    @Override // zv3.a
    public Rect a() {
        e eVar = this.f359049a;
        SnsMethodCalculate.markStartTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem$2");
        try {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            d dVar = eVar.f359087t;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            Rect rect = eVar.F;
            int width = dVar.f159397v0.getWidth();
            int[] iArr = new int[2];
            dVar.f159397v0.getLocationOnScreen(iArr);
            int[] iArr2 = new int[2];
            if (dVar.K0 == null) {
                dVar.K0 = dVar.f159397v0.findViewById(R.id.afc);
            }
            dVar.K0.getLocationOnScreen(iArr2);
            int height = (iArr2[1] + dVar.K0.getHeight()) - iArr[1];
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            rect.set(0, 0, width, height);
            StringBuilder sb6 = new StringBuilder("onGetAnimDiplayRect, locRoot=");
            sb6.append(iArr[0]);
            sb6.append(", ");
            sb6.append(iArr[1]);
            sb6.append(", locComment=");
            sb6.append(iArr2[0]);
            sb6.append(", ");
            sb6.append(iArr2[1]);
            sb6.append(", ret=");
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            sb6.append(rect);
            m2.j("SnsAd.AdSlideFullCardTimeLineItem", sb6.toString(), null);
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            SnsMethodCalculate.markEndTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem$2");
            return rect;
        } catch (Throwable th6) {
            m2.e("SnsAd.AdSlideFullCardTimeLineItem", "onGetAnimDiplayRect, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem$2");
            return null;
        }
    }

    @Override // zv3.a
    public Point b() {
        e eVar = this.f359049a;
        SnsMethodCalculate.markStartTimeMs("onGetCoordOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem$2");
        try {
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            d dVar = eVar.f359087t;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
            if (dVar.I0 != null) {
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                FrameLayout frameLayout = eVar.E;
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                if (frameLayout != null) {
                    int[] iArr = new int[2];
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    d dVar2 = eVar.f359087t;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    dVar2.I0.getLocationOnScreen(iArr);
                    int[] iArr2 = new int[2];
                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    FrameLayout frameLayout2 = eVar.E;
                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    frameLayout2.getLocationOnScreen(iArr2);
                    m2.j("SnsAd.AdSlideFullCardTimeLineItem", "onGetCoordOffset, contentLoc=" + iArr[0] + ", " + iArr[1] + ", animLoc=" + iArr2[0] + ", " + iArr2[1], null);
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    Point point = eVar.G;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    point.x = iArr[0] - iArr2[0];
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
                    point.y = iArr[1] - iArr2[1];
                }
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.AdSlideFullCardTimeLineItem", "onGetCoordOffset, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        Point point2 = eVar.G;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("onGetCoordOffset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideFullCardTimeLineItem$2");
        return point2;
    }
}
