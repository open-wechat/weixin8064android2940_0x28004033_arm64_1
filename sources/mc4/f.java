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
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f303865d;

    /* renamed from: e, reason: collision with root package name */
    public int f303866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f303867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ VideoCompositionPlayView f303868g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, VideoCompositionPlayView videoCompositionPlayView, Continuation continuation) {
        super(2, continuation);
        this.f303867f = str;
        this.f303868g = videoCompositionPlayView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f303867f, this.f303868g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        g0 g0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f303866e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("playFakeVideo >> workTagId: ");
            String str = this.f303867f;
            sb6.append(str);
            m2.j("MicroMsg.SnsFakeVideoPlayManager", sb6.toString(), null);
            p0 p0VarD = rc4.e.f344350a.d(str);
            if ((p0VarD != null ? p0VarD.field_composition_info : null) == null) {
                m2.j("MicroMsg.FakeVideoTecReporter", "FakeVideoTecReporter >> isSuccess: false, action: 2", null);
                SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
                snsFakeVideoLogStruct.f57633d = 2;
                snsFakeVideoLogStruct.f57642m = 2;
                snsFakeVideoLogStruct.k();
                m2.j("MicroMsg.SnsFakeVideoPlayManager", "playFakeVideoByWorkTagId >> workTagId: " + str + " no in db", null);
                return new Long(-1L);
            }
            g0 g0Var2 = new g0();
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            e eVar = new e(g0Var2, p0VarD, this.f303868g, null);
            this.f303865d = g0Var2;
            this.f303866e = 1;
            if (kotlinx.coroutines.l.g(f3Var, eVar, this) == aVar) {
                return aVar;
            }
            g0Var = g0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g0Var = (g0) this.f303865d;
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.SnsFakeVideoPlayManager", "playFakeVideoByWorkTagId >> id = " + g0Var.f292780d, null);
        return new Long(g0Var.f292780d);
    }
}
