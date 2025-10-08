package wk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r f392615d;

    public q(r rVar) {
        this.f392615d = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.MMAudioRecorder", "auto stop Timer", null);
        this.f392615d.d();
    }
}
