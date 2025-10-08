package jq2;

import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.plugin.facedetect.service.FaceUploadVideoService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class k implements oz1.r {

    /* renamed from: a */
    public final /* synthetic */ long f282153a;

    /* renamed from: b */
    public final /* synthetic */ j f282154b;

    public k(j jVar, long j16) {
        this.f282154b = jVar;
        this.f282153a = j16;
    }

    @Override // oz1.r
    public void a(String str) {
        long j16 = this.f282154b.f282139c;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.FaceFlashManagerRecorder", "hy: video release done. using: %d ms. file path: %s", Long.valueOf(SystemClock.elapsedRealtime() - j16), str);
        if (x8.K0(str) && w6.k(str)) {
            return;
        }
        this.f282154b.f282143g = new Intent(a3.f181960a, (Class<?>) FaceUploadVideoService.class);
        this.f282154b.f282143g.putExtra("key_video_file_name", str);
        this.f282154b.f282143g.putExtra("k_bio_id", this.f282153a);
        j jVar = this.f282154b;
        jVar.f282143g.putExtra("key_face_type", jVar.f282148l);
        j jVar2 = this.f282154b;
        jVar2.f282143g.putExtra("key_app_id", jVar2.f282140d);
        j jVar3 = this.f282154b;
        jVar3.f282143g.putExtra("k_ticket", jVar3.f282141e);
        j jVar4 = this.f282154b;
        jVar4.f282143g.putExtra("request_verify_pre_info", jVar4.f282142f);
        j jVar5 = this.f282154b;
        jVar5.f282143g.putExtra("key_video_upload_type", jVar5.f282149m);
        synchronized (this) {
            j jVar6 = this.f282154b;
            jVar6.f282138b = false;
            Runnable runnable = jVar6.f282145i;
            if (runnable == null) {
                return;
            }
            runnable.run();
            this.f282154b.f282145i = null;
        }
    }
}
