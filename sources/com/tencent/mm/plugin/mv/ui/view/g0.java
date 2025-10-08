package com.tencent.mm.plugin.mv.ui.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.mv.ui.MusicMvAlbumPreviewUI;
import java.util.ArrayList;
import java.util.Collections;
import wq4.j05;

/* loaded from: classes10.dex */
public final class g0 implements o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143027a;

    public g0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143027a = musicMVCardChooseView;
    }

    public void a(int i16, t3 data, int i17, View itemView, RecyclerView recyclerView, int i18) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        int i19 = MusicMVCardChooseView.f142803u1;
        MusicMVCardChooseView musicMVCardChooseView = this.f143027a;
        if (!musicMVCardChooseView.h()) {
            boolean z16 = musicMVCardChooseView.f142822r1;
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            if (!z16) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.o.d(layoutManager);
                int decoratedTop = layoutManager.getDecoratedTop(itemView) - layoutManager.getPaddingTop();
                int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int height = recyclerView.getHeight();
                itemView.getHeight();
                f0Var.f292775d = Math.max(0, Math.min(decoratedTop, ((iComputeVerticalScrollRange - iComputeVerticalScrollOffset) - height) + (musicMVCardChooseView.f142818p1 - musicMVCardChooseView.f142812l1)));
            }
            musicMVCardChooseView.i(true, new e0(f0Var, f0Var2, recyclerView), new f0(itemView, musicMVCardChooseView, data));
            return;
        }
        j05 j05Var = MusicMvAlbumPreviewUI.f142044e;
        MusicMvAlbumPreviewUI.f142044e = musicMVCardChooseView.f(ah0.v.t(data.f143133a), String.valueOf(i18));
        Intent intent = new Intent(musicMVCardChooseView.getContext(), (Class<?>) MusicMvAlbumPreviewUI.class);
        if (musicMVCardChooseView.getContext() instanceof Activity) {
            Context context = musicMVCardChooseView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(10041);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/view/MusicMVCardChooseView$fragmentItemClickedListener$1", "onItemClicked", "(ILcom/tencent/mm/plugin/mv/ui/view/MusicMvTabFragment$MusicFeedsItemData;ILandroid/view/View;Landroidx/recyclerview/widget/RecyclerView;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }
}
