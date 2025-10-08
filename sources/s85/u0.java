package s85;

import android.os.Looper;
import com.tencent.mm.autogen.events.VoipCustomEvent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f354000d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354001e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f354002f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f354001e = str;
        this.f354002f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f354001e, this.f354002f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f354000d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.sync.d dVar = s1.f353991p;
            this.f354000d = 1;
            if (kotlinx.coroutines.sync.c.a(dVar, null, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                p0 p0VarL = s1.f353982d.l();
                p0VarL.f353959s.incrementAndGet();
                kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new r(p0VarL, null), 3, null);
                kotlinx.coroutines.sync.c.b(s1.f353991p, null, 1, null);
                VoipCustomEvent voipCustomEvent = new VoipCustomEvent();
                voipCustomEvent.f52285g.f214435a = "Voip_Init";
                voipCustomEvent.b(Looper.getMainLooper());
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f354001e);
        sb6.append(this.f354002f ? "callee" : "caller");
        m2.o("MicroMsg.VoIPMP.Launcher", "initInstance: " + s1.f353985g + ", locked " + ((kotlinx.coroutines.sync.k) s1.f353991p).a() + ",currentUsername:" + sb6.toString(), new Object[0]);
        s1 s1Var = s1.f353982d;
        this.f354000d = 2;
        if (s1.b(s1Var, this) == aVar) {
            return aVar;
        }
        p0 p0VarL2 = s1.f353982d.l();
        p0VarL2.f353959s.incrementAndGet();
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new r(p0VarL2, null), 3, null);
        kotlinx.coroutines.sync.c.b(s1.f353991p, null, 1, null);
        VoipCustomEvent voipCustomEvent2 = new VoipCustomEvent();
        voipCustomEvent2.f52285g.f214435a = "Voip_Init";
        voipCustomEvent2.b(Looper.getMainLooper());
        return oh5.f0.f319900a;
    }
}
