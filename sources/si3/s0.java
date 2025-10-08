package si3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final a f356627a;

    /* renamed from: b, reason: collision with root package name */
    public final String f356628b;

    /* renamed from: c, reason: collision with root package name */
    public final wk.w f356629c;

    /* renamed from: d, reason: collision with root package name */
    public di5.p f356630d;

    public s0(a audioConfig) {
        kotlin.jvm.internal.o.g(audioConfig, "audioConfig");
        this.f356627a = audioConfig;
        this.f356628b = "MicroMsg.RecordMaasTemplateAudioRecorder";
        wk.w wVar = new wk.w(audioConfig.f356515a, audioConfig.f356516b, 5);
        this.f356629c = wVar;
        wVar.e(1);
        wVar.f392685m = -19;
        wVar.f392697y = new r0(this);
        audioConfig.f356517c = wVar.f392680h;
    }

    public final void a(di5.p callback) throws IllegalStateException {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f356630d = callback;
        m2.j(this.f356628b, "start ret:" + this.f356629c.k(), null);
    }

    public final void b() {
        m2.j(this.f356628b, "stop ret:" + this.f356629c.l(), null);
        this.f356630d = null;
    }
}
