package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes9.dex */
public final class t7 implements com.tencent.mm.plugin.music.player.base.k {

    /* renamed from: a */
    public final /* synthetic */ MusicMvSongInfoUIC f142653a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f142654b;

    public t7(MusicMvSongInfoUIC musicMvSongInfoUIC, AppCompatActivity appCompatActivity) {
        this.f142653a = musicMvSongInfoUIC;
        this.f142654b = appCompatActivity;
    }

    @Override // com.tencent.mm.plugin.music.player.base.k
    public final void a(int i16, int i17) {
        ah0.v.V(new s7(i16, i17, this.f142653a, this.f142654b));
    }
}
