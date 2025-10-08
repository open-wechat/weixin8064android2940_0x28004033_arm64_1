package uz1;

import android.hardware.Camera;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final byte[] f377035d;

    /* renamed from: e */
    public final Camera f377036e;

    /* renamed from: f */
    public final /* synthetic */ q f377037f;

    public o(q qVar, byte[] bArr, Camera camera) {
        this.f377037f = qVar;
        this.f377035d = bArr;
        this.f377036e = camera;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f377037f.f377049q && this.f377037f.f377050r && this.f377037f.G == 2) {
            rz1.j.f351087a.a(this.f377035d, this.f377036e);
        }
    }
}
