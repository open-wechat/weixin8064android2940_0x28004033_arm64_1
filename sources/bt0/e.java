package bt0;

import com.tencent.mm.mj_template.test.TemplateTestUI;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TemplateTestUI f17757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f17758e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TemplateTestUI templateTestUI, Throwable th6, Continuation continuation) {
        super(2, continuation);
        this.f17757d = templateTestUI;
        this.f17758e = th6;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f17757d, this.f17758e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = TemplateTestUI.f66249f;
        this.f17757d.K6().append("generate error " + this.f17758e.getMessage() + '\n');
        return f0.f319900a;
    }
}
