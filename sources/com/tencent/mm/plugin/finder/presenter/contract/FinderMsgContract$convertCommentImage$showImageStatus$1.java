package com.tencent.mm.plugin.finder.presenter.contract;

import android.view.View;
import android.view.ViewGroup;
import di5.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class FinderMsgContract$convertCommentImage$showImageStatus$1 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f116021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f116022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f116023f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f116024g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderMsgContract$convertCommentImage$showImageStatus$1(boolean z16, ViewGroup viewGroup, View view, View view2) {
        super(0);
        this.f116021d = z16;
        this.f116022e = viewGroup;
        this.f116023f = view;
        this.f116024g = view2;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f116021d;
        ViewGroup viewGroup = this.f116022e;
        if (z16) {
            viewGroup.setVisibility(8);
        } else {
            viewGroup.setVisibility(0);
            View view = this.f116023f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentImage$showImageStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentImage$showImageStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f116024g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentImage$showImageStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/presenter/contract/FinderMsgContract$convertCommentImage$showImageStatus$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return f0.f319900a;
    }
}
