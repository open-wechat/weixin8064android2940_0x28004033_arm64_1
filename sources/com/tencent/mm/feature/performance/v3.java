package com.tencent.mm.feature.performance;

import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerTracker;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class v3 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((TPThumbPlayerTracker) ((Map.Entry) obj).getValue()).trackMs), Long.valueOf(((TPThumbPlayerTracker) ((Map.Entry) obj2).getValue()).trackMs));
    }
}
