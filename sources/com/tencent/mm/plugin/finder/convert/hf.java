package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.ui.FinderSingleFeedDetailUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class hf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pf f97941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f97942e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.q4 f97943f;

    public hf(pf pfVar, ViewGroup viewGroup, sf2.q4 q4Var) {
        this.f97941d = pfVar;
        this.f97942e = viewGroup;
        this.f97943f = q4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$handlePostRemind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f97942e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        sf2.q4 q4Var = this.f97943f;
        long j16 = q4Var.f355535b;
        long j17 = q4Var.f355538e;
        this.f97941d.getClass();
        Intent intent = new Intent();
        if (j17 != 0) {
            j16 = j17;
        }
        intent.putExtra("feed_object_id", j16);
        intent.putExtra("feed_is_local", j17 == 0);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        Intent intentB = np2.c.b(context, FinderSingleFeedDetailUI.class, intent, false, false, 24, null);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intentB);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderSingleFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderSingleFeedDetailUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$handlePostRemind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
