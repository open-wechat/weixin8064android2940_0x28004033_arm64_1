package kn0;

import com.tencent.mm.sdk.platformtools.m2;
import w63.e1;

/* loaded from: classes13.dex */
public class y implements w63.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f291718a;

    public y(c0 c0Var) {
        this.f291718a = c0Var;
    }

    @Override // w63.h
    public void a() {
        m2.j("MicroMsg.Media.X264MP4MuxRecorder", "onPcmReady", null);
        e1 e1Var = this.f291718a.f291615p;
        if (e1Var.f389237a != w63.l.Initialized) {
            m2.s("MicroMsg.Media.X264MP4MuxRecorder", "not MediaStatus.Initialized, maybe canceled by user", null);
        } else {
            e1Var.a(w63.l.Start);
        }
    }
}
