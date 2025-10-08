package uz1;

import com.tencent.mm.plugin.facedetect.model.s;
import com.tencent.mm.plugin.facedetect.model.u;

/* loaded from: classes13.dex */
public class m implements u {
    public m(q qVar) {
    }

    @Override // com.tencent.mm.plugin.facedetect.model.u
    public void a(byte[] bArr) {
        s sVar = s.f94498d;
        synchronized (sVar) {
            sVar.k(bArr);
        }
    }

    @Override // com.tencent.mm.plugin.facedetect.model.u
    public com.tencent.mm.memory.a b() {
        return s.f94498d;
    }
}
