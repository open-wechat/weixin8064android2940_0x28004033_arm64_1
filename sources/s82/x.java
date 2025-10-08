package s82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes14.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353814d;

    /* renamed from: e */
    public final /* synthetic */ z f353815e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f353815e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f353815e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353814d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            z zVar = this.f353815e;
            if (!zVar.b()) {
                return f0.f319900a;
            }
            long jF = zVar.f353828k.f();
            long jCurrentTimeMillis = (System.currentTimeMillis() - zVar.f353824g) + zVar.f353825h;
            long jAbs = Math.abs(jCurrentTimeMillis - jF);
            m2.j(zVar.f353821d, "onPlayProgress progressMs: " + jF + " curScoreProgress: " + jCurrentTimeMillis + " offsetTime: " + jAbs, null);
            if (jAbs > 200) {
                m2.e(zVar.f353821d, "checkBgmPlayStamp curScoreProgress: " + jCurrentTimeMillis + " progressMs: " + jF + " jankOffest: " + jAbs, null);
                zVar.c(jF);
            }
            this.f353814d = 1;
        } while (j1.b(300L, this) != aVar);
        return aVar;
    }
}
