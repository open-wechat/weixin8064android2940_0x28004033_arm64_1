package tl3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f365522d;

    /* renamed from: e */
    public /* synthetic */ Object f365523e;

    /* renamed from: f */
    public final /* synthetic */ String f365524f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, Continuation continuation) {
        super(2, continuation);
        this.f365524f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h0 h0Var = new h0(this.f365524f, continuation);
        h0Var.f365523e = obj;
        return h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0107 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl3.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
