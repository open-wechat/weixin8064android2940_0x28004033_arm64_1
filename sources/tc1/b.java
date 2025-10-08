package tc1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f363486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f363487e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, Continuation continuation) {
        super(2, continuation);
        this.f363487e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f363487e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f363486d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                n0 n0Var = n0.f363535a;
                String str = this.f363487e;
                this.f363486d = 1;
                if (n0Var.a(str, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrandUserInfoRevokePage", "start, getUsageInfo fail since " + e16, null);
        }
        return oh5.f0.f319900a;
    }
}
