package rz3;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.sns.model.k5;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.q1;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInteractionLayout f351214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ImproveInteractionLayout improveInteractionLayout) {
        super(0);
        this.f351214d = improveInteractionLayout;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$callback$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$callback$2");
        Context context = this.f351214d.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        q1 q1Var = new q1((Activity) context, 0, new k5(2));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$callback$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveInteractionLayout$callback$2");
        return q1Var;
    }
}
