package u75;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370860d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370861e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(String str, Continuation continuation) {
        super(2, continuation);
        this.f370861e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b6(this.f370861e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370860d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f370860d = 1;
            if (kotlinx.coroutines.j1.b(300L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String strFa = ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).fa();
        String toUser = this.f370861e;
        if (!kotlin.jvm.internal.o.b(strFa, toUser)) {
            t2 t2Var = t2.f371180d;
            kotlin.jvm.internal.o.g(toUser, "toUser");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ILinkVoIPLauncher", "showFinishCallFloatCard() called with: toUser = ".concat(toUser), null);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            t2.f371183g.z(context, toUser);
        }
        return oh5.f0.f319900a;
    }
}
