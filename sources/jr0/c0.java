package jr0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class c0 implements com.tencent.maas.camstudio.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z7 f282480a;

    public c0(z7 z7Var) {
        this.f282480a = z7Var;
    }

    @Override // com.tencent.maas.camstudio.b0
    public final void onComplete(MJError mJError) {
        Objects.toString(mJError);
        z7 z7Var = this.f282480a;
        z7Var.S();
        xq0.z zVar = z7Var.f283094d;
        if (mJError == null) {
            z7Var.S();
            ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) zVar;
            shootComposingPluginLayout.getClass();
            s65.a1.f(new xq0.f7(shootComposingPluginLayout));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShootComposingCorePlugin", "aigcFinishCallback: aigc request failed, error code = " + mJError.getErrorCode() + ", message = " + mJError.message, null);
        ShootComposingPluginLayout shootComposingPluginLayout2 = (ShootComposingPluginLayout) zVar;
        shootComposingPluginLayout2.getClass();
        s65.a1.f(new xq0.e7(mJError, shootComposingPluginLayout2));
        kotlinx.coroutines.l.d(z7Var.I, null, null, new b0(z7Var, mJError, null), 3, null);
    }
}
