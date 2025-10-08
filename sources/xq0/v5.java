package xq0;

import android.util.Size;
import android.view.Surface;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final /* synthetic */ class v5 extends kotlin.jvm.internal.m implements di5.p {
    public v5(Object obj) {
        super(2, obj, ShootComposingPluginLayout.class, "onSurfaceCreated", "onSurfaceCreated(Landroid/view/Surface;Landroid/util/Size;)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Surface p06 = (Surface) obj;
        Size p16 = (Size) obj2;
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) this.receiver;
        int i16 = ShootComposingPluginLayout.T1;
        shootComposingPluginLayout.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "onSurfaceCreated surface:" + p06 + " outputSize:" + p16, null);
        kotlinx.coroutines.x0 scope = shootComposingPluginLayout.getScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new u7(shootComposingPluginLayout, p06, p16, null), 2, null);
        return oh5.f0.f319900a;
    }
}
