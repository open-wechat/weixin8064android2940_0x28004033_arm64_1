package pl3;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t3 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.i2 f328313d;

    public t3(kotlinx.coroutines.flow.i2 i2Var) {
        this.f328313d = i2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        com.tencent.mm.sdk.platformtools.m2.j("RepairerUicStateDemo", String.valueOf((String) obj), null);
        com.tencent.mm.sdk.platformtools.m2.j("RepairerUicStateDemo", String.valueOf(((kotlinx.coroutines.flow.g3) this.f328313d).getValue()), null);
        return oh5.f0.f319900a;
    }
}
