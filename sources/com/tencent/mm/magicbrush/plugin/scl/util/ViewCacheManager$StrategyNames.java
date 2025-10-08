package com.tencent.mm.magicbrush.plugin.scl.util;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0005\u0010\u0004\u00a8\u0006\b"}, d2 = {"com/tencent/mm/magicbrush/plugin/scl/util/ViewCacheManager$StrategyNames", "", "", "LRU_CACHE", "Ljava/lang/String;", "COUNTDOWN_CACHE", "<init>", "()V", "mb-plugin-scl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ViewCacheManager$StrategyNames {
    public static final String COUNTDOWN_CACHE = "countdown_cache";
    public static final ViewCacheManager$StrategyNames INSTANCE = new ViewCacheManager$StrategyNames();
    public static final String LRU_CACHE = "lru_cache";

    private ViewCacheManager$StrategyNames() {
    }
}
