package cz4;

import com.tencent.mm.storage.v7;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f207092d;

    /* renamed from: e */
    public /* synthetic */ Object f207093e;

    /* renamed from: f */
    public final /* synthetic */ h0 f207094f;

    /* renamed from: g */
    public final /* synthetic */ String f207095g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f207094f = h0Var;
        this.f207095g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e0 e0Var = new e0(this.f207094f, this.f207095g, continuation);
        e0Var.f207093e = obj;
        return e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207092d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f207093e;
            v55.j0 j0Var = v55.j0.f378925a;
            if (!j0Var.a() || !j0Var.b()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryDataModel", "checkInitDB >> entrance is close", null);
            } else if (yo.o.f438025c == null) {
                yo.o.f438025c = new yo.n();
                v7.f183842a.a();
            }
            h0 h0Var = this.f207094f;
            az4.d dVar = h0Var.f207133w;
            String currentRoomId = h0Var.f207117d;
            yo.c queryType = h0Var.f207132v;
            dVar.getClass();
            String queryText = this.f207095g;
            kotlin.jvm.internal.o.g(queryText, "queryText");
            kotlin.jvm.internal.o.g(currentRoomId, "currentRoomId");
            kotlin.jvm.internal.o.g(queryType, "queryType");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadMoreImageDataModel", "getLoadMoreDataFlow >> " + queryText + ", " + currentRoomId + ", " + queryType, null);
            dVar.f10494a = kotlinx.coroutines.flow.q2.b(0, 0, null, 7, null);
            dVar.f10496c = kotlinx.coroutines.l.d(dVar.f10495b, kotlinx.coroutines.p1.f293216c, null, new az4.c(queryText, dVar, currentRoomId, queryType, null), 2, null);
            kotlinx.coroutines.flow.h2 h2Var = dVar.f10494a;
            kotlin.jvm.internal.o.d(h2Var);
            d0 d0Var = new d0(h0Var, x0Var);
            this.f207092d = 1;
            if (h2Var.a(d0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
