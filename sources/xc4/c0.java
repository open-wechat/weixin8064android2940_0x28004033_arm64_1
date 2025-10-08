package xc4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class c0 extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public final q3 f422386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f422387e;

    public c0(d0 d0Var) {
        this.f422387e = d0Var;
        this.f422386d = new b0(this, d0Var);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        d0 d0Var = this.f422387e;
        if (d0Var.f422391a == null) {
            m2.e("MicroMsg.VoicePrintRecoder", "Stop Record Failed recorder == null", null);
            return;
        }
        synchronized (d0Var) {
            String strA = u.a(this.f422387e.f422392b, true);
            this.f422387e.getClass();
            this.f422387e.f422396f.B(true);
            if (this.f422387e.f422391a.startRecord(strA)) {
                a0 a0Var = this.f422387e.f422397g;
                if (a0Var != null) {
                    a0Var.getClass();
                }
                this.f422387e.f422393c = SystemClock.elapsedRealtime();
                String str = this.f422387e.f422392b;
                this.f422386d.sendEmptyMessageDelayed(0, 1L);
                return;
            }
            d0 d0Var2 = this.f422387e;
            d0Var2.f422392b = null;
            d0Var2.f422391a.stopRecord();
            d0 d0Var3 = this.f422387e;
            d0Var3.f422391a = null;
            d0Var3.f422396f.B(true);
            a0 a0Var2 = this.f422387e.f422397g;
            if (a0Var2 != null) {
                ((com.tencent.mm.plugin.voiceprint.ui.a) a0Var2).a();
            }
        }
    }
}
