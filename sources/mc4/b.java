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
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f303849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f303850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f303851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ VideoCompositionPlayView f303852g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f303853h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g0 g0Var, p0 p0Var, VideoCompositionPlayView videoCompositionPlayView, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f303850e = g0Var;
        this.f303851f = p0Var;
        this.f303852g = videoCompositionPlayView;
        this.f303853h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f303850e, this.f303851f, this.f303852g, this.f303853h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f303849d;
        g0 g0Var = this.f303850e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.FakeVideoTecReporter", "FakeVideoTecReporter >> isSuccess: true, action: 1", null);
            SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
            snsFakeVideoLogStruct.f57633d = 1;
            snsFakeVideoLogStruct.f57642m = 1;
            snsFakeVideoLogStruct.k();
            g gVar = g.f303869a;
            byte[] field_composition_info = this.f303851f.field_composition_info;
            o.f(field_composition_info, "field_composition_info");
            g0Var.f292780d = gVar.a(field_composition_info, this.f303852g, this.f303853h);
            o0 o0Var = p1.f293216c;
            a aVar2 = new a(g0Var, null);
            this.f303849d = 1;
            if (kotlinx.coroutines.l.g(o0Var, aVar2, this) == aVar) {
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
