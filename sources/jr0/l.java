package jr0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class l implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f282681a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z7 f282682b;

    public l(boolean z16, z7 z7Var) {
        this.f282681a = z16;
        this.f282682b = z7Var;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        StringBuilder sb6 = new StringBuilder("beginAITemplate: updateAIGCResult: err: ");
        sb6.append(mJError != null ? mJError.message : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", sb6.toString(), null);
        z7 z7Var = this.f282682b;
        if (mJError != null && this.f282681a) {
            kotlinx.coroutines.l.d(z7Var.I, null, null, new k(z7Var, mJError, null), 3, null);
            return;
        }
        xq0.z zVar = z7Var.f283094d;
        z7Var.S();
        ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) zVar;
        shootComposingPluginLayout.getClass();
        s65.a1.f(new xq0.f7(shootComposingPluginLayout));
    }
}
