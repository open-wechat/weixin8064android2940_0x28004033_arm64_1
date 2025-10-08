package jr2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes14.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public long f283190d;

    /* renamed from: e */
    public int f283191e;

    /* renamed from: f */
    public /* synthetic */ Object f283192f;

    /* renamed from: g */
    public final /* synthetic */ r0 f283193g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f283193g = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m0 m0Var = new m0(this.f283193g, continuation);
        m0Var.f283192f = obj;
        return m0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x011d  */
    /* JADX WARN: Type inference failed for: r2v11, types: [dm.l, dm.n] */
    /* JADX WARN: Type inference failed for: r2v15, types: [dm.l] */
    /* JADX WARN: Type inference failed for: r8v1, types: [dm.l, dm.n] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r39) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr2.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
