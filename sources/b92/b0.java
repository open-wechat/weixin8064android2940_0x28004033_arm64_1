package b92;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f13224d;

    public b0(k0 k0Var) {
        this.f13224d = k0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ae2.y yVar = (ae2.y) obj;
        a aVar = this.f13224d.f13309n;
        if (aVar != null) {
            aVar.d(yVar.f2695a);
        }
        return oh5.f0.f319900a;
    }
}
