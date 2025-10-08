package d64;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import e64.g2;
import kotlin.jvm.internal.o;
import nt0.kc;
import r44.f0;
import rd5.t0;

/* loaded from: classes10.dex */
public final class h extends q3 {
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        o.g(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof g2) {
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.TextStatusPostInfo");
            g2 g2Var = (g2) obj;
            m2.j("MicroMsg.TextStatus.UploadManager", "retryHandler " + j.f208434a.a(g2Var), null);
            if (!x8.K0(g2Var.f219114p)) {
                m2.s("MicroMsg.TextStatus.UploadManager", "business fial " + g2Var.f219114p, null);
                return;
            }
            if (g2Var.f219113o) {
                if (g2Var.f219111m > 3) {
                    f0.f341985a.I(5, tf1.a.a(), g2Var.f219105d.f219025q);
                    return;
                }
            } else if (g2Var.f219110i > 5) {
                f0.f341985a.I(5, tf1.a.a(), g2Var.f219105d.f219025q);
                return;
            }
            if (kc.e() - g2Var.f219105d.f219025q > 1800) {
                m2.s("MicroMsg.TextStatus.UploadManager", "exceed 30min to fial", null);
                f0.f341985a.I(5, tf1.a.a(), g2Var.f219105d.f219025q);
            } else {
                ((t0) t0.f344539d).h(new k(g2Var), "MicroMsg.TextStatus.UploadPackHelper");
            }
        }
    }
}
