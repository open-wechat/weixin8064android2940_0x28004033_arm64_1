package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y3 f120686d = new y3();

    public y3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(0.45f, "\u97f3\u91cf\u63a7\u5236\u9608\u503c");
        o32.g.d(dVar, iw1.c0.clicfg_finder_audio_volume_change_threshold, false, 2, null);
        dVar.a("FINDER_AUDIO_VOLUME_CHANGE_THRESHOLD", ph5.c0.i(Float.valueOf(0.0f), Float.valueOf(0.1f), Float.valueOf(0.3f), Float.valueOf(0.45f), Float.valueOf(0.5f), Float.valueOf(0.6f), Float.valueOf(0.7f), Float.valueOf(1.0f)), ph5.c0.i("0", "0.1", "0.3", "0.45", "0.5", "0.6", "0.7", "1"));
        return dVar;
    }
}
