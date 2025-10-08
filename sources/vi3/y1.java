package vi3;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f382772d;

    /* renamed from: e */
    public final /* synthetic */ z1 f382773e;

    /* renamed from: f */
    public final /* synthetic */ em0.f f382774f;

    /* renamed from: g */
    public final /* synthetic */ float f382775g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(z1 z1Var, em0.f fVar, float f16, Continuation continuation) {
        super(2, continuation);
        this.f382773e = z1Var;
        this.f382774f = fVar;
        this.f382775g = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y1(this.f382773e, this.f382774f, this.f382775g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382772d;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        z1 z1Var = this.f382773e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            em0.j jVar = z1Var.f382802e.f298283e;
            this.f382772d = 1;
            obj = jVar.E0(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var2;
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        float f16 = this.f382775g;
        em0.f fVar = this.f382774f;
        if (bitmap != null) {
            o65.d dVar = new o65.d();
            dVar.b(bitmap);
            int width = z1Var.c().getWidth();
            int height = z1Var.c().getHeight();
            dVar.f316905b = width;
            dVar.f316906c = height;
            dVar.f316908e.f316957b.b().d(30.0f);
            dVar.a(new w1(z1Var, fVar, f16));
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecordFrameShaderPlugin", "request bitmap is null", null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            x1 x1Var = new x1(z1Var, fVar, f16, null);
            this.f382772d = 2;
            if (kotlinx.coroutines.l.g(f3Var, x1Var, this) == aVar) {
                return aVar;
            }
        }
        return f0Var2;
    }
}
