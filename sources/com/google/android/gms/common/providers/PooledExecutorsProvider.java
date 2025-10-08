package com.google.android.gms.common.providers;

import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes11.dex */
public class PooledExecutorsProvider {
    private static PooledExecutorFactory zzvs;

    public interface PooledExecutorFactory {
        ScheduledExecutorService newSingleThreadScheduledExecutor();
    }

    private PooledExecutorsProvider() {
    }

    public static PooledExecutorFactory createDefaultFactory() {
        return new zza();
    }

    public static synchronized PooledExecutorFactory getInstance() {
        if (zzvs == null) {
            zzvs = createDefaultFactory();
        }
        return zzvs;
    }

    public static synchronized void setInstance(PooledExecutorFactory pooledExecutorFactory) {
        PooledExecutorFactory pooledExecutorFactory2 = zzvs;
        zzvs = pooledExecutorFactory;
    }
}
