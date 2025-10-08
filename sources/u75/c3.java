package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c3 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f370875d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ int f370876e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f370877f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c4 f370878g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(c4 c4Var, Continuation continuation) {
        super(3, continuation);
        this.f370878g = c4Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        c3 c3Var = new c3(this.f370878g, (Continuation) obj3);
        c3Var.f370876e = iIntValue;
        c3Var.f370877f = (di5.l) obj2;
        return c3Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370875d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = this.f370876e;
            di5.l lVar = (di5.l) this.f370877f;
            int i18 = i17 | 268435456;
            n85.c.f309425a.i("MicroMsg.MVR.ILinkVoIPRenderLogic", "get decoder surfaceTexture for " + i17 + ", " + i18, new Object[0]);
            c4 c4Var = this.f370878g;
            StringBuilder sb6 = new StringBuilder("hw_decoder_");
            sb6.append(i17);
            String string = sb6.toString();
            c4 c4Var2 = this.f370878g;
            e85.e eVar = (e85.e) c4Var2.f370882d.f209100i.getValue();
            b3 b3Var = new b3(lVar, c4Var2, i17);
            this.f370875d = 1;
            obj = c4Var.f(string, i18, eVar, b3Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
