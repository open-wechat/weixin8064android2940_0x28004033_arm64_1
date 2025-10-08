package kn0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f291629d;

    public f(s sVar) {
        this.f291629d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "frame to stop timeout", null);
        s sVar = this.f291629d;
        sVar.f291704o.f389237a = w63.l.WaitStop;
        om0.k kVar = sVar.I;
        d dVar = new d(this);
        kVar.getClass();
        kVar.d(new om0.h(dVar));
    }
}
