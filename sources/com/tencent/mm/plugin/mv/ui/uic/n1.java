package com.tencent.mm.plugin.mv.ui.uic;

import android.os.SystemClock;
import com.tencent.mm.plugin.mv.ui.view.MusicMvLyricView;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.vh4;

/* loaded from: classes13.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f142510d;

    public n1(s1 s1Var) {
        this.f142510d = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s1 s1Var = this.f142510d;
        MusicMvLyricView musicMvLyricViewE3 = s1Var.E3();
        if (musicMvLyricViewE3 != null) {
            ah0.v.V(new com.tencent.mm.plugin.mv.ui.view.i3(musicMvLyricViewE3, s1Var.f142606o, false));
        }
        MusicMvLyricView musicMvLyricViewE32 = s1Var.E3();
        if (musicMvLyricViewE32 != null) {
            musicMvLyricViewE32.setVisibility(0);
        }
        MusicMvLyricView musicMvLyricViewE33 = s1Var.E3();
        if (musicMvLyricViewE33 != null) {
            musicMvLyricViewE33.animate().cancel();
            musicMvLyricViewE33.animate().alpha(1.0f).start();
        }
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s1Var.getActivity(), 7, vh4.class);
        Integer numValueOf = vh4Var != null ? Integer.valueOf(vh4Var.f412537t + 1) : null;
        vh4 vh4Var2 = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(s1Var.getActivity(), 7, vh4.class);
        if (vh4Var2 != null) {
            vh4Var2.f412537t = numValueOf.intValue();
        }
        boolean z16 = x8.f182599a;
        s1Var.f142610s = SystemClock.elapsedRealtime();
    }
}
