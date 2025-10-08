package uz1;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d */
    public byte[] f377032d;

    /* renamed from: e */
    public final Camera f377033e;

    /* renamed from: f */
    public final /* synthetic */ q f377034f;

    public n(q qVar, byte[] bArr, Camera camera) {
        this.f377034f = qVar;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        this.f377032d = bArr2;
        this.f377033e = camera;
        qVar.L.set(qVar.L.get() + 1);
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        if (this.f377034f.f377049q && this.f377034f.f377050r && this.f377034f.G == 2 && (bArr = this.f377032d) != null && bArr.length > 0) {
            rz1.j.f351087a.a(bArr, this.f377033e);
            this.f377032d = null;
            this.f377034f.L.set(this.f377034f.L.get() - 1);
        }
    }
}
