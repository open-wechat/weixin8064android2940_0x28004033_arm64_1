package nw3;

import com.tencent.mm.plugin.sns.cover.api.AbsSnsBackPreview;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout;
import com.tencent.mm.plugin.sns.storage.s1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ AbsSnsBackPreview f314874d;

    /* renamed from: e */
    public final /* synthetic */ s1 f314875e;

    /* renamed from: f */
    public final /* synthetic */ SnsCoverContainerLayout f314876f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AbsSnsBackPreview absSnsBackPreview, s1 s1Var, SnsCoverContainerLayout snsCoverContainerLayout, Continuation continuation) {
        super(2, continuation);
        this.f314874d = absSnsBackPreview;
        this.f314875e = s1Var;
        this.f314876f = snsCoverContainerLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        c cVar = new c(this.f314874d, this.f314875e, this.f314876f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s1 s1Var = this.f314875e;
        AbsSnsBackPreview absSnsBackPreview = this.f314874d;
        if (absSnsBackPreview != null) {
            absSnsBackPreview.loadCover(s1Var);
        }
        if (s1Var != null) {
            SnsCoverContainerLayout snsCoverContainerLayout = this.f314876f;
            ow3.a coverReporter = snsCoverContainerLayout.getCoverReporter();
            SnsMethodCalculate.markStartTimeMs("access$getSnsCoverStatus$p", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
            SnsMethodCalculate.markEndTimeMs("access$getSnsCoverStatus$p", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout");
            coverReporter.i(s1Var, !snsCoverContainerLayout.f154194h.f274830b);
            ow3.a coverReporter2 = snsCoverContainerLayout.getCoverReporter();
            String string = s1Var.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            coverReporter2.a(string);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout$updateBackView$1");
        return f0Var;
    }
}
