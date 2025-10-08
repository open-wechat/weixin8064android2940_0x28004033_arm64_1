package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373104d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(CameraKitPluginLayout cameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373104d = cameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f373104d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        CameraKitPluginLayout cameraKitPluginLayout = this.f373104d;
        ki3.b recordPlugin = cameraKitPluginLayout.getRecordPlugin();
        Boolean boolValueOf = recordPlugin != null ? Boolean.valueOf(recordPlugin.c()) : null;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CameraKitPluginLayout", "CameraStatus trigger CameraGrab ,isRecording:" + boolValueOf, null);
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitPluginLayout", "CameraGrab and StopRecord", null);
            ki3.b recordPlugin2 = cameraKitPluginLayout.getRecordPlugin();
            if (recordPlugin2 != null) {
                recordPlugin2.j();
            }
        }
        return oh5.f0.f319900a;
    }
}
