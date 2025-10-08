package com.tencent.mm.plugin.finder.view;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class g6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124236d;

    public g6(FinderCommentFooter finderCommentFooter) {
        this.f124236d = finderCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderCommentFooter finderCommentFooter = this.f124236d;
        String str = finderCommentFooter.getPostContent().f124424b;
        if (str != null) {
            Intent intent = new Intent();
            intent.putExtra("nowUrl", str);
            intent.putExtra("urlList", new String[]{str});
            intent.putExtra("ShowIndicator", false);
            intent.putExtra("BottomSheetStyle", 0);
            intent.putExtra("shouldRunDragAnimation", true);
            intent.putExtra("showmenu", false);
            intent.putExtra("showGifAsPic", true);
            intent.putExtra("KEY_FINDER_OPEN_CONTEXT_HASH", finderCommentFooter.getContext().hashCode());
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).tg(pp2.d5.f329420d, true);
            oq4.l.j(finderCommentFooter.getContext(), "subapp", ".ui.gallery.GestureGalleryUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderCommentFooter$onFinishInflate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
