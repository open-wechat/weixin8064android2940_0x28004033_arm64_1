package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class r4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f103047d;

    public r4(View view) {
        this.f103047d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f103047d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onClickCommentImage$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$onClickCommentImage$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
