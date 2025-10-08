package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n9 f120088d = new n9();

    public n9() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(dx0.j.CTRL_INDEX, "\u5f3a\u5316\u6d41\u5feb\u5212\u64ad\u653e\u8fdb\u5ea6\u9608\u503c(\u6beb\u79d2)", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_enhance_fast_slip_time_threshold, false, 2, null);
        aVar.a("FINDER_ENHANCE_FAST_SLIP_TIME_THRESHOLD", ph5.c0.i(Integer.valueOf(dx0.j.CTRL_INDEX), 3000), ph5.c0.i("1400ms", "3000ms"));
        return aVar;
    }
}
