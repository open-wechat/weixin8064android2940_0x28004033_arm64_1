package jq3;

import com.google.android.gms.gcm.Task;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qafpapi.QAFPNative;
import rg0.j1;

/* loaded from: classes15.dex */
public class c implements wk.v {

    /* renamed from: a */
    public final /* synthetic */ f f282210a;

    public c(f fVar) {
        this.f282210a = fVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
    }

    @Override // wk.c
    public void b(byte[] bArr, int i16) {
        f fVar;
        eo.j jVar = new eo.j();
        synchronized (this.f282210a.f282233n) {
            if (this.f282210a.f282230h == 408) {
                QAFPNative.QAFPProcessTV(bArr, i16);
            } else {
                QAFPNative.QAFPProcess(bArr, i16);
            }
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f282210a.f282241v;
        jVar.a();
        if (jCurrentTimeMillis > (this.f282210a.f282242w * 3000) + 4000) {
            byte[] bArr2 = new byte[Task.EXTRAS_LIMIT_BYTES];
            eo.j jVar2 = new eo.j();
            int iQAFPGetAudioFingerPrintTV = this.f282210a.f282230h == 408 ? QAFPNative.QAFPGetAudioFingerPrintTV(bArr2) : QAFPNative.QAFPGetAudioFingerPrint(bArr2);
            int i17 = this.f282210a.f282238s;
            jVar2.a();
            if (iQAFPGetAudioFingerPrintTV >= 10240 || iQAFPGetAudioFingerPrintTV <= 0) {
                m2.e("MicroMsg.MusicFingerPrintRecorder", "QAFPGetAudioFingerPrint clientid:%d  out ret:%d  !stop record now", Integer.valueOf(this.f282210a.f282238s), Integer.valueOf(iQAFPGetAudioFingerPrintTV));
                this.f282210a.b();
                return;
            }
            synchronized (this.f282210a.f282226d) {
                System.arraycopy(bArr2, 0, this.f282210a.f282226d, 0, iQAFPGetAudioFingerPrintTV);
                fVar = this.f282210a;
                fVar.f282227e = iQAFPGetAudioFingerPrintTV;
                fVar.f282237r = fVar.f282242w >= 3;
                fVar.f282228f = (int) (jCurrentTimeMillis / 1000);
            }
            j1.e().j(new e(fVar));
            this.f282210a.f282242w++;
        }
        f fVar2 = this.f282210a;
        if (fVar2.f282237r) {
            m2.s("MicroMsg.MusicFingerPrintRecorder", "client:%d stop now! duration:%d  ", Integer.valueOf(fVar2.f282238s), Long.valueOf(jCurrentTimeMillis));
            this.f282210a.b();
        }
    }
}
