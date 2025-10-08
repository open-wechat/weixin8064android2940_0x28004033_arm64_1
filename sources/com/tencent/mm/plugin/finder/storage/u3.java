package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u3 f120482d = new u3();

    public u3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(10, "\u97f3\u4e50\u805a\u5408\u9875\u53d1\u89c6\u9891\u52a0\u8f7d\u97f3\u8f68\u7684\u8d85\u65f6", null);
        aVar.a("FINDER_AUDIO_TRACK_LOAD_TIMEOUT", ph5.c0.i(5, 20), ph5.c0.i("5s", "20s"));
        aVar.b("FinderAudioTrackLoadDuration");
        return aVar;
    }
}
