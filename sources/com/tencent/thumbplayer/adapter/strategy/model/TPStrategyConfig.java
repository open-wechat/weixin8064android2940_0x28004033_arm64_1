package com.tencent.thumbplayer.adapter.strategy.model;

import com.tencent.thumbplayer.adapter.TPPlaybackParams;
import com.tencent.thumbplayer.adapter.strategy.utils.TPStrategyUtils;
import com.tencent.thumbplayer.api.TPOptionalParam;

/* loaded from: classes14.dex */
public class TPStrategyConfig {
    int decStrategy;
    boolean mIsExtPlayerList;
    int[] mPlayerList;
    int playerStrategy;

    public TPStrategyConfig(TPPlaybackParams tPPlaybackParams) {
        this.mIsExtPlayerList = false;
        this.decStrategy = 2;
        this.playerStrategy = 2;
        if (TPStrategyUtils.isTVPlatform()) {
            this.playerStrategy = 4;
            this.decStrategy = 2;
        }
        if (tPPlaybackParams == null) {
            return;
        }
        TPOptionalParam optionalParam = tPPlaybackParams.getOptionalParam(210);
        if (optionalParam != null && optionalParam.getParamType() == 4) {
            this.mPlayerList = optionalParam.getParamQueueInt().queueValue;
            this.mIsExtPlayerList = true;
            return;
        }
        TPOptionalParam optionalParam2 = tPPlaybackParams.getOptionalParam(202);
        if (optionalParam2 != null && optionalParam2.getParamType() == 2 && isPlayerStrategyVaild(optionalParam2.getParamLong().value)) {
            this.playerStrategy = (int) optionalParam2.getParamLong().value;
        }
        TPOptionalParam optionalParam3 = tPPlaybackParams.getOptionalParam(203);
        if (optionalParam3 != null && optionalParam3.getParamType() == 2 && isDecStrategyVaild(optionalParam3.getParamLong().value)) {
            this.decStrategy = (int) optionalParam3.getParamLong().value;
        }
        checkParamsIllegal(this.playerStrategy, this.decStrategy);
    }

    private void checkParamsIllegal(int i16, int i17) {
        if (i16 == 3 && i17 == 3) {
            throw new IllegalArgumentException("can not soft with systemplayer");
        }
    }

    private boolean isDecStrategyVaild(long j16) {
        return j16 > 0 && j16 < 5;
    }

    private boolean isPlayerStrategyVaild(long j16) {
        return j16 > 0 && j16 < 5;
    }

    public int getDecStrategy() {
        return this.decStrategy;
    }

    public int[] getPlayerList() {
        return this.mPlayerList;
    }

    public int getPlayerStrategy() {
        return this.playerStrategy;
    }

    public boolean isExtPlayerList() {
        return this.mIsExtPlayerList;
    }
}
