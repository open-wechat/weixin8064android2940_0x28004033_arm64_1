package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f299910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f299911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f299910d = z16;
        this.f299911e = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p4(this.f299910d, this.f299911e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int iOrdinal = g5.f299617d.ordinal();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (iOrdinal == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "release - already uninitialized", null);
            g5 g5Var = g5.f299614a;
            return f0Var;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                g5.b(g5.f299614a, this.f299910d, this.f299911e);
            } else if (iOrdinal == 3) {
                g5.d(g5.f299614a);
                if (g5.f299617d != x2.f300151d) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasManager", "Unexpected state: " + g5.f299617d + " after TEARDOWNING", null);
                }
            }
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "release - wait for INITIALIZED", null);
        g5 g5Var2 = g5.f299614a;
        g5.d(g5Var2);
        if (g5.f299617d != x2.f300153f) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasManager", "Unexpected state: " + g5.f299617d + " after INITIALIZING", null);
            g5.b(g5Var2, this.f299910d, this.f299911e);
        }
        return f0Var;
    }
}
