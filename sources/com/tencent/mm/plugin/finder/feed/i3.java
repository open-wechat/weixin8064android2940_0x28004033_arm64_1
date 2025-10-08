package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(b7 b7Var) {
        super(0);
        this.f101110d = b7Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        tn2.n nVar = this.f101110d.f100482o;
        if (nVar != null) {
            view = nVar.f366037x;
            if (view == null) {
                kotlin.jvm.internal.o.o("headerErrTip");
                throw null;
            }
        } else {
            view = null;
        }
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentErrorListener$1$callback$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentErrorListener$1$callback$2", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
