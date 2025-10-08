package com.tencent.mm.plugin.music.ui;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public class a implements com.tencent.mm.plugin.music.player.base.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FloatBallMusicLyricView f141906a;

    public a(FloatBallMusicLyricView floatBallMusicLyricView) {
        this.f141906a = floatBallMusicLyricView;
    }

    @Override // com.tencent.mm.plugin.music.player.base.k
    public void a(int i16, int i17) {
        if (i16 < 0 || i17 <= 0) {
            return;
        }
        FloatBallMusicLyricView floatBallMusicLyricView = this.f141906a;
        floatBallMusicLyricView.getClass();
        x3.h(new b(floatBallMusicLyricView, i16));
    }
}
