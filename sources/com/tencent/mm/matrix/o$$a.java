package com.tencent.mm.matrix;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final /* synthetic */ class o$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (a3.q()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1699L, 3L, 1L);
        } else if (a3.m()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1699L, 4L, 1L);
        } else if (a3.v()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1699L, 5L, 1L);
        }
    }
}
