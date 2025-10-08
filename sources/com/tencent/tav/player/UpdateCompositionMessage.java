package com.tencent.tav.player;

/* loaded from: classes13.dex */
public class UpdateCompositionMessage {
    public final PlayerItem playerItem;
    public final OnCompositionUpdateListener updateListener;

    public UpdateCompositionMessage(PlayerItem playerItem, OnCompositionUpdateListener onCompositionUpdateListener) {
        this.playerItem = playerItem;
        this.updateListener = onCompositionUpdateListener;
    }
}
