package oa3;

import com.tencent.mm.plugin.music.ui.view.MusicPlayerLyricView;

/* loaded from: classes12.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicPlayerLyricView f317536d;

    public n(MusicPlayerLyricView musicPlayerLyricView) {
        this.f317536d = musicPlayerLyricView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MusicPlayerLyricView musicPlayerLyricView = this.f317536d;
        if (musicPlayerLyricView.g() && musicPlayerLyricView.F) {
            musicPlayerLyricView.F = false;
            musicPlayerLyricView.j(musicPlayerLyricView.E, musicPlayerLyricView.f142012o);
        }
    }
}
