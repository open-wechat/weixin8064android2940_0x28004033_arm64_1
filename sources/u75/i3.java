package u75;

import android.graphics.SurfaceTexture;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c4 f370999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f371000f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(c4 c4Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f370999e = c4Var;
        this.f371000f = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f370999e, this.f371000f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370998d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i85.h hVar = this.f370999e.f370882d.f209102n;
            this.f370998d = 1;
            hVar.getClass();
            obj = kotlinx.coroutines.l.g(hVar.f268397d, new i85.e(false, hVar, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        l85.f fVar = (l85.f) obj;
        SurfaceTexture surfaceTexture = new SurfaceTexture(fVar.L());
        surfaceTexture.setOnFrameAvailableListener(new h3(this.f371000f, fVar));
        return new w2(surfaceTexture, fVar);
    }
}
