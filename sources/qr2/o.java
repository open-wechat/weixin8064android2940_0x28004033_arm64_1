package qr2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f339347d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f339348e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f339349f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f339350g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(di5.l lVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f339349f = lVar;
        this.f339350g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f339349f, this.f339350g, continuation);
        oVar.f339348e = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339347d;
        di5.l lVar = this.f339349f;
        String str = this.f339350g;
        boolean z16 = true;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                x0 x0Var = (x0) this.f339348e;
                this.f339347d = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                kotlinx.coroutines.l.d(x0Var, null, null, new tl3.r(nVar, null), 3, null);
                obj = nVar.a();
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
            Result.Companion companion = Result.INSTANCE;
            if (!zBooleanValue) {
                z16 = false;
            }
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.valueOf(z16))));
            m2.j("MicroMsg.FlutterVoipPlugin", "setRingtoneSelf rsp: " + str, null);
        } catch (Exception e16) {
            m2.j("MicroMsg.FlutterVoipPlugin", "setRingtoneSelf error: " + str + ' ' + e16.getMessage(), null);
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
        }
        return f0.f319900a;
    }
}
