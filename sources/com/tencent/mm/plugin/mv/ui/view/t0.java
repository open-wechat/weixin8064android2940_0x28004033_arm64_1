package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes10.dex */
public final class t0 extends androidx.recyclerview.widget.r2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143131a;

    public t0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143131a = musicMVCardChooseView;
    }

    @Override // androidx.recyclerview.widget.r2
    public boolean a(int i16, int i17) {
        int i18 = MusicMVCardChooseView.f142803u1;
        if (this.f143131a.h()) {
            return false;
        }
        MusicMVCardChooseView musicMVCardChooseView = this.f143131a;
        if (musicMVCardChooseView.D) {
            return false;
        }
        if (i17 > 8000 && musicMVCardChooseView.f142822r1) {
            MusicMVCardChooseView.j(musicMVCardChooseView, false, null, null, 6, null);
            return false;
        }
        if (i17 >= -8000 || musicMVCardChooseView.f142822r1) {
            return false;
        }
        MusicMVCardChooseView.j(musicMVCardChooseView, true, null, null, 6, null);
        return false;
    }
}
