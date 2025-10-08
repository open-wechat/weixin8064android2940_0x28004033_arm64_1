package a95;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f1807d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ int f1808e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f1809f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a1 f1810g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(a1 a1Var, Continuation continuation) {
        super(3, continuation);
        this.f1810g = a1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        a0 a0Var = new a0(this.f1810g, (Continuation) obj3);
        a0Var.f1808e = iIntValue;
        a0Var.f1809f = (di5.l) obj2;
        return a0Var.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1807d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = this.f1808e;
            di5.l lVar = (di5.l) this.f1809f;
            int i18 = i17 | 268435456;
            m2.j("MicroMsg.MVR.VoIPMPRenderLogic", "get decoder surfaceTexture for " + i17 + ", " + i18, null);
            a1 a1Var = this.f1810g;
            StringBuilder sb6 = new StringBuilder("hw_decoder_");
            sb6.append(i17);
            String string = sb6.toString();
            a1 a1Var2 = this.f1810g;
            h95.e eVar = (h95.e) a1Var2.f1814d.f236926i.getValue();
            z zVar = new z(lVar, a1Var2, i17);
            this.f1807d = 1;
            obj = a1Var.f(string, i18, eVar, zVar, this);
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
