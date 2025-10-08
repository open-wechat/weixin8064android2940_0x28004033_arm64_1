package com.tencent.luggage.sdk.jsapi.component.webaudio;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f29092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f29093e;

    public h(i iVar, String str, long j16) {
        this.f29093e = iVar;
        this.f29092d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f29093e.f29096c.wxAudioNative.update(this.f29092d);
    }
}
