package jr0;

import com.tencent.maas.camstudio.MJCamMusicVolumeDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282674d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282675e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f282676f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(z7 z7Var, float f16, Continuation continuation) {
        super(2, continuation);
        this.f282675e = z7Var;
        this.f282676f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k5(this.f282675e, this.f282676f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282674d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zj0.p0 p0Var = this.f282675e.H;
            if (p0Var == null) {
                return null;
            }
            MJCamMusicVolumeDesc mJCamMusicVolumeDesc = new MJCamMusicVolumeDesc(this.f282676f * 2.0f);
            this.f282674d = 1;
            if (p0Var.t(mJCamMusicVolumeDesc, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
