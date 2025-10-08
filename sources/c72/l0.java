package c72;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.maas.lowerthird.MJLowerThirdImageGenerator;

/* loaded from: classes6.dex */
public final class l0 {

    /* renamed from: a */
    public MJLowerThirdImageGenerator f20091a;

    /* renamed from: b */
    public HandlerThread f20092b;

    /* renamed from: c */
    public Handler f20093c;

    /* renamed from: d */
    public kotlinx.coroutines.x0 f20094d;

    /* renamed from: e */
    public kotlinx.coroutines.q2 f20095e;

    public final void a(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(source);
            sb6.append(" release initJob is activate:");
            kotlinx.coroutines.q2 q2Var = this.f20095e;
            sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorStickerMaasLogic", sb6.toString(), null);
            kotlinx.coroutines.q2 q2Var2 = this.f20095e;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
            MJLowerThirdImageGenerator mJLowerThirdImageGenerator = this.f20091a;
            if (mJLowerThirdImageGenerator != null) {
                mJLowerThirdImageGenerator.e();
            }
            kotlinx.coroutines.x0 x0Var = this.f20094d;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new k0(null), 3, null);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "Finder.LiveAnchorStickerMaasLogic release");
        }
    }
}
