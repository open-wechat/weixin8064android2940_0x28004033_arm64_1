package ht1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.v3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f264775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f264776e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f264776e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f264776e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        p pVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264775d;
        j jVar = this.f264776e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                h hVar = new h(null);
                this.f264775d = 1;
                obj = y3.b(10000L, hVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            pp.j jVar2 = (pp.j) obj;
            jVar.f264780d = jVar2.f329306f * 1000;
            m2.j("MicroMsg.EggRedEnvelopeHelper", "checkShowEgg: " + jVar2.f329304d + ", " + jVar2.f329305e + ", " + jVar2.f329306f, null);
            if (jVar2.f329304d && (str = jVar2.f329305e) != null && (pVar = jVar.f264781e) != null) {
                pVar.invoke(Boolean.TRUE, str);
            }
        } catch (a e16) {
            jVar.getClass();
            m2.s("MicroMsg.EggRedEnvelopeHelper", "Cgi error: " + e16.getMessage(), null);
        } catch (v3 unused) {
            jVar.getClass();
            m2.s("MicroMsg.EggRedEnvelopeHelper", "Cgi Timeout: ", null);
        }
        return f0.f319900a;
    }
}
