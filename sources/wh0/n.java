package wh0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes8.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391967d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f391968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f391968e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f391968e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391967d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m mVar = new m(this.f391968e, null);
            this.f391967d = 1;
            if (y3.c(300L, mVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        p.a(this.f391968e);
        m2.j("MicroMsg.MMXp2pWrapper", "xp2p Wrapper startP2pService wait end " + this.f391968e.f391992v, null);
        return f0.f319900a;
    }
}
