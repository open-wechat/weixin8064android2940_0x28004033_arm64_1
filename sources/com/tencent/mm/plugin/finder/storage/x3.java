package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x3 f120633d = new x3();

    public x3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(0.125f, "\u97f3\u91cf\u589e\u957f\u901f\u5ea6");
        o32.g.d(dVar, iw1.c0.clicfg_finder_audio_volume_change_speed, false, 2, null);
        dVar.a("FINDER_AUDIO_VOLUME_CHANGE_SPEED", ph5.c0.i(Float.valueOf(0.0f), Float.valueOf(0.125f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.75f)), ph5.c0.i("0", "0.125", "0.25", "0.5", "0.75"));
        return dVar;
    }
}
