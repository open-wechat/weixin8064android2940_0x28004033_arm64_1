package u04;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f368820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f368820d = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        e0 e0Var = new e0(this.f368820d, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        return e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        Object objInvokeSuspend = ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SnsMethodCalculate.markStartTimeMs("access$getCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        f0 f0Var = this.f368820d;
        r3 r3Var = f0Var.f368824n;
        SnsMethodCalculate.markEndTimeMs("access$getCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (r3Var != null) {
            f0Var.e("showCommitLoadingDialog has dialog");
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
            return f0Var2;
        }
        SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        MMActivity mMActivityC = f0Var.c();
        SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        SnsMethodCalculate.markStartTimeMs("showCommitLoadingDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicUIHelper");
        r3 r3VarP = tw4.e1.P(mMActivityC, mMActivityC.getString(R.string.f46545yv), mMActivityC.getString(R.string.f46440vy), false, false, y04.b.f428626d);
        kotlin.jvm.internal.o.f(r3VarP, "showProgressDlg(...)");
        SnsMethodCalculate.markEndTimeMs("showCommitLoadingDialog", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicUIHelper");
        SnsMethodCalculate.markStartTimeMs("access$setCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        f0Var.f368824n = r3VarP;
        SnsMethodCalculate.markEndTimeMs("access$setCommitLoadingDialog$p", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc");
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicDialogPc$showCommitLoadingDialog$1");
        return f0Var2;
    }
}
