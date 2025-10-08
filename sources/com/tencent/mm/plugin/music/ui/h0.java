package com.tencent.mm.plugin.music.ui;

import android.content.res.Resources;
import com.tencent.mm.plugin.music.ui.MusicMainUI;

/* loaded from: classes9.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicMainUI.AnonymousClass4 f141924d;

    public h0(MusicMainUI.AnonymousClass4 anonymousClass4) {
        this.f141924d = anonymousClass4;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        MusicViewPager musicViewPager = MusicMainUI.this.f141889i;
        musicViewPager.setCurrentItem(musicViewPager.getCurrentItem() + 1);
    }
}
