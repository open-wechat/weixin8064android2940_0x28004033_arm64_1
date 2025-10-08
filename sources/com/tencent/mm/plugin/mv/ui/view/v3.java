package com.tencent.mm.plugin.mv.ui.view;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import tw4.u7;

/* loaded from: classes10.dex */
public final class v3 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvTabFragment f143152d;

    public v3(MusicMvTabFragment musicMvTabFragment) {
        this.f143152d = musicMvTabFragment;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        t3 t3Var;
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        if (i16 < 0 && i16 >= wxRecyclerAdapter.getItemCount()) {
            com.tencent.mm.sdk.platformtools.m2.e("Music.MusicMvTabFragment", "invalid position:" + i16, null);
            return;
        }
        q3 q3Var = (q3) ph5.n0.Y(wxRecyclerAdapter.getData(), i16);
        if (q3Var == null || (t3Var = q3Var.f143109d) == null || (finderObject = t3Var.f143134b) == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) ph5.n0.X(media)) == null) {
            return;
        }
        MusicMvTabFragment musicMvTabFragment = this.f143152d;
        Context context = musicMvTabFragment.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zC3 = ((com.tencent.mm.plugin.mv.ui.uic.c3) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.mv.ui.uic.c3.class)).C3();
        ta3.e eVar = musicMvTabFragment.f142914v;
        if (zC3) {
            adapter.notifyItemChanged(i16);
            o3 listener = musicMvTabFragment.getListener();
            if (listener != null) {
                WxRecyclerView musicFeedsRecyclerView = eVar.f362870b;
                kotlin.jvm.internal.o.f(musicFeedsRecyclerView, "musicFeedsRecyclerView");
                ((g0) listener).a(0, t3Var, i16, view, musicFeedsRecyclerView, musicMvTabFragment.getType());
                return;
            }
            return;
        }
        if (finderMedia.getVideoDuration() < db3.d0.c(musicMvTabFragment.f142911s)) {
            com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "post fail, duration:" + finderMedia.getVideoDuration(), null);
            u7.m(musicMvTabFragment.getContext(), musicMvTabFragment.getContext().getString(R.string.h5b, Integer.valueOf(db3.d0.c(musicMvTabFragment.f142911s))));
            return;
        }
        int videoDuration = finderMedia.getVideoDuration();
        int i17 = musicMvTabFragment.f142910r;
        if (videoDuration > db3.d0.b(i17)) {
            com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "post fail, duration:" + finderMedia.getVideoDuration(), null);
            u7.m(musicMvTabFragment.getContext(), musicMvTabFragment.getContext().getString(R.string.h5c, Integer.valueOf(db3.d0.b(i17))));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Music.MusicMvTabFragment", "post feedId:".concat(ah0.v.t(t3Var.f143133a)), null);
        xa3.g0.f421916d = i16;
        xa3.g0.f421915c = musicMvTabFragment.getFeedFrom();
        o3 listener2 = musicMvTabFragment.getListener();
        if (listener2 != null) {
            WxRecyclerView musicFeedsRecyclerView2 = eVar.f362870b;
            kotlin.jvm.internal.o.f(musicFeedsRecyclerView2, "musicFeedsRecyclerView");
            ((g0) listener2).a(0, t3Var, i16, view, musicFeedsRecyclerView2, musicMvTabFragment.getType());
        }
    }
}
