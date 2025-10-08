package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class ar implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ br f100431d;

    public ar(br brVar) {
        this.f100431d = brVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderSelectContract$SelectViewCallback$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        br brVar = this.f100431d;
        ProgressBar progressBar = brVar.f100546m;
        if (progressBar == null) {
            kotlin.jvm.internal.o.o("progressBar");
            throw null;
        }
        progressBar.setVisibility(0);
        TextView textView = brVar.f100547n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("retryTextView");
            throw null;
        }
        textView.setVisibility(8);
        brVar.f100542f.c(false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderSelectContract$SelectViewCallback$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
