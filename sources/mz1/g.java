package mz1;

import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.plugin.facedetect.service.FaceUploadVideoService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oz1.r;

/* loaded from: classes13.dex */
public class g implements r {

    /* renamed from: a */
    public final /* synthetic */ long f307822a;

    /* renamed from: b */
    public final /* synthetic */ h f307823b;

    public g(h hVar, long j16) {
        this.f307823b = hVar;
        this.f307822a = j16;
    }

    @Override // oz1.r
    public void a(String str) {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.FaceDetectServiceControllerMp", "hy: video release done. using: %d ms. file path: %s", Long.valueOf(SystemClock.elapsedRealtime() - this.f307822a), str);
        if (x8.K0(str)) {
            return;
        }
        Intent intent = new Intent(a3.f181960a, (Class<?>) FaceUploadVideoService.class);
        intent.putExtra("key_video_file_name", str);
        h hVar = this.f307823b;
        intent.putExtra("k_bio_id", hVar.f307824a);
        intent.putExtra("key_app_id", hVar.f307825b);
        oq4.l.A(intent);
    }
}
