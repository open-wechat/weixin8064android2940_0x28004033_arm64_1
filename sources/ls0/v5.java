package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f300078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f300079e;

    public v5(kotlin.jvm.internal.e0 e0Var, kotlinx.coroutines.flow.k kVar) {
        this.f300078d = e0Var;
        this.f300079e = kVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        float fFloatValue = ((Number) obj).floatValue();
        float f16 = this.f300078d.f292774d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (fFloatValue <= f16) {
            return f0Var;
        }
        Object objEmit = this.f300079e.emit(new Float(fFloatValue), continuation);
        return objEmit == uh5.a.f373049d ? objEmit : f0Var;
    }
}
