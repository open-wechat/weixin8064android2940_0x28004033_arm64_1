package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373180d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373180d = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f373180d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r0 r0Var = (r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = ImproveCameraKitPluginLayout.P;
        this.f373180d.K(0, 1);
        return oh5.f0.f319900a;
    }
}
