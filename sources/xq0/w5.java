package xq0;

import android.os.Looper;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final /* synthetic */ class w5 extends kotlin.jvm.internal.m implements di5.a {
    public w5(Object obj) {
        super(0, obj, ShootComposingPluginLayout.class, "onSurfaceDestroyed", "onSurfaceDestroyed()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) this.receiver;
        int i16 = ShootComposingPluginLayout.T1;
        shootComposingPluginLayout.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingPluginLayout", "onSurfaceDestroyed", null);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            em0.j jVar = shootComposingPluginLayout.f65462q;
            em0.h hVar = jVar instanceof em0.h ? (em0.h) jVar : null;
            if (hVar != null) {
                hVar.d();
            }
        } else {
            kotlinx.coroutines.x0 scope = shootComposingPluginLayout.getScope();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new v7(shootComposingPluginLayout, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
