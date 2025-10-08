package com.tencent.mm.plugin.finder.member.preview;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f114393d;

    public z(b0 b0Var) {
        this.f114393d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC$updateIntroHeight$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f114393d;
        TextView textView = b0Var.f114255i;
        if (textView == null) {
            kotlin.jvm.internal.o.o("previewIntro");
            throw null;
        }
        textView.setMaxLines(Integer.MAX_VALUE);
        TextView textView2 = b0Var.f114257m;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("previewIntroExpend");
            throw null;
        }
        textView2.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewHeaderUIC$updateIntroHeight$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
