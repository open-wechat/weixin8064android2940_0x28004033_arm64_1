package ui3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373160d = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f373160d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveCameraKitPluginLayout", "record error", null);
        ImproveCameraKitPluginLayout improveCameraKitPluginLayout = this.f373160d;
        return tw4.e1.D(improveCameraKitPluginLayout.getContext(), is4.a.r(improveCameraKitPluginLayout.getContext(), R.string.f48577ht1), "", is4.a.r(improveCameraKitPluginLayout.getContext(), R.string.f48576ht0), false, new m0(improveCameraKitPluginLayout));
    }
}
