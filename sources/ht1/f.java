package ht1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.v3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f264765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f264766e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f264767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Long l16, Continuation continuation) {
        super(2, continuation);
        this.f264766e = gVar;
        this.f264767f = l16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f264766e, this.f264767f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String emoticon_prize;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264765d;
        g gVar = this.f264766e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = new e(this.f264767f, null);
                this.f264765d = 1;
                obj = y3.b(10000L, eVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            pp.j jVar = (pp.j) obj;
            gVar.f264771d = jVar.f329306f * 1000;
            m2.j("MicroMsg.EggMiniAppHelper", "checkShowEgg: " + jVar.f329304d + ", " + jVar.f329307g + ", " + jVar.f329306f, null);
            if (jVar.f329304d && (emoticon_prize = jVar.f329307g) != null) {
                gVar.f264773f = emoticon_prize;
                p pVar = gVar.f264772e;
                if (pVar != null) {
                    Boolean bool = Boolean.TRUE;
                    o.f(emoticon_prize, "emoticon_prize");
                    pVar.invoke(bool, emoticon_prize);
                }
            }
        } catch (a e16) {
            gVar.getClass();
            m2.s("MicroMsg.EggMiniAppHelper", "Cgi error: " + e16.getMessage(), null);
        } catch (v3 unused) {
            gVar.getClass();
            m2.s("MicroMsg.EggMiniAppHelper", "Cgi Timeout: ", null);
        }
        return f0.f319900a;
    }
}
