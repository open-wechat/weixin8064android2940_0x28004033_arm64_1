package com.tencent.thumbplayer.adapter.strategy.model;

/* loaded from: classes14.dex */
public class TPStrategyContext {
    private String definition;
    private int errorCode;
    private int errorType;
    int lastPlayerType;

    public TPStrategyContext(int i16, int i17, int i18, String str) {
        this.errorCode = i18;
        this.errorType = i17;
        this.lastPlayerType = i16;
        this.definition = str;
    }

    public String getDefinition() {
        return this.definition;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getErrorType() {
        return this.errorType;
    }

    public int getPlayerType() {
        return this.lastPlayerType;
    }
}
