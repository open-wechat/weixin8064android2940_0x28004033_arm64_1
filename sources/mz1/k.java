package mz1;

import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.facedetect.service.FaceUploadVideoService;
import jz1.x;

/* loaded from: classes13.dex */
public class k extends j {
    public k(FaceUploadVideoService faceUploadVideoService, Intent intent) {
        super(faceUploadVideoService, intent, null);
    }

    @Override // mz1.j
    public n1 a(dm.g gVar) {
        return new x(this.f307828f, this.f307826d, this.f307827e, gVar.field_fileId, gVar.field_aesKey);
    }
}
