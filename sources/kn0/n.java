package kn0;

import com.tencent.mm.sdk.platformtools.m2;
import w63.e1;

/* loaded from: classes13.dex */
public class n implements w63.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f291646a;

    public n(s sVar) {
        this.f291646a = sVar;
    }

    @Override // w63.h
    public void a() {
        m2.j("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] onPcmReady", null);
        e1 e1Var = this.f291646a.f291704o;
        if (e1Var.f389237a == w63.l.Initialized) {
            e1Var.a(w63.l.Start);
            return;
        }
        m2.s("MicroMsg.Media.MediaCodecMP4MuxRecorder", "[" + hashCode() + "] not MediaStatus.Initialized, maybe canceled by user", null);
    }
}
