package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a2 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a */
    public final /* synthetic */ MusicMvCommentView f142963a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f142964b;

    public a2(MusicMvCommentView musicMvCommentView, ArrayList arrayList) {
        this.f142963a = musicMvCommentView;
        this.f142964b = arrayList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f142963a.f142847e;
        if (wxRecyclerAdapter != null) {
            return kotlin.jvm.internal.o.b(ph5.n0.Y(wxRecyclerAdapter.getData(), i16), ph5.n0.Y(this.f142964b, i17));
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f142963a.f142847e;
        if (wxRecyclerAdapter != null) {
            return kotlin.jvm.internal.o.b(ph5.n0.Y(wxRecyclerAdapter.getData(), i16), ph5.n0.Y(this.f142964b, i17));
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f142964b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f142963a.f142847e;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.getData().size();
        }
        kotlin.jvm.internal.o.o("adapter");
        throw null;
    }
}
