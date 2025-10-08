package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f144228d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(Math.random() < 1.0d / ((double) pg.a.c(iw1.c0.clicfg_matrix_biz_memory_stat_enable_pss_stat, -1L)));
    }
}
