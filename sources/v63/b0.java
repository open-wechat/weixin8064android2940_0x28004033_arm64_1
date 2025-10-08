package v63;

import aw0.b3;
import aw0.c2;
import aw0.m2;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import java.io.IOException;
import java.util.concurrent.ConcurrentSkipListSet;
import p53.t0;
import wq4.e74;

/* loaded from: classes10.dex */
public class b0 implements c2 {
    @Override // aw0.c2
    public void va(String str) throws IOException {
        t2 t2VarG = m2.ya().g(str);
        if (t2VarG == null) {
            return;
        }
        String strCb = ((y40.b) ((t0) n0.c(t0.class))).cb(null, v55.w.f378991s, str, false);
        e74 e74Var = t2VarG.H;
        VideoTransPara videoTransParaIa = mu0.r.Ka().Ia();
        if (e74Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoMsgSendCallback", "beforeVideoSend count %d filename %s filePath %s", Integer.valueOf(e74Var.f397993f), str, strCb);
            if (e74Var.f397993f > 1) {
                b3.H(str);
                return;
            }
        }
        boolean zA = y.a(strCb, videoTransParaIa, e74Var, new z(this, strCb, t2VarG));
        if (e74Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoMsgSendCallback", "filename: %s need ret: %s", str, Boolean.valueOf(zA));
            e74Var.f397996i = !zA;
            t2VarG.H = e74Var;
            t2VarG.U = 536870912;
            m2.ya().A(t2VarG);
        }
        if (zA) {
            if (e74Var != null) {
                e74Var.f397993f++;
                t2VarG.H = e74Var;
            }
            t2VarG.U = 536870912;
            m2.ya().A(t2VarG);
            long j16 = t2VarG.f9977n;
            ConcurrentSkipListSet concurrentSkipListSet = s63.a.f352257a;
            synchronized (s63.a.class) {
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCaptureVideoRemuxStatus", "markMsgRemuxing: %s", Long.valueOf(j16));
                    s63.a.f352257a.add(Long.valueOf(j16));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightCaptureVideoRemuxStatus", "markMsgRemuxing error: %s", e16.getMessage());
                }
            }
            if (y.b(strCb, videoTransParaIa, e74Var, new a0(this, t2VarG, strCb)) < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecorderIDKeyStat", "mark720CapturePostCompressFailed", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(440L, 45L, 1L, false);
                b3.H(str);
            } else if (e74Var != null) {
                e74Var.f397996i = true;
                t2VarG.H = e74Var;
                t2VarG.U = 536870912;
                m2.ya().A(t2VarG);
            }
        }
    }
}
