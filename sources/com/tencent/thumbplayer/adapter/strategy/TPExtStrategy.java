package com.tencent.thumbplayer.adapter.strategy;

import android.text.TextUtils;
import com.tencent.thumbplayer.adapter.TPPlaybackInfo;
import com.tencent.thumbplayer.adapter.strategy.model.TPStrategyConfig;
import com.tencent.thumbplayer.adapter.strategy.model.TPStrategyContext;
import com.tencent.thumbplayer.utils.TPLogUtil;

/* loaded from: classes14.dex */
public class TPExtStrategy extends TPBaseStrategy {
    private static final String TAG = "TPThumbPlayer[TPExtStrategy.java]";
    private int mCurId;
    private int[] mPlayerList;

    public TPExtStrategy(TPStrategyConfig tPStrategyConfig) {
        super(tPStrategyConfig);
        this.mCurId = 0;
        int[] playerList = tPStrategyConfig.getPlayerList();
        this.mPlayerList = playerList;
        if (playerList == null || playerList.length == 0) {
            this.mPlayerList = new int[1];
        }
    }

    private boolean isUseSoftDec(String str) {
        return TextUtils.equals(str, "hd") || TextUtils.equals(str, "sd") || TextUtils.equals(str, "msd");
    }

    @Override // com.tencent.thumbplayer.adapter.strategy.TPBaseStrategy, com.tencent.thumbplayer.adapter.strategy.ITPStrategy
    public int[] strategyForDec() {
        int[] iArr = {-1};
        int i16 = this.mCurId;
        int[] iArr2 = this.mPlayerList;
        if (i16 >= iArr2.length) {
            TPLogUtil.i(TAG, "strategyForDec error, decType:" + iArr[0]);
            return iArr;
        }
        int i17 = iArr2[i16];
        if (i17 == 1 || i17 == 2) {
            iArr[0] = 102;
        } else if (i17 == 3) {
            iArr[0] = 101;
        }
        TPLogUtil.i(TAG, "strategyForDec, decType:" + iArr[0]);
        return iArr;
    }

    @Override // com.tencent.thumbplayer.adapter.strategy.TPBaseStrategy, com.tencent.thumbplayer.adapter.strategy.ITPStrategy
    public int strategyForOpen(TPPlaybackInfo tPPlaybackInfo) {
        int[] iArr = this.mPlayerList;
        int length = iArr.length;
        int i16 = this.mCurId;
        int i17 = length > i16 ? iArr[i16] : 0;
        int i18 = (!(i17 == 2 || i17 == 3) || isThumbPlayerEnable(tPPlaybackInfo)) ? i17 : 0;
        TPLogUtil.i(TAG, "strategyForOpen, playerType:" + i18);
        return i18;
    }

    @Override // com.tencent.thumbplayer.adapter.strategy.TPBaseStrategy, com.tencent.thumbplayer.adapter.strategy.ITPStrategy
    public int strategyForRetry(TPPlaybackInfo tPPlaybackInfo, TPStrategyContext tPStrategyContext) {
        int i16;
        if (tPStrategyContext != null && tPStrategyContext.getPlayerType() == 0) {
            return strategyForOpen(tPPlaybackInfo);
        }
        int[] iArr = this.mPlayerList;
        int length = iArr.length - 1;
        int i17 = this.mCurId;
        if (length > i17) {
            int i18 = i17 + 1;
            this.mCurId = i18;
            i16 = iArr[i18];
        } else {
            i16 = 0;
        }
        int i19 = (!(i16 == 2 || i16 == 3) || isThumbPlayerEnable(tPPlaybackInfo)) ? i16 : 0;
        TPLogUtil.i(TAG, "strategyForRetry, playerType:" + i19);
        return i19;
    }
}
