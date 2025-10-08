package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public class y implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f93030a;

    public y(EmojiCustomUI emojiCustomUI, i40.d0 d0Var) {
        this.f93030a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "openLiteApp fail %s.", this.f93030a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiCustomUI", "openLiteApp success %s.", this.f93030a.f266620a);
    }
}
