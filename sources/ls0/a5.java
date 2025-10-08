package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f299429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(String str, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f299428d = str;
        this.f299429e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a5(this.f299428d, this.f299429e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", this.f299428d + " - state: " + g5.f299617d, null);
        int iOrdinal = g5.f299617d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                g5.d(g5.f299614a);
                if (g5.f299617d == x2.f300153f) {
                    return kotlinx.coroutines.l.f(null, new y4(this.f299429e, null), 1, null);
                }
                return null;
            }
            if (iOrdinal == 2) {
                return kotlinx.coroutines.l.f(null, new z4(this.f299429e, null), 1, null);
            }
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasManager", this.f299428d + " - invalid state: " + g5.f299617d, null);
        return null;
    }
}
