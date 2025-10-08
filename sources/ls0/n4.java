package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f299857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f299858e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f299859f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(boolean z16, boolean z17, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f299857d = z16;
        this.f299858e = z17;
        this.f299859f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n4(this.f299857d, this.f299858e, this.f299859f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n4 n4Var = (n4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int size;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "initSdk - state: " + g5.f299617d, null);
        ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
        if (ps0.o.f330478a.c() && this.f299857d && (g5.f299617d == x2.f300152e || g5.f299617d == x2.f300153f)) {
            synchronized (ss0.m.f358584a) {
                size = ss0.m.f358585b.size();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "initSdk: background export task size:" + size + ", coreUsageCount:" + g5.f299633t + ", state:" + g5.f299617d, null);
            g5 g5Var = g5.f299614a;
            if (g5Var.t() && size > 0 && size == g5.f299633t) {
                g5Var.v();
            }
        }
        int iOrdinal = g5.f299617d.ordinal();
        if (iOrdinal == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "initSdk - start init", null);
            g5.f299614a.l(this.f299858e, this.f299859f, this.f299857d);
        } else if (iOrdinal == 1) {
            g5.d(g5.f299614a);
            di5.a aVar2 = this.f299859f;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (iOrdinal == 2) {
            boolean z16 = g5.f299620g;
            boolean z17 = this.f299858e;
            if (z16 != z17) {
                g5 g5Var2 = g5.f299614a;
                if (z17) {
                    zs0.c.f447278h.b();
                } else {
                    zs0.c.f447277g.b();
                }
            }
            di5.a aVar3 = this.f299859f;
            if (aVar3 != null) {
                aVar3.invoke();
            }
        } else if (iOrdinal == 3) {
            g5 g5Var3 = g5.f299614a;
            g5.d(g5Var3);
            if (g5.f299617d == x2.f300151d) {
                g5Var3.l(this.f299858e, this.f299859f, true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasManager", "Unexpected state: " + g5.f299617d + " after TEARDOWNING", null);
                di5.a aVar4 = this.f299859f;
                if (aVar4 != null) {
                    aVar4.invoke();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
