package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.search.FinderContactSearchIncludeFollowUI;
import com.tencent.mm.plugin.finder.view.FinderAtSearchHalfScreenDialogFragment;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class za implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostAtUI f122312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ab f122313e;

    public za(FinderPostAtUI finderPostAtUI, ab abVar) {
        this.f122312d = finderPostAtUI;
        this.f122313e = abVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderPostAtUI$SelectAtContactAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPostAtUI activity = this.f122312d;
        activity.getIntent().putExtra("from_at_contact", true);
        activity.getIntent().putExtra("request_type", 6);
        activity.getIntent().putExtra("need_history", false);
        activity.getIntent().putExtra("key_need_hide_top_padding", true);
        activity.getIntent().putExtra("key_finder_object_id", activity.f120994w);
        if (j45.t.b(activity)) {
            j15.c cVar = new j15.c();
            cVar.f276078a.f276079a = activity;
            cVar.d(activity.getIntent());
            cVar.b(FinderAtSearchHalfScreenDialogFragment.class);
            cVar.a("com.tencent.mm.plugin.finder.search.FinderContactSearchIncludeFollowUI");
            cVar.g(20000);
        } else {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Intent i16 = activity.getIntent();
            j0Var.getClass();
            kotlin.jvm.internal.o.g(activity, "activity");
            kotlin.jvm.internal.o.g(i16, "i");
            com.tencent.mm.plugin.finder.search.k4.f118309c = null;
            ql3.f.INSTANCE.idkeyStat(1265L, 2L, 1L, false);
            i16.setClass(activity, FinderContactSearchIncludeFollowUI.class);
            activity.startActivityForResult(i16, 20000);
        }
        ab abVar = this.f122313e;
        abVar.f121193d = false;
        abVar.notifyItemRemoved(0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderPostAtUI$SelectAtContactAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
