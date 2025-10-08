package com.tencent.mm.plugin.music.ui;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.music.ui.MusicMainUI;

/* loaded from: classes9.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicPlayerEvent f141912d;

    /* renamed from: e */
    public final /* synthetic */ MusicMainUI.AnonymousClass4 f141913e;

    public c0(MusicMainUI.AnonymousClass4 anonymousClass4, MusicPlayerEvent musicPlayerEvent) {
        this.f141913e = anonymousClass4;
        this.f141912d = musicPlayerEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = this.f141912d.f51857g.f213155a;
        MusicMainUI.AnonymousClass4 anonymousClass4 = this.f141913e;
        if (i16 == 0 && ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21337c != 2) {
            MusicMainUI musicMainUI = MusicMainUI.this;
            musicMainUI.f141889i.setAdapter(musicMainUI.f141891n);
            MusicMainUI.this.f141889i.setCurrentItem(((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21338d + 100000);
        }
        MusicMainUI musicMainUI2 = MusicMainUI.this;
        int i17 = MusicMainUI.f141884J;
        musicMainUI2.N6();
    }
}
