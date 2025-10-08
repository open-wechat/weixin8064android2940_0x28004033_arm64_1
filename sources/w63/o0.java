package w63;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o0 implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f389312a;

    public o0(w0 w0Var) {
        this.f389312a = w0Var;
    }

    @Override // w63.h
    public void a() {
        m2.j("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "onPcmReady", null);
        w0 w0Var = this.f389312a;
        if (w0Var.f389374p.f389237a != l.Initialized) {
            m2.s("MicroMsg.MMSightMediaCodecMP4MuxRecorder", "not MediaStatus.Initialized, maybe canceled by user", null);
        } else {
            w0Var.f389367i.f();
            this.f389312a.f389374p.a(l.Start);
        }
    }
}
