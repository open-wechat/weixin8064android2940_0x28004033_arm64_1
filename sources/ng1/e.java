package ng1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ byte[] f311078d;

    /* renamed from: e */
    public final /* synthetic */ f f311079e;

    public e(f fVar, byte[] bArr) {
        this.f311079e = fVar;
        this.f311078d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            synchronized (this.f311079e.f311087g) {
                this.f311079e.f311086f.write(this.f311078d);
                this.f311079e.f311086f.flush();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.BakOldJavaEngine", "send_error %s", e16);
            this.f311079e.e();
            this.f311079e.d(true, 0, 10008, ("send_error " + e16).getBytes());
        }
    }
}
