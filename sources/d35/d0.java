package d35;

import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f207834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.m f207835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(kotlin.jvm.internal.h0 h0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f207834d = h0Var;
        this.f207835e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f207834d, this.f207835e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d0 d0Var = (d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlin.jvm.internal.h0 h0Var = this.f207834d;
        View view = (View) h0Var.f292782d;
        if (view != null) {
            this.f207835e.f419622b.invoke(view);
        }
        h0Var.f292782d = null;
        return oh5.f0.f319900a;
    }
}
