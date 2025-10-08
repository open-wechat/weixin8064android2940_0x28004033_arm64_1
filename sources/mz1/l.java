package mz1;

import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.facedetect.service.FaceUploadVideoService;
import jz1.c0;
import jz1.d0;
import rg0.j1;

/* loaded from: classes13.dex */
public class l extends j {

    /* renamed from: h */
    public final String f307830h;

    /* renamed from: i */
    public final String f307831i;

    public l(FaceUploadVideoService faceUploadVideoService, Intent intent) {
        super(faceUploadVideoService, intent, null);
        this.f307830h = intent.getStringExtra("k_ticket");
        this.f307831i = intent.getStringExtra("request_verify_pre_info");
    }

    @Override // mz1.j
    public n1 a(dm.g gVar) {
        return j1.b().n() ? new c0(this.f307828f, this.f307826d, this.f307827e, gVar.field_fileId, gVar.field_aesKey, this.f307830h, this.f307831i) : new d0(this.f307828f, this.f307826d, this.f307827e, gVar.field_fileId, gVar.field_aesKey, this.f307830h, this.f307831i);
    }
}
