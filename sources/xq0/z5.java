package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final /* synthetic */ class z5 extends kotlin.jvm.internal.m implements di5.p {
    public z5(Object obj) {
        super(2, obj, ShootComposingPluginLayout.class, "onTemplateDownloadProgressUpdate", "onTemplateDownloadProgressUpdate(Ljava/lang/String;F)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String p06 = (String) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        kotlin.jvm.internal.o.g(p06, "p0");
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) this.receiver;
        int i16 = ShootComposingPluginLayout.T1;
        kotlinx.coroutines.x0 scope = shootComposingPluginLayout.getScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(scope, kotlinx.coroutines.internal.b0.f293133a, null, new z7(p06, fFloatValue, shootComposingPluginLayout, null), 2, null);
        return oh5.f0.f319900a;
    }
}
