package com.tencent.mm.plugin.report.service;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f148977d = new t0();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            c1 c1Var = c1.f148820a;
            c1.b(c1Var, c1Var.d());
        } catch (Exception e16) {
            m2.n("MicroMsg.UserDataOperationReporter", e16, null, new Object[0]);
        }
    }
}
