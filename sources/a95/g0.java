package a95;

import android.graphics.SurfaceTexture;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f1859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f1860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f1861f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(a1 a1Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f1860e = a1Var;
        this.f1861f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f1860e, this.f1861f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1859d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l95.h hVar = this.f1860e.f1814d.f236928n;
            this.f1859d = 1;
            hVar.getClass();
            obj = kotlinx.coroutines.l.g(hVar.f296928d, new l95.e(false, hVar, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m95.f fVar = (m95.f) obj;
        SurfaceTexture surfaceTexture = new SurfaceTexture(((m95.a) fVar).f303657d);
        surfaceTexture.setOnFrameAvailableListener(new f0(this.f1861f, fVar));
        return new u(surfaceTexture, fVar);
    }
}
