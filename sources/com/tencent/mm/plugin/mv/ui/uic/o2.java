package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;

/* loaded from: classes9.dex */
public final class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMainUIC f142524d;

    /* renamed from: e */
    public final /* synthetic */ boolean f142525e;

    public o2(MusicMvMainUIC musicMvMainUIC, boolean z16) {
        this.f142524d = musicMvMainUIC;
        this.f142525e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xa3.u uVar;
        MusicMvMainUIC musicMvMainUIC = this.f142524d;
        d74.c cVar = musicMvMainUIC.f142168p;
        if (cVar != null) {
            ((MultiMediaEffectVideoLayout) cVar).f();
        }
        musicMvMainUIC.G3().notifyItemRangeChanged(musicMvMainUIC.f142167o, 1, MusicMvMainUIC.f142158J);
        if (!ca3.t.g().a().i()) {
            if (musicMvMainUIC.f142170r || this.f142525e) {
                musicMvMainUIC.Q3(musicMvMainUIC.f142167o);
                db3.e eVar = (db3.e) ph5.n0.Y(musicMvMainUIC.f142162g, musicMvMainUIC.f142167o);
                if (eVar != null && (uVar = eVar.f209781d) != null) {
                    uVar.f421986w = 0L;
                    uVar.f421987x = 0L;
                }
                if (!iv0.m.c()) {
                    Intent intent = musicMvMainUIC.getActivity().getIntent();
                    if (intent != null ? intent.getBooleanExtra("key_music_stop_or_complete", false) : false) {
                        iv0.m.i(iv0.m.b());
                    } else {
                        iv0.m.g();
                    }
                }
            } else {
                d74.c cVar2 = musicMvMainUIC.f142168p;
                if (cVar2 != null) {
                    cVar2.setPauseOnVideoPlay(true);
                }
            }
        }
        musicMvMainUIC.f142170r = false;
    }
}
