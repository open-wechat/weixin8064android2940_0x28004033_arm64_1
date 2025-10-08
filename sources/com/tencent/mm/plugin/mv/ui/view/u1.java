package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes7.dex */
public final class u1 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ MusicMvCommentView f143141d;

    public u1(MusicMvCommentView musicMvCommentView) {
        this.f143141d = musicMvCommentView;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        jb3.a aVar;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        if (i16 < 0 && i16 >= wxRecyclerAdapter.getItemCount()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicMvCommentView", "invalid position:" + i16, null);
            return;
        }
        long j16 = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399914o;
        String str = ((m1) wxRecyclerAdapter.getData().get(i16)).f143080d.f143102a.f399915p;
        if (str == null) {
            str = "";
        }
        if (0 == j16 || (aVar = this.f143141d.f142849g) == null) {
            return;
        }
        aVar.c(j16, str);
    }
}
