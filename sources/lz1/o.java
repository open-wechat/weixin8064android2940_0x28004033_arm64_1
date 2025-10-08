package lz1;

import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.model.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f301507d;

    public o(w wVar) {
        this.f301507d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f301507d.f301532r) {
            w wVar = this.f301507d;
            if (wVar.f301519e >= wVar.f301518d.length - 1) {
                m2.j("MicroMsg.NumberFaceMotion", "hy: already last. handle upper judge.", null);
                w wVar2 = this.f301507d;
                wVar2.f301523i = true;
                y yVar = y.INSTANCE;
                byte[] bArrO = w6.O(wVar2.f301517c.f301478c, -1, -1);
                FaceProNative faceProNative = yVar.f94508d.f94510i.f94509a;
                if (faceProNative == null) {
                    m2.e("MicroMsg.FaceDetectNativeManager", "hy: set face data instance null!", null);
                } else {
                    faceProNative.engineSetVoiceData(bArrO);
                }
            } else {
                m2.j("MicroMsg.NumberFaceMotion", "hy: startShowNext", null);
                w wVar3 = this.f301507d;
                wVar3.f301519e++;
                wVar3.f301520f = -1;
                wVar3.o(true);
                this.f301507d.p();
            }
        }
    }
}
