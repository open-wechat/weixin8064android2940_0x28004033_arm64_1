package oz1;

import com.tencent.mm.plugin.facedetect.model.u;
import w63.x;

/* loaded from: classes13.dex */
public class o implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f323233a;

    public o(s sVar) {
        this.f323233a = sVar;
    }

    @Override // com.tencent.mm.plugin.facedetect.model.u
    public void a(byte[] bArr) {
        s sVar = this.f323233a;
        sVar.f323248c.postToWorker(new p(sVar, bArr));
    }

    @Override // com.tencent.mm.plugin.facedetect.model.u
    public com.tencent.mm.memory.a b() {
        return x.f389385d;
    }
}
