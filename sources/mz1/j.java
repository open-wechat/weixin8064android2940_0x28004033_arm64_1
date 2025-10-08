package mz1;

import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.facedetect.model.FaceDetectReporter;
import com.tencent.mm.plugin.facedetect.service.FaceUploadVideoService;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import rg0.j1;

/* loaded from: classes13.dex */
public abstract class j implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final long f307826d;

    /* renamed from: e, reason: collision with root package name */
    public final String f307827e;

    /* renamed from: f, reason: collision with root package name */
    public final String f307828f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FaceUploadVideoService f307829g;

    public j(FaceUploadVideoService faceUploadVideoService, Intent intent, i iVar) {
        this.f307829g = faceUploadVideoService;
        this.f307826d = -1L;
        this.f307827e = null;
        this.f307828f = null;
        this.f307828f = intent.getStringExtra("key_video_file_name");
        this.f307826d = intent.getLongExtra("k_bio_id", -1L);
        this.f307827e = intent.getStringExtra("key_app_id");
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        m2.j("MicroMsg.FaceUploadVideoService", "hy: sceneResult.field_retCode == 0 cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
        long j16 = this.f307826d;
        FaceUploadVideoService faceUploadVideoService = this.f307829g;
        if (gVar == null || gVar.field_retCode != 0) {
            String str2 = this.f307828f;
            if (gVar != null) {
                m2.s("MicroMsg.FaceUploadVideoService", "hy: upload video cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                w6.h(str2);
                lq2.c.i(faceUploadVideoService.f94513i, gVar.field_retCode, "cdn error retCode");
                g0.INSTANCE.idkeyStat(917L, 24L, 1L, false);
                FaceDetectReporter.d(j16, 1, gVar.field_retCode);
                return 0;
            }
            if (i16 != 0) {
                m2.s("MicroMsg.FaceUploadVideoService", "hy: upload video start error!; cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                w6.h(str2);
                lq2.c.i(faceUploadVideoService.f94513i, i16, "cdn error startRet");
                g0.INSTANCE.idkeyStat(917L, 24L, 1L, false);
                FaceDetectReporter.d(j16, 1, i16);
            }
        } else {
            m2.j("MicroMsg.FaceUploadVideoService", "hy: upload video done. now upload", null);
            lq2.c.i(faceUploadVideoService.f94513i, 0, oa.b.SUCCESS);
            g0.INSTANCE.idkeyStat(917L, 23L, 1L, false);
            FaceDetectReporter.d(j16, 0, 0);
            n1 n1VarA = a(gVar);
            j1.d().a(n1VarA.getType(), faceUploadVideoService);
            j1.d().g(n1VarA);
            m2.j("MicroMsg.FaceUploadVideoService", "hy: upload video request send: " + n1VarA.getType(), null);
        }
        return 0;
    }

    public abstract n1 a(dm.g gVar);

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
