package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.pigeon.mm_foundation.DartServiceCallerApi;

/* loaded from: classes.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final a1 f87144d = new a1();

    @Override // java.lang.Runnable
    public final void run() {
        DartServiceCallerApi dartServiceCallerApi = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).f388h;
        if (dartServiceCallerApi != null) {
            dartServiceCallerApi.flutterBackupStopAllTask(z0.f87554d);
        }
    }
}
