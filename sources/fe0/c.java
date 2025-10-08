package fe0;

import com.tencent.mm.autogen.events.WebViewExWindowCloseEvent;
import com.tencent.mm.ui.widget.dialog.r3;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class c extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewExWindowCloseEvent f227975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r3 f227976e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(WebViewExWindowCloseEvent webViewExWindowCloseEvent, r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f227975d = webViewExWindowCloseEvent;
        this.f227976e = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f227975d, this.f227976e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i.f227985a.a(this.f227975d);
        this.f227976e.hide();
        return f0.f319900a;
    }
}
