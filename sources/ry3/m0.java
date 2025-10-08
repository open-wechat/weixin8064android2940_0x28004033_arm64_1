package ry3;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes4.dex */
public class m0 implements zv3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f350741a;

    public m0(o0 o0Var) {
        this.f350741a = o0Var;
    }

    @Override // zv3.a
    public Rect a() {
        o0 o0Var = this.f350741a;
        SnsMethodCalculate.markStartTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$1");
        try {
            int width = o0Var.f350796i.getWidth();
            o0Var.f350796i.getLocationOnScreen(o0.l(o0Var));
            o0Var.f350796i.getLocalVisibleRect(o0.m(o0Var));
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            View view = o0Var.L;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            view.getLocationOnScreen(o0.n(o0Var));
            int i16 = o0.l(o0Var)[0];
            int i17 = o0.l(o0Var)[1];
            int i18 = o0.n(o0Var)[0];
            int i19 = o0.n(o0Var)[1];
            Objects.toString(o0.m(o0Var));
            int i26 = o0.n(o0Var)[1];
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            View view2 = o0Var.L;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
            o0.m(o0Var).set(0, 0, width, ((i26 + view2.getHeight()) - o0.l(o0Var)[1]) - o0.m(o0Var).top);
            Rect rectM = o0.m(o0Var);
            SnsMethodCalculate.markEndTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$1");
            return rectM;
        } catch (Throwable th6) {
            m2.e("SnsAd.SlideFullCardDetailItem", "onGetAnimDiplayRect, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$1");
            return null;
        }
    }

    @Override // zv3.a
    public Point b() {
        o0 o0Var = this.f350741a;
        SnsMethodCalculate.markStartTimeMs("onGetCoordOffset", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$1");
        try {
            if (o0Var.f350749s != null) {
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                FrameLayout frameLayout = o0Var.I;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                if (frameLayout != null) {
                    o0Var.f350749s.getLocationOnScreen(o0.o(o0Var));
                    SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                    FrameLayout frameLayout2 = o0Var.I;
                    SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                    frameLayout2.getLocationOnScreen(o0.p(o0Var));
                    int i16 = o0.o(o0Var)[0];
                    int i17 = o0.o(o0Var)[1];
                    int i18 = o0.p(o0Var)[0];
                    int i19 = o0.p(o0Var)[1];
                    SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                    Point point = o0Var.K;
                    SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                    point.x = o0.o(o0Var)[0] - o0.p(o0Var)[0];
                    SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                    SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
                    point.y = o0.o(o0Var)[1] - o0.p(o0Var)[1];
                }
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.SlideFullCardDetailItem", "onGetCoordOffset, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        Point point2 = o0Var.K;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem");
        SnsMethodCalculate.markEndTimeMs("onGetCoordOffset", "com.tencent.mm.plugin.sns.ui.detail.item.SlideFullCardDetailItem$1");
        return point2;
    }
}
