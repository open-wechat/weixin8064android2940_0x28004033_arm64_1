package com.google.android.gms.stats;

import com.google.android.gms.stats.WakeLock;
import com.tencent.wcdb.core.Database;

/* loaded from: classes11.dex */
final class zza implements WakeLock.Configuration {
    @Override // com.google.android.gms.stats.WakeLock.Configuration
    public final long getMaximumTimeout(String str, String str2) {
        return Database.DictDefaultMatchValue;
    }

    @Override // com.google.android.gms.stats.WakeLock.Configuration
    public final boolean isWorkChainsEnabled() {
        return false;
    }
}
