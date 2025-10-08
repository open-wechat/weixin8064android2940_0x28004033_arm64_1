package va2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import wq4.m21;

/* loaded from: classes3.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f380585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f380586e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f380587f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m82.h hVar, Continuation continuation, p pVar) {
        super(2, continuation);
        this.f380586e = hVar;
        this.f380587f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f380586e, continuation, this.f380587f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f380585d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m21 m21Var = (m21) ((m82.i) this.f380586e).f303345b;
            StringBuilder sb6 = new StringBuilder("getMicMemberList success, isShowing: ");
            p pVar = this.f380587f;
            sb6.append(pVar.f380598d.b());
            m2.j("FinderLiveInviteVisitorMicWidget", sb6.toString(), null);
            if (pVar.f380598d.b()) {
                o0 o0Var = p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                i iVar = new i(pVar, m21Var, null);
                this.f380585d = 1;
                if (kotlinx.coroutines.l.g(f3Var, iVar, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
