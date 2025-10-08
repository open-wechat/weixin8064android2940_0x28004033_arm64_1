package ui3;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import ki3.a4;
import ki3.z3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f373114d;

    /* renamed from: e */
    public final /* synthetic */ oh5.l f373115e;

    /* renamed from: f */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373116f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(oh5.l lVar, ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373115e = lVar;
        this.f373116f = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f373115e, this.f373116f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373114d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        ImproveCameraKitPluginLayout improveCameraKitPluginLayout = this.f373116f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Bundle bundle = (Bundle) this.f373115e.f319908e;
            boolean z16 = bundle != null ? bundle.getBoolean("camera_boolean") : false;
            improveCameraKitPluginLayout.getCameraSwitchPlugin().a(z16);
            yi3.h.f437076a.n("KEY_MEDIA_SOURCE_INT", new Integer(z16 ? 1 : 2));
            ki3.b recordPlugin = improveCameraKitPluginLayout.getRecordPlugin();
            if ((recordPlugin == null || recordPlugin.c()) ? false : true) {
                improveCameraKitPluginLayout.getSwitchFlashPlugin().f289942d.setVisibility(z16 ? 4 : 0);
                if (z16) {
                    a4 switchFlashPlugin = improveCameraKitPluginLayout.getSwitchFlashPlugin();
                    this.f373114d = 1;
                    switchFlashPlugin.getClass();
                    kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                    Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new z3(switchFlashPlugin, false, null), this);
                    if (objG != aVar) {
                        objG = f0Var;
                    }
                    if (objG == aVar) {
                        return aVar;
                    }
                }
            }
            return f0Var;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        improveCameraKitPluginLayout.getCameraUsage().e(false);
        return f0Var;
    }
}
