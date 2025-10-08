package aw0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z7;
import java.util.Map;

/* loaded from: classes7.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f9825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f9827f;

    public n0(p0 p0Var, boolean z16, int i16) {
        this.f9827f = p0Var;
        this.f9825d = z16;
        this.f9826e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean zO;
        p0 p0Var = this.f9827f;
        Map mapC = da.c(p0Var.f9870m.g(), "msg", null);
        if (mapC != null) {
            m2.ya().z(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, p0Var.f9866f, false), (String) mapC.get(".msg.videomsg.$cdnvideourl"), (String) mapC.get(".msg.videomsg.$aeskey"));
        }
        int i16 = this.f9826e;
        boolean z16 = this.f9825d;
        if (z16) {
            zO = b3.O(p0Var.f9866f, i16);
            if (p0Var.f9869i) {
                b3.I(p0Var.f9866f);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "sceneEndproc, isHadHevcLocalFile", null);
            }
        } else if (p0Var.f9869i) {
            b3.H(p0Var.f9866f);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(354L, 138L, 1L, false);
            zO = false;
        } else {
            zO = b3.O(p0Var.f9866f, i16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneDownloadVideo", "%s ashutest::cdntra !FIN! file:%s svrid:%d human:%s user:%s updatedbsucc:%b  MediaCheckDuplicationStorage MD5:%s SIZE:%d renameFlag %b needRename %b", p0Var.M(), p0Var.f9866f, Long.valueOf(p0Var.f9870m.f9965c), p0Var.f9870m.e(), p0Var.f9870m.h(), Boolean.valueOf(zO), p0Var.f9878u, Integer.valueOf(p0Var.f9879v), Boolean.valueOf(z16), Boolean.valueOf(p0Var.f9877t));
        if (!x8.K0(p0Var.f9878u) && p0Var.f9879v > 0) {
            ((z7) ((u40.o0) ((v40.b0) bv4.n0.c(v40.b0.class))).aa()).i(p0Var.f9878u, p0Var.f9879v, ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, p0Var.f9866f, false));
        }
        if (p0Var.f9870m.f9987x == 3) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(198L, 38L, r2.f9969f, false);
            g0Var.idkeyStat(198L, 40L, p0Var.f9870m.f9976m, false);
            g0Var.idkeyStat(198L, 41L, 1L, false);
            g0Var.idkeyStat(198L, com.tencent.mm.storage.d3.E4(p0Var.f9870m.h()) ? 43L : 42L, 1L, false);
        } else {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(198L, 31L, r2.f9969f, false);
            g0Var2.idkeyStat(198L, 33L, p0Var.f9870m.f9976m, false);
            g0Var2.idkeyStat(198L, 34L, 1L, false);
            g0Var2.idkeyStat(198L, com.tencent.mm.storage.d3.E4(p0Var.f9870m.h()) ? 36L : 35L, 1L, false);
        }
        p0Var.f9864d.onSceneEnd(0, 0, "", p0Var);
    }
}
