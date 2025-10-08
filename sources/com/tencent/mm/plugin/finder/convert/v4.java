package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import wq4.nt0;

/* loaded from: classes.dex */
public final class v4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w5 f99061d;

    public v4(w5 w5Var) {
        this.f99061d = w5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshCloseCommentTips$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.feed.b7 b7Var = this.f99061d.f99161e;
        FinderItem finderItem = b7Var.f100478i;
        if (finderItem == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        nt0 nt0Var = b7Var.f100496v;
        if (nt0Var == null || (string = nt0Var.getString(2)) == null) {
            string = "";
        }
        pp2.xa xaVar = b7Var.A1;
        Context context = b7Var.f100473d;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, true);
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.f44886ag3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.f43513ob5)).setText(string);
        i1Var.r(viewInflate, false);
        i1Var.f198461i = new dl2.j(context);
        i1Var.f198469q = new dl2.k(finderItem, xaVar);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshCloseCommentTips$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
