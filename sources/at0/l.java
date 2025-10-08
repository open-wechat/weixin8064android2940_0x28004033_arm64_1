package at0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ls0.l7;
import oh5.f0;

/* loaded from: classes6.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f9069d;

    /* renamed from: e */
    public /* synthetic */ Object f9070e;

    /* renamed from: f */
    public final /* synthetic */ m f9071f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f9072g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f9071f = mVar;
        this.f9072g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f9071f, this.f9072g, continuation);
        lVar.f9070e = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9069d;
        f0 f0Var = f0.f319900a;
        di5.l lVar = this.f9072g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7 l7Var = this.f9071f.f9076g;
            if (l7Var == null) {
                m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "stopPlay: movieSessionManager is null", null);
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
                return f0Var;
            }
            this.f9069d = 1;
            obj = l7Var.q(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "stopPlay: " + zBooleanValue, null);
        Result.Companion companion2 = Result.INSTANCE;
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue))));
        return f0Var;
    }
}
