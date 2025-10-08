package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class yf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ag f128391d;

    public yf(ag agVar) {
        this.f128391d = agVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderCommentDrawer finderCommentDrawer;
        com.tencent.mm.plugin.finder.feed.b7 b7Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedShareDescToCommentUIC$showTipsBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ag agVar = this.f128391d;
        FinderItem finderItem = agVar.f125747f;
        if (finderItem != null) {
            String desc = agVar.f125748g;
            kf kfVar = (kf) agVar.f125750i.get(Long.valueOf(finderItem.getExpectId()));
            if (kfVar != null) {
                com.tencent.mm.plugin.finder.convert.z7 z7Var = (com.tencent.mm.plugin.finder.convert.z7) kfVar;
                com.tencent.mm.plugin.finder.convert.od.x0(z7Var.f99376a, z7Var.f99377b, z7Var.f99378c, false, 0L, null, 0, 0, false, 0L, 0, 0, 2044, null);
                kotlin.jvm.internal.o.g(desc, "desc");
                com.tencent.mm.plugin.finder.view.s4 s4VarC2 = z7Var.f99376a.f98484f.c2();
                if (s4VarC2 != null && (finderCommentDrawer = s4VarC2.f124980a) != null && (b7Var = finderCommentDrawer.presenter) != null) {
                    b7Var.r0(finderCommentDrawer.sceneForReply, new ArrayList(), desc);
                }
            }
            agVar.B3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedShareDescToCommentUIC$showTipsBar$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
