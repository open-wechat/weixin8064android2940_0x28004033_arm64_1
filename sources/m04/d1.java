package m04;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes9.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l1 f301703d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(l1 l1Var) {
        super(0);
        this.f301703d = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$bottomSheet$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$bottomSheet$2");
        l1 l1Var = this.f301703d;
        Activity activityC = l1Var.c();
        SnsMethodCalculate.markStartTimeMs("getHasTitle", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        SnsMethodCalculate.markEndTimeMs("getHasTitle", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(activityC, 0, l1Var.f301765b);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$bottomSheet$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$bottomSheet$2");
        return i1Var;
    }
}
