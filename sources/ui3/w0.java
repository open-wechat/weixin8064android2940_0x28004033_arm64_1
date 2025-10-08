package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveShieldCameraKitPluginLayout;
import ki3.y3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ImproveShieldCameraKitPluginLayout f373200d;

    /* renamed from: e */
    public final /* synthetic */ boolean f373201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(ImproveShieldCameraKitPluginLayout improveShieldCameraKitPluginLayout, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f373200d = improveShieldCameraKitPluginLayout;
        this.f373201e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f373200d, this.f373201e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w0 w0Var = (w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y3 cameraSwitchPlugin = this.f373200d.getCameraSwitchPlugin();
        boolean z16 = this.f373201e;
        cameraSwitchPlugin.a(z16);
        yi3.h.f437076a.n("KEY_MEDIA_SOURCE_INT", new Integer(z16 ? 1 : 2));
        return oh5.f0.f319900a;
    }
}
