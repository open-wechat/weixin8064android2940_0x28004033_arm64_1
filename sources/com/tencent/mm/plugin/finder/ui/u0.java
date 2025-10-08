package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumUI f122132d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f122133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f122134f;

    public u0(FinderAlbumUI finderAlbumUI, com.tencent.mm.ui.widget.dialog.v1 v1Var, ArrayList arrayList) {
        this.f122132d = finderAlbumUI;
        this.f122133e = v1Var;
        this.f122134f = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String postId;
        String clickId;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderAlbumUI$showLongVideoPostDialog$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderAlbumUI.f120802m2;
        FinderAlbumUI finderAlbumUI = this.f122132d;
        finderAlbumUI.getClass();
        boolean z16 = System.currentTimeMillis() - finderAlbumUI.f120805e2 < 1000;
        finderAlbumUI.f120805e2 = System.currentTimeMillis();
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AlbumUI", "onSendItemClick: short video btn hit double click check", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderAlbumUI$showLongVideoPostDialog$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        finderAlbumUI.f120806f2 = true;
        this.f122133e.o();
        finderAlbumUI.I7(this.f122134f);
        FinderAlbumUI finderAlbumUI2 = this.f122132d;
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        String str = (finderFeedReportObject == null || (clickId = finderFeedReportObject.getClickId()) == null) ? "" : clickId;
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
        finderAlbumUI2.O7(str, (finderFeedReportObject2 == null || (postId = finderFeedReportObject2.getPostId()) == null) ? "" : postId, 2, nt0.kc.c() / 1000, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderAlbumUI$showLongVideoPostDialog$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
