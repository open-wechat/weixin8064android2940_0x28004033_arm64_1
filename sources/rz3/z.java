package rz3;

import android.text.Layout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInteractionLayout f351225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nz3.p f351226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f351227f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f351228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ImproveInteractionLayout improveInteractionLayout, nz3.p pVar, boolean z16, int i16) {
        super(2);
        this.f351225d = improveInteractionLayout;
        this.f351226e = pVar;
        this.f351227f = z16;
        this.f351228g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$textMeasureLayoutBuilder$1");
        TextView tv5 = (TextView) obj;
        int iIntValue = ((Number) obj2).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$textMeasureLayoutBuilder$1");
        kotlin.jvm.internal.o.g(tv5, "tv");
        Layout layoutE = qz3.y.f341259a.e(tv5, this.f351225d.j(this.f351226e, this.f351227f, this.f351228g), iIntValue);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$textMeasureLayoutBuilder$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$setupSingleCommentLayout$textMeasureLayoutBuilder$1");
        return layoutE;
    }
}
