package b1;

import j1.u2;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f10817d;

    public u(u2 u2Var) {
        this.f10817d = u2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        this.f10817d.setValue((ji5.k) obj);
        return oh5.f0.f319900a;
    }
}
