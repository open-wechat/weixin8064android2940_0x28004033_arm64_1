package mc4;

import com.tencent.mm.autogen.mmdata.rpt.SnsFakeVideoLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import di5.p;
import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.g0;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f303854d;

    /* renamed from: e, reason: collision with root package name */
    public int f303855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f303856f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f303857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f303858h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ VideoCompositionPlayView f303859i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16, boolean z16, int i17, VideoCompositionPlayView videoCompositionPlayView, Continuation continuation) {
        super(2, continuation);
        this.f303856f = i16;
        this.f303857g = z16;
        this.f303858h = i17;
        this.f303859i = videoCompositionPlayView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f303856f, this.f303857g, this.f303858h, this.f303859i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        g0 g0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f303855e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("playFakeVideo >> snsLocalId: ");
            int i17 = this.f303856f;
            sb6.append(i17);
            sb6.append(", isMute: ");
            sb6.append(this.f303857g);
            sb6.append(", snsCreateTime: ");
            int i18 = this.f303858h;
            sb6.append(i18);
            m2.j("MicroMsg.SnsFakeVideoPlayManager", sb6.toString(), null);
            p0 p0VarC = rc4.e.f344350a.c(i17, i18);
            if ((p0VarC != null ? p0VarC.field_composition_info : null) == null) {
                m2.j("MicroMsg.FakeVideoTecReporter", "FakeVideoTecReporter >> isSuccess: false, action: 1", null);
                SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
                snsFakeVideoLogStruct.f57633d = 1;
                snsFakeVideoLogStruct.f57642m = 2;
                snsFakeVideoLogStruct.k();
                m2.j("MicroMsg.SnsFakeVideoPlayManager", "playFakeVideoBySnsLocalId >> snsLocalId: " + i17 + " no in db", null);
                return new Long(-1L);
            }
            g0 g0Var2 = new g0();
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            b bVar = new b(g0Var2, p0VarC, this.f303859i, this.f303857g, null);
            this.f303854d = g0Var2;
            this.f303855e = 1;
            if (kotlinx.coroutines.l.g(f3Var, bVar, this) == aVar) {
                return aVar;
            }
            g0Var = g0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g0Var = (g0) this.f303854d;
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.SnsFakeVideoPlayManager", "playFakeVideoBySnsLocalId >> id = " + g0Var.f292780d, null);
        return new Long(g0Var.f292780d);
    }
}
