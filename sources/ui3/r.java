package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.e3;

/* loaded from: classes10.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CameraKitRecordViewLayout f373179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(CameraKitRecordViewLayout cameraKitRecordViewLayout, Continuation continuation) {
        super(2, continuation);
        this.f373179e = cameraKitRecordViewLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f373179e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373178d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            CameraKitRecordViewLayout cameraKitRecordViewLayout = this.f373179e;
            e3 cameraState = cameraKitRecordViewLayout.f146588f.getCameraState();
            q qVar = new q(cameraKitRecordViewLayout);
            this.f373178d = 1;
            if (cameraState.a(qVar, this) == aVar) {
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
