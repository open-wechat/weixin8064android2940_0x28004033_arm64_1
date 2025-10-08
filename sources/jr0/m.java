package jr0;

import com.tencent.maas.camerafun.MJAIGCParams;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class m implements com.tencent.maas.camstudio.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f282700a;

    public m(WeakReference weakReference) {
        kotlin.jvm.internal.o.g(weakReference, "weakReference");
        this.f282700a = weakReference;
    }

    public void a(MJAIGCParams mJAIGCParams) {
        z7 z7Var = (z7) this.f282700a.get();
        if (z7Var != null) {
            StringBuilder sb6 = new StringBuilder("setBeginRequestAIGCFunc: params: ");
            sb6.append(mJAIGCParams != null ? Integer.valueOf(mJAIGCParams.getRequestID()) : null);
            sb6.append(", ");
            sb6.append(mJAIGCParams != null ? mJAIGCParams.getImageFilePath() : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShootComposingCorePlugin", sb6.toString(), null);
            if (mJAIGCParams == null) {
                return;
            }
            z7Var.f283117v = kotlinx.coroutines.l.d(z7Var.I, null, null, new e(z7Var, mJAIGCParams, this, null), 3, null);
            z7Var.f283119w = kotlinx.coroutines.l.d(z7Var.I, null, null, new g(z7Var, null), 3, null);
            kotlinx.coroutines.q2 q2Var = z7Var.f283117v;
            if (q2Var != null) {
                ((kotlinx.coroutines.b3) q2Var).N(new i(z7Var));
            }
        }
    }
}
