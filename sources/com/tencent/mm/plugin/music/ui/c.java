package com.tencent.mm.plugin.music.ui;

import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.music.ui.FloatBallMusicLyricView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import da3.o2;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPlayerEvent f141910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FloatBallMusicLyricView.AnonymousClass3 f141911e;

    public c(FloatBallMusicLyricView.AnonymousClass3 anonymousClass3, MusicPlayerEvent musicPlayerEvent) {
        this.f141911e = anonymousClass3;
        this.f141910d = musicPlayerEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        FloatBallMusicLyricView floatBallMusicLyricView = FloatBallMusicLyricView.this;
        String str = this.f141910d.f51857g.f213157c;
        int i16 = FloatBallMusicLyricView.f141849i;
        floatBallMusicLyricView.getClass();
        if (x8.K0(o2.da().x0(str).field_songHAlbumUrl)) {
            m2.e("MicroMsg.FloatBallMusicLyricView", "updateLyric, should not be empty", null);
        } else {
            floatBallMusicLyricView.f141851e.setVisibility(8);
        }
    }
}
