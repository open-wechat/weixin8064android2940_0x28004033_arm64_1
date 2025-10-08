package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import wq4.vh4;

/* loaded from: classes13.dex */
public final class f3 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricView f143024d;

    public f3(MusicMvLyricView musicMvLyricView) {
        this.f143024d = musicMvLyricView;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        if (i16 < 0 && i16 >= wxRecyclerAdapter.getItemCount()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicMvCommentView", "invalid position:" + i16, null);
            return;
        }
        long j16 = ((w2) wxRecyclerAdapter.getData().get(i16)).f143161d.f143149d;
        int duration = ca3.t.g().a().getDuration();
        if (j16 >= duration) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicMvCommentView", "invalid time, position:" + i16 + ", currentPosTime:" + j16 + ", duration:" + duration, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "onItemClick position:" + i16, null);
        MusicMvLyricView musicMvLyricView = this.f143024d;
        musicMvLyricView.f142884v = true;
        musicMvLyricView.f();
        musicMvLyricView.setShowLyricPrelude(false);
        musicMvLyricView.c(musicMvLyricView.f142883u, i16);
        musicMvLyricView.f142888z = true;
        z2 eventListener = musicMvLyricView.getEventListener();
        if (eventListener != null) {
            com.tencent.mm.plugin.mv.ui.uic.j1 j1Var = (com.tencent.mm.plugin.mv.ui.uic.j1) eventListener;
            int i17 = (int) ((w2) wxRecyclerAdapter.getData().get(i16)).f143161d.f143149d;
            iv0.m.h(i17);
            if (iv0.m.c()) {
                iv0.m.g();
            } else {
                iv0.r rVarB = iv0.m.b();
                if (rVarB != null) {
                    rVarB.D = i17;
                }
                ca3.t.g().d(rVarB);
            }
            vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(j1Var.f142400b, 7, vh4.class);
            if (vh4Var != null) {
                vh4Var.f412538u = 1;
            }
            com.tencent.mm.plugin.mv.ui.uic.s1.D3(j1Var.f142399a, 51);
        }
    }
}
