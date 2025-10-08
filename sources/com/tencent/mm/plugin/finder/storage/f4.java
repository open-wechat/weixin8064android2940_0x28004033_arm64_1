package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f4 f119619d = new f4();

    public f4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u89c6\u9891\u5168\u5c40\u7eed\u64ad\u5934\u90e8\u9608\u503cs", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_auto_seek_head_threshold, false, 2, null);
        aVar.a("FINDER_AUTO_SEEK_HEAD_THRESHOLD", ph5.c0.i(0, 10, 15), ph5.c0.i("0s", "10s", "15s"));
        return aVar;
    }
}
