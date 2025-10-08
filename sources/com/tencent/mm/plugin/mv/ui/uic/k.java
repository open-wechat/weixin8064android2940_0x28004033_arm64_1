package com.tencent.mm.plugin.mv.ui.uic;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.thumbplayer.view.recycler.MMRecyclerVideoLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class k implements com.tencent.mm.plugin.mv.ui.view.a {

    /* renamed from: a */
    public final /* synthetic */ q f142416a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f142417b;

    public k(q qVar, AppCompatActivity appCompatActivity) {
        this.f142416a = qVar;
        this.f142417b = appCompatActivity;
    }

    @Override // com.tencent.mm.plugin.mv.ui.view.a
    public void onPageSelected(int i16) {
        androidx.recyclerview.widget.h3 h3VarL0;
        ArrayList arrayList;
        ab3.j jVar;
        q qVar = this.f142416a;
        MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList = qVar.f142551i;
        if (musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList != null && (arrayList = musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList.f143239o) != null && (jVar = (ab3.j) ph5.n0.Y(arrayList, i16)) != null) {
            AppCompatActivity activity = this.f142417b;
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(b.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((b) c1VarA).B3().v(new hb3.d(hb3.c.f260461d, jVar));
        }
        int childCount = qVar.getRecyclerView().getChildCount();
        if (childCount < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            View childAt = qVar.getRecyclerView().getChildAt(i17);
            if (childAt != null && (h3VarL0 = qVar.getRecyclerView().l0(childAt)) != null) {
                KeyEvent.Callback callbackFindViewById = h3VarL0.itemView.findViewById(R.id.k0o);
                e74.a aVar = callbackFindViewById instanceof e74.a ? (e74.a) callbackFindViewById : null;
                if (aVar != null) {
                    e74.b recycler = qVar.D3();
                    MMRecyclerVideoLayout mMRecyclerVideoLayout = (MMRecyclerVideoLayout) aVar;
                    kotlin.jvm.internal.o.g(recycler, "recycler");
                    e74.f fVar = (e74.f) recycler;
                    ViewParent parent = mMRecyclerVideoLayout.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(mMRecyclerVideoLayout);
                    }
                    y64.v player = mMRecyclerVideoLayout.getPlayer();
                    if (player != null) {
                        player.R();
                    }
                    y64.v player2 = mMRecyclerVideoLayout.getPlayer();
                    if (player2 != null) {
                        y64.b.h(player2, false, false, 3, null);
                    }
                    ah0.v.N(fVar.f219569c, new e74.e(mMRecyclerVideoLayout, fVar));
                    View viewFindViewById = h3VarL0.itemView.findViewById(R.id.kwj);
                    if (viewFindViewById != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewRecyclerUIC", "stopAllVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/uic/MusicMvAlbumPreviewRecyclerUIC", "stopAllVideo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
            if (i17 == childCount) {
                return;
            } else {
                i17++;
            }
        }
    }
}
