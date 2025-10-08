package com.tencent.mm.plugin.textstatus.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class j2 implements c75.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f164074a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StatusAlbumUI f164075b;

    public j2(WxRecyclerAdapter wxRecyclerAdapter, StatusAlbumUI statusAlbumUI) {
        this.f164074a = wxRecyclerAdapter;
        this.f164075b = statusAlbumUI;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        if (data.f20466e >= this.f164074a.getItemCount() - 1) {
            StatusAlbumUI statusAlbumUI = this.f164075b;
            if (statusAlbumUI.f163529h) {
                return;
            }
            f64.o.f(f64.o.f226133a, 14L, null, null, 0L, null, 0L, 62, null);
            statusAlbumUI.f163529h = true;
        }
    }
}
