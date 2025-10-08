package u0;

import j1.u2;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f368598d;

    public j(u2 u2Var) {
        this.f368598d = u2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        this.f368598d.setValue(Boolean.valueOf(((Boolean) obj).booleanValue()));
        return oh5.f0.f319900a;
    }
}
