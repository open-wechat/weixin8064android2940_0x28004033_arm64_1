package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import wq4.eh4;
import wq4.hh4;

/* loaded from: classes7.dex */
public final class v1 implements c75.y {

    /* renamed from: d */
    public final /* synthetic */ MusicMvCommentView f143148d;

    public v1(MusicMvCommentView musicMvCommentView) {
        this.f143148d = musicMvCommentView;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        hh4 hh4Var;
        String str;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        if (i16 < 0 && i16 >= wxRecyclerAdapter.getItemCount()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicMvCommentView", "invalid position:" + i16, null);
            return false;
        }
        long j16 = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399909g;
        String str2 = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399911i;
        String str3 = str2 == null ? "" : str2;
        eh4 eh4Var = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399906d;
        String str4 = (eh4Var == null || (hh4Var = eh4Var.f398204e) == null || (str = hh4Var.f400797d) == null) ? "" : str;
        boolean z16 = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399913n == 1;
        long j17 = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399914o;
        String str5 = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399915p;
        Long lValueOf = Long.valueOf(j17);
        MusicMvCommentView musicMvCommentView = this.f143148d;
        musicMvCommentView.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(musicMvCommentView.getContext(), 1, false);
        i1Var.f198461i = new q1(musicMvCommentView, z16);
        i1Var.f198469q = new r1(str4, musicMvCommentView, lValueOf, str5, j16, str3);
        i1Var.u();
        return true;
    }
}
