package va2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f380582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m82.h f380583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f380584f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m82.h hVar, Continuation continuation, p pVar) {
        super(2, continuation);
        this.f380583e = hVar;
        this.f380584f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f380583e, continuation, this.f380584f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f380582d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m82.a aVar2 = (m82.a) ((m82.b) this.f380583e).f303333b;
            StringBuilder sb6 = new StringBuilder("getMicMemberList fail, isShowing: ");
            p pVar = this.f380584f;
            sb6.append(pVar.f380598d.b());
            sb6.append(" error: ");
            sb6.append(aVar2);
            m2.j("FinderLiveInviteVisitorMicWidget", sb6.toString(), null);
            if (pVar.f380598d.b()) {
                o0 o0Var = p1.f293214a;
                f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                j jVar = new j(pVar, null);
                this.f380582d = 1;
                if (kotlinx.coroutines.l.g(f3Var, jVar, this) == aVar) {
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
