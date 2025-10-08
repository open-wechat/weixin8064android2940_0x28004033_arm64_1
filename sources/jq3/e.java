package jq3;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes15.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f282221d;

    public e(f fVar) {
        this.f282221d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f282221d;
        if (fVar.f282236q) {
            m2.e("MicroMsg.MusicFingerPrintRecorder", "tryStartNetscene clientid: %d but netscene is running.", Integer.valueOf(fVar.f282238s));
            return;
        }
        synchronized (fVar.f282226d) {
            f fVar2 = this.f282221d;
            int i16 = fVar2.f282227e;
            if (i16 <= 0) {
                return;
            }
            byte[] bArr = new byte[i16];
            System.arraycopy(fVar2.f282226d, 0, bArr, 0, i16);
            f fVar3 = this.f282221d;
            fVar3.f282227e = 0;
            long j16 = fVar3.f282229g;
            fVar3.f282236q = true;
            int i17 = fVar3.f282230h;
            int i18 = fVar3.f282228f;
            int i19 = fVar3.f282238s;
            boolean z16 = fVar3.f282237r;
            int i26 = fVar3.f282239t;
            n8.e().g(i17 == 367 ? new k(bArr, i18, j16, i19, z16, i26) : i17 == 408 ? new m(bArr, i18, j16, i19, z16, i26) : null);
        }
    }

    public String toString() {
        return super.toString() + "|tryStartNetscene";
    }
}
