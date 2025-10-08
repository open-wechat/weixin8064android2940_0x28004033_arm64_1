package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class l implements com.tencent.mm.plugin.mv.ui.view.b {

    /* renamed from: a */
    public final /* synthetic */ q f142447a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f142448b;

    public l(q qVar, AppCompatActivity appCompatActivity) {
        this.f142447a = qVar;
        this.f142448b = appCompatActivity;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.b
    public void a(int i16) {
        ArrayList arrayList;
        ab3.j jVar;
        MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList = this.f142447a.f142551i;
        if (musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList == null || (arrayList = musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList.f143239o) == null || (jVar = (ab3.j) ph5.n0.Y(arrayList, i16)) == null) {
            return;
        }
        AppCompatActivity activity = this.f142448b;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((b) c1VarA).B3().v(new hb3.d(hb3.c.f260461d, jVar));
    }
}
