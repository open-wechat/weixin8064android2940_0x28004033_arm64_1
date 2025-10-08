package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class b2 extends com.tencent.matrix.lifecycle.h {
    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("MM.RoamBackup.RoamServiceInitializer", "Notify affroam app enter foreground", null);
        u.f87310a.d().b(true);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        m2.j("MM.RoamBackup.RoamServiceInitializer", "Notify affroam app exit foreground", null);
        u.f87310a.d().b(false);
    }
}
