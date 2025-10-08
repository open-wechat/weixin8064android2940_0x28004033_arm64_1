package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f104075d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f104076e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f104077f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, float f16, View view2) {
        super(0);
        this.f104075d = view;
        this.f104076e = f16;
        this.f104077f = view2;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f104075d;
        view.setTranslationY(this.f104076e);
        this.f104077f.setTranslationY(0.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$OnPageChangeCallback$hideBottomEdu$1$1$onComplete$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$OnPageChangeCallback$hideBottomEdu$1$1$onComplete$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(view, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return view;
    }
}
