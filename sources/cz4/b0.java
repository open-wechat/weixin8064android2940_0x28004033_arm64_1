package cz4;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f207071d;

    /* renamed from: e */
    public /* synthetic */ Object f207072e;

    /* renamed from: f */
    public final /* synthetic */ h0 f207073f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f207073f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b0 b0Var = new b0(this.f207073f, continuation);
        b0Var.f207072e = obj;
        return b0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0138 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0142  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
