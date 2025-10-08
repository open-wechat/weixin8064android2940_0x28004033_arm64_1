package wk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f392590d;

    public o(t tVar) {
        this.f392590d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.MMAudioRecorder", "start to wait pcmrecorder stop, markStop: %s", Boolean.valueOf(this.f392590d.f392656k));
        Object obj = t.f392645y;
        synchronized (obj) {
            try {
                obj.wait(300L);
            } catch (Exception e16) {
                m2.n("MicroMsg.MMAudioRecorder", e16, "", new Object[0]);
            }
        }
        synchronized (t.f392644x) {
            m2.j("MicroMsg.MMAudioRecorder", "wait pcmrecorder stop, timeout, mPcmRecorder: %s", this.f392590d.f392661p);
            w wVar = this.f392590d.f392661p;
            if (wVar != null) {
                try {
                    wVar.l();
                    t tVar = this.f392590d;
                    tVar.f392661p.f392697y = null;
                    tVar.f392661p = null;
                } catch (Exception e17) {
                    m2.n("MicroMsg.MMAudioRecorder", e17, "", new Object[0]);
                }
            }
        }
        m2.j("MicroMsg.MMAudioRecorder", "finish to pcmrecorder stop, markStop: %s", Boolean.valueOf(this.f392590d.f392656k));
    }
}
