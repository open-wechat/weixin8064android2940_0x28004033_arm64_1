package com.tencent.mm.live.core.core.player;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveErrorReportStruct;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.f0;
import ub5.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/live/core/core/player/FinderNewLivePlayerDetector;", "Lcom/tencent/mm/live/core/core/player/FinderPageExitPlayerDetector;", "<init>", "()V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderNewLivePlayerDetector extends FinderPageExitPlayerDetector {
    @Override // com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector, com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public String g() {
        return "FinderNewLivePlayerDetector";
    }

    @Override // com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector, com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public int j() {
        return 100;
    }

    @Override // com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector, com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public boolean m() {
        return true;
    }

    @Override // com.tencent.mm.live.core.core.player.FinderPageExitPlayerDetector, com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public void o(Map leaks) {
        o.g(leaks, "leaks");
    }

    @Override // com.tencent.plugin.finder.detector.api.detect.FinderEventDetector, com.tencent.plugin.finder.detector.api.detect.BaseEventDetector
    public Object q(a aVar, Map.Entry entry, FinderLiveErrorReportStruct finderLiveErrorReportStruct, Continuation continuation) {
        String str = z.f182616a;
        return f0.f319900a;
    }
}
