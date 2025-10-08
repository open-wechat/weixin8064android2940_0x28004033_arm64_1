package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f300046d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f300047e;

    public u5(kotlin.jvm.internal.e0 e0Var, kotlinx.coroutines.flow.k kVar) {
        this.f300046d = e0Var;
        this.f300047e = kVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        float fFloatValue = ((Number) obj).floatValue();
        this.f300046d.f292774d = fFloatValue;
        Object objEmit = this.f300047e.emit(new Float(fFloatValue), continuation);
        return objEmit == uh5.a.f373049d ? objEmit : oh5.f0.f319900a;
    }
}
