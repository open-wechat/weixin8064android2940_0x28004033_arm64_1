package xu1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import wm4.k3;
import wm4.p3;
import wm4.v2;
import wq4.bv6;

@cv4.b
/* loaded from: classes6.dex */
public final class v extends bv4.w implements su1.g {

    /* renamed from: d, reason: collision with root package name */
    public final String f427667d = "MicroMsg.PluginEmojiCapture";

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(this.f427667d, "onAccountInitialized: ", null);
        so4.b.b(new m(), "//emojicapture");
        p3 p3Var = p3.f393888a;
        m2.j("MicroMsg.WeVisModelMgr", "init: ", null);
        int iM = p3Var.b().m("sdk_version");
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        if (iM == qa5.i.f334114a) {
            bv6 bv6Var = p3.f393890c;
            byte[] bArrJ = p3Var.b().j("local_info");
            if (bArrJ != null) {
                try {
                    bv6Var.parseFrom(bArrJ);
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                }
            }
            bv6 bv6Var2 = p3.f393891d;
            byte[] bArrJ2 = p3Var.b().j("target_info");
            if (bArrJ2 != null) {
                try {
                    bv6Var2.parseFrom(bArrJ2);
                } catch (Exception e17) {
                    m2.m("safeParser", "", e17);
                }
            }
        } else {
            p3Var.b().d();
        }
        p3Var.f();
        p3Var.e();
        ah0.v.T(10000L, k3.f393814d);
        v2.f393946d.getClass();
        m2.j(v2.f393947e, "init: deviceModel:" + vn.q.f384894c, null);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(this.f427667d, "onAccountRelease: ", null);
        so4.b.c("//emojicapture");
    }
}
