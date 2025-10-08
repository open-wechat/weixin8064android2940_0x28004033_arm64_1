package q24;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final q3 f332719d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f332720e;

    public v(w wVar) {
        this.f332720e = wVar;
        this.f332719d = new u(this, wVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f332720e;
        if (wVar.f332722a == null) {
            m2.e("MicroMsg.VoiceRemindRecorder", "Stop Record Failed recorder == null", null);
            return;
        }
        synchronized (wVar) {
            try {
                w wVar2 = this.f332720e;
                if (!wVar2.f332722a.startRecord(r.b(wVar2.f332725d, true))) {
                    r.a(this.f332720e.f332725d);
                    w wVar3 = this.f332720e;
                    wVar3.f332725d = null;
                    wVar3.f332722a = null;
                }
                this.f332720e.f332726e = SystemClock.elapsedRealtime();
                String str = this.f332720e.f332725d;
                SystemClock.elapsedRealtime();
            } catch (Throwable th6) {
                throw th6;
            }
        }
        this.f332719d.sendEmptyMessageDelayed(0, 1L);
    }
}
