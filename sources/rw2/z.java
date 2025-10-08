package rw2;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f350365d;

    public z(b0 b0Var) {
        this.f350365d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!((HashMap) this.f350365d.f350299i).isEmpty()) {
            Iterator it = ((HashMap) this.f350365d.f350299i).entrySet().iterator();
            while (it.hasNext()) {
                q31.b bVar = (q31.b) ((Map.Entry) it.next()).getValue();
                if (bVar.f332833b) {
                    this.f350365d.f350300m.c(bVar.f332832a, bVar.f332835d, bVar.f332834c, bVar.a());
                }
            }
            byte[] bArrA = this.f350365d.f350300m.a();
            if (bArrA == null) {
                m2.e("MicroMsg.GameLiveAppbrandAudioMgrService", "[hilive] getData fail", null);
                return;
            }
            b0 b0Var = this.f350365d;
            float f16 = b0Var.f350305r / b0Var.f350304q;
            for (int i16 = 0; i16 < bArrA.length; i16 += 2) {
                short s16 = (short) (((short) (((bArrA[r5] << 8) | (bArrA[i16] & 255)) & 65535)) * f16);
                bArrA[i16] = (byte) (s16 & 255);
                bArrA[i16 + 1] = (byte) ((s16 >> 8) & 255);
            }
            if (((Boolean) ((oh5.n) ((j20.u) n0.c(j20.u.class)).f276171d).getValue()).booleanValue()) {
                try {
                    this.f350365d.f350302o.write(bArrA);
                } catch (IOException unused) {
                }
            }
            m0 m0Var = new m0((byte[]) bArrA.clone(), System.currentTimeMillis());
            b0 b0Var2 = this.f350365d;
            q3 q3Var = b0Var2.f350297g;
            if (q3Var != null) {
                q3Var.post(new y(b0Var2, m0Var));
            }
        }
        b0 b0Var3 = this.f350365d;
        if (b0Var3.f350301n == 0) {
            b0Var3.f350301n = SystemClock.uptimeMillis();
        }
        long j16 = 40;
        this.f350365d.f350301n += j16;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis > this.f350365d.f350301n) {
            m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "fix next update time, now:%d updateTime:%d", Long.valueOf(jUptimeMillis), Long.valueOf(this.f350365d.f350301n));
            this.f350365d.f350301n = jUptimeMillis + j16;
        }
        synchronized (this) {
            b0 b0Var4 = this.f350365d;
            q3 q3Var2 = b0Var4.f350296f;
            if (q3Var2 != null && !b0Var4.f350307t) {
                q3Var2.postAtTime(b0Var4.A, b0Var4.f350301n);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        b0 b0Var5 = this.f350365d;
        if (jCurrentTimeMillis2 - b0Var5.f350309v > 10000) {
            b0Var5.f350309v = System.currentTimeMillis();
            m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "send audio data, cost %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
