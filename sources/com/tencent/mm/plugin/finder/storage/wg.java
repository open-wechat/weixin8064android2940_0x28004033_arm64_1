package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class wg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final wg f120608d = new wg();

    public wg() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u65b0\u7248TaskMerge", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_new_task_merge, false, 2, null);
        aVar.a("FINDER_NEW_TASK_MERGE_ENABLE", ph5.c0.i(0, 1), ph5.c0.i("0", "1"));
        return aVar;
    }
}
