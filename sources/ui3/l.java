package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(CameraKitPluginLayout cameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373142d = cameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f373142d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        CameraKitPluginLayout cameraKitPluginLayout = this.f373142d;
        ki3.b recordPlugin = cameraKitPluginLayout.getRecordPlugin();
        if (recordPlugin != null) {
            recordPlugin.reset();
        }
        ki3.b recordPlugin2 = cameraKitPluginLayout.getRecordPlugin();
        if (recordPlugin2 == null) {
            return null;
        }
        recordPlugin2.d();
        return oh5.f0.f319900a;
    }
}
