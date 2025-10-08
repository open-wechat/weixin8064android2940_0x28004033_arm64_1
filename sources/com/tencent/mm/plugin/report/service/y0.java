package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final y0 f148996d = new y0();

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.UserDataOperationReporter", "save", null);
        try {
            ((r4) ((oh5.n) c1.f148821b).getValue()).D("userdatalistitem", c1.f148820a.d().toByteArray());
        } catch (Exception unused) {
        }
    }
}
