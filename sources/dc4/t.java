package dc4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;

/* loaded from: classes13.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f210081e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f210082f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Long f210083g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f210084h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(long j16, long j17, Long l16, u uVar, Continuation continuation) {
        super(2, continuation);
        this.f210081e = j16;
        this.f210082f = j17;
        this.f210083g = l16;
        this.f210084h = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f210081e, this.f210082f, this.f210083g, this.f210084h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList<l65.j> arrayList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210080d;
        u uVar = this.f210084h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("updateTrackDuration startMs:");
            long j16 = this.f210081e;
            sb6.append(j16);
            sb6.append(" endMs:");
            long j17 = this.f210082f;
            sb6.append(j17);
            m2.j("MicroMsg.TimelineEditorCorePlugin", sb6.toString(), null);
            Long l16 = this.f210083g;
            if (l16 != null) {
                l16.longValue();
                l65.w wVar = uVar.f210088h;
                if (wVar != null && (arrayList = wVar.f296265l) != null) {
                    for (l65.j jVar : arrayList) {
                        long j18 = jVar.f296188c;
                        if (l16 != null && j18 == l16.longValue()) {
                            jVar.e(j16);
                            jVar.d(j17);
                            uVar.A(uVar.f210087g.u(kv4.a.c(jVar)));
                        }
                    }
                }
            }
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            s sVar = new s(uVar, null);
            this.f210080d = 1;
            if (kotlinx.coroutines.l.g(f3Var, sVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return uVar.f210088h;
    }
}
