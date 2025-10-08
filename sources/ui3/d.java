package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import ki3.y3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f373100e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CameraKitPluginLayout cameraKitPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f373099d = cameraKitPluginLayout;
        this.f373100e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f373099d, this.f373100e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y3 cameraSwitchPlugin = this.f373099d.getCameraSwitchPlugin();
        boolean z16 = this.f373100e;
        cameraSwitchPlugin.a(z16);
        yi3.h.f437076a.n("KEY_MEDIA_SOURCE_INT", new Integer(z16 ? 1 : 2));
        return oh5.f0.f319900a;
    }
}
