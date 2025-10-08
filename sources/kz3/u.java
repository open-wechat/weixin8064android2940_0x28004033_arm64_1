package kz3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.u1;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v f294758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(2);
        this.f294758d = vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$2");
        View view = (View) obj;
        mv5 comment = (mv5) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$2");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(comment, "comment");
        int[] iArr = new int[2];
        if (view.getTag(R.id.ohu) instanceof int[]) {
            Object tag = view.getTag(R.id.ohu);
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.IntArray");
            iArr = (int[]) tag;
        }
        v vVar = this.f294758d;
        nz3.p pVarC = vVar.c();
        kotlin.jvm.internal.o.d(pVarC);
        view.setTag(new u1(pVarC.c1(), pVarC.f1(), comment, comment.f405204d, comment.f405208h, null, 1, pVarC.getUserName(), pVarC.m1().Id));
        o55.r rVarF = vVar.f();
        SnsMethodCalculate.markStartTimeMs("access$getCommentMenuListener$p", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
        s sVar = vVar.f294761f;
        SnsMethodCalculate.markEndTimeMs("access$getCommentMenuListener$p", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick");
        rVarF.h(view, sVar, vVar.e(), iArr[0], iArr[1]);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$register$2");
        return f0Var;
    }
}
