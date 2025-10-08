package androidx.compose.ui.platform;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f6291d;

    public k5(o3 o3Var) {
        this.f6291d = o3Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        float fFloatValue = ((Number) obj).floatValue();
        ((j1.p4) this.f6291d.f6363d).setValue(Float.valueOf(fFloatValue));
        return oh5.f0.f319900a;
    }
}
