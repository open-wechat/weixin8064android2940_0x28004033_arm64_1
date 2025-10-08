package rz1;

import bv4.n0;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class z implements oz1.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f351142a;

    public z(a0 a0Var) {
        this.f351142a = a0Var;
    }

    @Override // oz1.r
    public void a(String str) throws Throwable {
        m2.j("MicroMsg.FaceCheckVideoRecordMgr", "onStop filePath: %s", str);
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            m2.j("MicroMsg.FaceCheckVideoRecordMgr", "face record video size:%sx%s rotate:%s", Integer.valueOf(bVarC.f152632c), Integer.valueOf(bVarC.f152633d), Integer.valueOf(((ISightJNIService) n0.c(ISightJNIService.class)).getMp4RotateVFS(str)));
        }
        g0.INSTANCE.idkeyStat(917L, 46L, 1L, false);
        d0 d0Var = this.f351142a.f351065e;
        String str2 = d0Var.f351073a;
        try {
            m2.j("MicroMsg.FaceCheckVideoRecordMgr", "encryptAndUploadVideoFile: %s", str);
            if (x8.K0(str) || !w6.k(str)) {
                return;
            }
            m2.j("MicroMsg.FaceCheckVideoRecordMgr", "%s MD5: %s", str, w6.q(str));
            d0Var.a(str);
            String str3 = str + "_encrypt";
            m2.j("MicroMsg.FaceCheckVideoRecordMgr", "encrypt video file, personId: %s", str2);
            d0Var.c(str2, str, str3);
            m2.j("MicroMsg.FaceCheckVideoRecordMgr", "%s MD5: %s", str3, w6.q(str3));
            w6.h(str);
            d0Var.b(str3);
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceCheckVideoRecordMgr", e16, "encryptAndUploadVideoFile error", new Object[0]);
            b0 b0Var = d0Var.f351078f;
            if (b0Var != null) {
                ((r) b0Var).a();
            }
        }
    }
}
