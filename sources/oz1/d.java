package oz1;

/* loaded from: classes13.dex */
public class d implements w63.k {

    /* renamed from: d */
    public final /* synthetic */ s f323200d;

    public d(s sVar) {
        this.f323200d = sVar;
    }

    @Override // w63.k
    public void b(int i16) {
        Object[] objArr = {Integer.valueOf(i16)};
        s sVar = this.f323200d;
        sVar.i("MicroMsg.FaceVideoRecorder", "hy: video capture error: %d", objArr);
        sVar.f323248c.postToWorker(new c(this, i16));
    }
}
