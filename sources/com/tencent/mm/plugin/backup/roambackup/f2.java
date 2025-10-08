package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.mm_foundation.DartServiceCallerApi;

/* loaded from: classes.dex */
public final class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f2 f87188d = new f2();

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MM.RoamBackup.RoamServiceInitializer", "call dart service", null);
        DartServiceCallerApi dartServiceCallerApi = ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).f388h;
        if (dartServiceCallerApi != null) {
            dartServiceCallerApi.flutterBackupInitModel(e2.f87168d);
        }
    }
}
