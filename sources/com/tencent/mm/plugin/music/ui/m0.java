package com.tencent.mm.plugin.music.ui;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public class m0 implements com.tencent.mm.plugin.music.player.base.k {

    /* renamed from: a */
    public final /* synthetic */ MusicMainUI f141950a;

    public m0(MusicMainUI musicMainUI) {
        this.f141950a = musicMainUI;
    }

    @Override // com.tencent.mm.plugin.music.player.base.k
    public void a(int i16, int i17) {
        MusicMainUI musicMainUI = this.f141950a;
        w wVar = musicMainUI.f141891n;
        if (wVar == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.s("MicroMsg.Music.MusicMainUI", "pager is null, return", null);
            return;
        }
        if (musicMainUI.f141895r == 1 && !musicMainUI.f141897t) {
            long jCurrentTimeMillis = (long) ((System.currentTimeMillis() - musicMainUI.getIntent().getLongExtra("music_player_beg_time", 0L)) + (musicMainUI.getIntent().getFloatExtra("key_offset", 0.0f) * 1000.0f));
            if (jCurrentTimeMillis >= 0) {
                w wVar2 = musicMainUI.f141891n;
                wVar2.getClass();
                x3.h(new q(wVar2, musicMainUI.f141889i.getCurrentItem(), jCurrentTimeMillis + 200));
            }
        } else if (i16 >= 0 && i17 > 0) {
            x3.h(new q(wVar, musicMainUI.f141889i.getCurrentItem(), i16));
        }
        Message message = new Message();
        message.what = 1;
        musicMainUI.I.sendMessage(message);
    }
}
