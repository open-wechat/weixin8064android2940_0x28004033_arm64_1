package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class z1 implements androidx.recyclerview.widget.o1 {

    /* renamed from: a */
    public final /* synthetic */ MusicMvCommentView f143177a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f143178b;

    public z1(MusicMvCommentView musicMvCommentView, ArrayList arrayList) {
        this.f143177a = musicMvCommentView;
        this.f143178b = arrayList;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        MusicMvCommentView musicMvCommentView = this.f143177a;
        WxRecyclerAdapter wxRecyclerAdapter = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.getData().clear();
        WxRecyclerAdapter wxRecyclerAdapter2 = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.getData().addAll(this.f143178b);
        WxRecyclerAdapter wxRecyclerAdapter3 = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter3 != null) {
            wxRecyclerAdapter3.notifyItemRangeChanged(i16, i17);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        MusicMvCommentView musicMvCommentView = this.f143177a;
        WxRecyclerAdapter wxRecyclerAdapter = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.getData().clear();
        WxRecyclerAdapter wxRecyclerAdapter2 = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.getData().addAll(this.f143178b);
        WxRecyclerAdapter wxRecyclerAdapter3 = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter3 != null) {
            wxRecyclerAdapter3.notifyItemRangeInserted(i16, i17);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        MusicMvCommentView musicMvCommentView = this.f143177a;
        WxRecyclerAdapter wxRecyclerAdapter = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.getData().clear();
        WxRecyclerAdapter wxRecyclerAdapter2 = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.getData().addAll(this.f143178b);
        WxRecyclerAdapter wxRecyclerAdapter3 = musicMvCommentView.f142847e;
        if (wxRecyclerAdapter3 != null) {
            wxRecyclerAdapter3.notifyItemRangeRemoved(i16, i17);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f143177a.f142847e;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemMoved(i16, i17);
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }
}
