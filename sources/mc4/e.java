package mc4;

import com.tencent.mm.autogen.mmdata.rpt.SnsFakeVideoLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import di5.p;
import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class e extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f303861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f303862e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f303863f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ VideoCompositionPlayView f303864g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g0 g0Var, p0 p0Var, VideoCompositionPlayView videoCompositionPlayView, Continuation continuation) {
        super(2, continuation);
        this.f303862e = g0Var;
        this.f303863f = p0Var;
        this.f303864g = videoCompositionPlayView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f303862e, this.f303863f, this.f303864g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f303861d;
        g0 g0Var = this.f303862e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.FakeVideoTecReporter", "FakeVideoTecReporter >> isSuccess: true, action: 2", null);
            SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
            snsFakeVideoLogStruct.f57633d = 2;
            snsFakeVideoLogStruct.f57642m = 1;
            snsFakeVideoLogStruct.k();
            g gVar = g.f303869a;
            byte[] field_composition_info = this.f303863f.field_composition_info;
            o.f(field_composition_info, "field_composition_info");
            g0Var.f292780d = gVar.a(field_composition_info, this.f303864g, false);
            o0 o0Var = p1.f293216c;
            d dVar = new d(g0Var, null);
            this.f303861d = 1;
            if (kotlinx.coroutines.l.g(o0Var, dVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        h hVar = (h) g.f303870b.get(new Long(g0Var.f292780d));
        if (hVar == null) {
            return null;
        }
        hVar.f303871a.l(hVar.f303874d.e());
        return f0.f319900a;
    }
}
