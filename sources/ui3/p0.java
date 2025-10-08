package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373171d = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f373171d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ImproveCameraKitPluginLayout improveCameraKitPluginLayout = this.f373171d;
        improveCameraKitPluginLayout.getClosePlugin().setVisibility(8);
        improveCameraKitPluginLayout.getCameraSwitchPlugin().setVisibility(8);
        improveCameraKitPluginLayout.getSwitchFlashPlugin().f289942d.setVisibility(8);
        yi3.h hVar = yi3.h.f437076a;
        hVar.n("KEY_CAMERA_SESSION_ID", yi3.e.f437070c);
        hVar.n("KEY_CAMERA_ENTER_SESSION_ID", yi3.e.f437071d);
        hVar.n("KEY_CHAT_USERNAME", yi3.e.f437072e);
        hVar.n("KEY_ROOM_SIZE", new Integer(yi3.e.f437073f));
        hVar.n("KEY_MEDIA_SOURCE_INT", new Integer(improveCameraKitPluginLayout.getCameraSwitchPlugin().f290328h ? 1 : 2));
        improveCameraKitPluginLayout.K(1, 2);
        ImproveCameraKitPluginLayout.G(improveCameraKitPluginLayout);
        ki3.b recordPlugin = improveCameraKitPluginLayout.getRecordPlugin();
        if (recordPlugin == null) {
            return null;
        }
        recordPlugin.f(false);
        return oh5.f0.f319900a;
    }
}
