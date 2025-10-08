package wk;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class o0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final q3 f392591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f392592e;

    public o0(p0 p0Var) {
        this.f392592e = p0Var;
        this.f392591d = new n0(this, p0Var);
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "SceneVoiceRecorder_record";
    }

    @Override // java.lang.Runnable
    public void run() {
        x3.l(this.f392592e.f392614t);
        m2.j("MicroMsg.SceneVoice.Recorder", "RecordStartRunnable begin run %s", Long.valueOf(Thread.currentThread().getId()));
        synchronized (this.f392592e) {
            m2.j("MicroMsg.SceneVoice.Recorder", "lock[%s] of runnable[%s]!", Long.valueOf(Thread.currentThread().getId()), this.f392592e);
            d dVar = this.f392592e.f392595a;
            if (dVar == null) {
                m2.e("MicroMsg.SceneVoice.Recorder", "Stop Record Failed recorder == null", null);
                return;
            }
            if (dVar != null) {
                String strVb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(v55.p.f378949j, this.f392592e.f392599e, true);
                m2.j("MicroMsg.SceneVoice.Recorder", "Thread Started Record, fullPath: %s, useSpeex: %s", strVb, Boolean.valueOf(this.f392592e.f392607m));
                if (!dVar.startRecord(strVb)) {
                    dw0.x0.b(this.f392592e.f392599e);
                    p0 p0Var = this.f392592e;
                    p0Var.f392599e = null;
                    p0Var.f392595a = null;
                    p0Var.l();
                    m2.e("MicroMsg.SceneVoice.Recorder", "Thread Start Record  Error fileName[" + this.f392592e.f392599e + "]", null);
                }
                p0 p0Var2 = this.f392592e;
                boolean z16 = x8.f182599a;
                p0Var2.f392604j = SystemClock.elapsedRealtime();
                m2.j("MicroMsg.SceneVoice.Recorder", "Thread Started Record fileName[" + this.f392592e.f392599e + "] time:" + (SystemClock.elapsedRealtime() - this.f392592e.f392603i), null);
            }
            this.f392591d.sendEmptyMessageDelayed(0, 1L);
        }
    }
}
