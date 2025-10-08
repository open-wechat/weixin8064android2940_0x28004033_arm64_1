package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class zo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final zo f120768d = new zo();

    public zo() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        s32.a aVar = new s32.a(60000L, "\u89c6\u9891\u9759\u9ed8\u64ad\u653e\u65f6\u957f\u9650\u5236");
        o32.g.d(aVar, iw1.d0.clicfg_finder_silent_play_limit_duration, false, 2, null);
        aVar.a("FINDER_SILENT_PLAY_LIMIT_TIME", ph5.c0.i(0L, 15000L, 60000L, 600000L), ph5.c0.i("\u65e0\u9650\u5236", "15s", "1min", "10min"));
        return aVar;
    }
}
