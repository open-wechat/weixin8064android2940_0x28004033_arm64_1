package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes10.dex */
public final class u3 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMvTabFragment f143143a;

    public u3(MusicMvTabFragment musicMvTabFragment) {
        this.f143143a = musicMvTabFragment;
    }

    @Override // s65.o3
    public void a(int i16) {
    }

    @Override // s65.o3
    public void b(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "onLoadMoreBegin", null);
        MusicMvTabFragment musicMvTabFragment = this.f143143a;
        if (musicMvTabFragment.getHasMore()) {
            musicMvTabFragment.c(musicMvTabFragment.getMusic(), musicMvTabFragment.getKeyword());
        } else {
            musicMvTabFragment.getRlLayout().N(0);
        }
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        MusicMvTabFragment musicMvTabFragment = this.f143143a;
        if (musicMvTabFragment.getHasMore()) {
            return;
        }
        RefreshLoadMoreLayout.I(musicMvTabFragment.getRlLayout(), null, 1, null);
    }
}
