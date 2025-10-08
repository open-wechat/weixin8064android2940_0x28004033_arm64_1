package q31;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f332861d;

    public d(f fVar) {
        this.f332861d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        f fVar;
        if (this.f332861d.a() || this.f332861d.b()) {
            return;
        }
        if (!((HashMap) this.f332861d.f332864b).isEmpty()) {
            Iterator it = ((HashMap) this.f332861d.f332864b).entrySet().iterator();
            while (it.hasNext()) {
                b bVar = (b) ((Map.Entry) it.next()).getValue();
                if (bVar.f332833b) {
                    this.f332861d.f332865c.c(bVar.f332832a, bVar.f332835d, bVar.f332834c, bVar.a());
                }
            }
            byte[] bArrA = this.f332861d.f332865c.a();
            if (bArrA == null) {
                m2.e("MicroMsg.GameRecordAudioLogic", "[hilive] getData fail", null);
                return;
            }
            float f16 = r1.f332868f / r1.f332867e;
            this.f332861d.getClass();
            for (int i16 = 0; i16 < bArrA.length; i16 += 2) {
                short s16 = (short) (((short) (((bArrA[r3] << 8) | (bArrA[i16] & 255)) & 65535)) * f16);
                bArrA[i16] = (byte) (s16 & 255);
                bArrA[i16 + 1] = (byte) ((s16 >> 8) & 255);
            }
            this.f332861d.getClass();
            wk.c cVar = this.f332861d.f332873k;
            if (cVar != null) {
                cVar.b(bArrA, bArrA.length);
            }
        }
        f fVar2 = this.f332861d;
        if (fVar2.f332871i == 0) {
            fVar2.f332871i = SystemClock.uptimeMillis();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (true) {
            fVar = this.f332861d;
            long j16 = fVar.f332871i;
            if (j16 >= jUptimeMillis) {
                break;
            } else {
                fVar.f332871i = j16 + 40;
            }
        }
        if (fVar.a() || this.f332861d.b()) {
            return;
        }
        u0 u0Var = t0.f344539d;
        f fVar3 = this.f332861d;
        ((t0) u0Var).k(fVar3.f332872j, fVar3.f332871i - jUptimeMillis, fVar3.f332863a);
    }
}
