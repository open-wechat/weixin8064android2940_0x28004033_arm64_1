package jz3;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f284964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nz3.p f284965e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2 f284966f;

    public f2(View view, nz3.p pVar, g2 g2Var) {
        this.f284964d = view;
        this.f284965e = pVar;
        this.f284966f = g2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$updateBottomLine$$inlined$doOnPreDraw$1");
        nz3.p pVar = this.f284965e;
        if (!TextUtils.isEmpty(pVar.P0())) {
            g2 g2Var = this.f284966f;
            if (g2Var.getAddressStub() instanceof TextView) {
                View addressStub = g2Var.getAddressStub();
                kotlin.jvm.internal.o.e(addressStub, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) addressStub;
                int width = g2Var.getSubLayout().getWidth();
                if (width <= 0) {
                    g2Var.w("MicroMsg.Improve.TimelineItemMeasure", "updateBottomLine: failed");
                } else {
                    TextView publishTimeText = g2Var.getPublishTimeText();
                    int width2 = width - (publishTimeText != null ? publishTimeText.getWidth() : 0);
                    ViewGroup.LayoutParams layoutParams = g2Var.getAddressStub().getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    int i16 = width2 - (marginLayoutParams != null ? marginLayoutParams.leftMargin : 0);
                    SnsMethodCalculate.markStartTimeMs("isStar", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                    boolean z16 = pVar.h1().InTopList == 1;
                    SnsMethodCalculate.markEndTimeMs("isStar", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                    if (z16) {
                        int width3 = i16 - g2Var.getStarIconStub().getWidth();
                        ViewGroup.LayoutParams layoutParams2 = g2Var.getStarIconStub().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                        i16 = width3 - (marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0);
                    }
                    if (kotlin.jvm.internal.o.b(pVar.e1(), Boolean.TRUE)) {
                        int width4 = i16 - g2Var.getGroupImageStub().getWidth();
                        ViewGroup.LayoutParams layoutParams3 = g2Var.getGroupImageStub().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                        i16 = width4 - (marginLayoutParams3 != null ? marginLayoutParams3.leftMargin : 0);
                    }
                    if (pVar.u1()) {
                        int width5 = i16 - g2Var.getDelIconStub().getWidth();
                        ViewGroup.LayoutParams layoutParams4 = g2Var.getDelIconStub().getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                        i16 = width5 - (marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0);
                    }
                    textView.setMaxWidth(i16);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.item.ImproveTimelineItemMeasure$updateBottomLine$$inlined$doOnPreDraw$1");
    }
}
