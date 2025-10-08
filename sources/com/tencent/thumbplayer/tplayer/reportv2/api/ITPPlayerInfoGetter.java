package com.tencent.thumbplayer.tplayer.reportv2.api;

import com.tencent.thumbplayer.core.player.TPDynamicStatisticParams;
import com.tencent.thumbplayer.core.player.TPGeneralPlayFlowParams;

/* loaded from: classes15.dex */
public interface ITPPlayerInfoGetter {
    TPDynamicStatisticParams getDynamicStatisticParams(boolean z16);

    TPGeneralPlayFlowParams getGeneralPlayFlowParams();
}
