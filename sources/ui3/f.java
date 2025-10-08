package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373108d;

    public f(CameraKitPluginLayout cameraKitPluginLayout) {
        this.f373108d = cameraKitPluginLayout;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objC = this.f373108d.C((oh5.l) obj, continuation);
        return objC == uh5.a.f373049d ? objC : oh5.f0.f319900a;
    }
}
