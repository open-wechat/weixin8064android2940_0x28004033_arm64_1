package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;

/* loaded from: classes9.dex */
public final class x7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicMvSongInfoUIC f142723d;

    /* renamed from: e */
    public final /* synthetic */ View f142724e;

    public x7(MusicMvSongInfoUIC musicMvSongInfoUIC, View view) {
        this.f142723d = musicMvSongInfoUIC;
        this.f142724e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicMvSongInfoUIC.B3(this.f142723d, this.f142724e);
    }
}
