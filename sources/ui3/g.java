package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;

/* loaded from: classes13.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373112d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373113e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(CameraKitPluginLayout cameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373113e = cameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f373113e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373112d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            CameraKitPluginLayout cameraKitPluginLayout = this.f373113e;
            e3 cameraState = cameraKitPluginLayout.getCameraUsage().getCameraState();
            f fVar = new f(cameraKitPluginLayout);
            this.f373112d = 1;
            if (cameraState.a(fVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
