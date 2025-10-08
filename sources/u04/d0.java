package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f368817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f368817d = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        d0 d0Var = new d0(this.f368817d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        return d0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$getCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        f0 f0Var = this.f368817d;
        r3 r3Var = f0Var.f368824n;
        SnsMethodCalculate.markEndTimeMs("access$getCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        if (r3Var != null) {
            r3Var.dismiss();
        }
        SnsMethodCalculate.markStartTimeMs("access$setCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        f0Var.f368824n = null;
        SnsMethodCalculate.markEndTimeMs("access$setCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$dismissCommitLoadingDialog$1");
        return f0Var2;
    }
}
