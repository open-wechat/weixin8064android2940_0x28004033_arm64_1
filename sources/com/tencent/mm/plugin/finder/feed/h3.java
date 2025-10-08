package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.autogen.events.FinderCommentErrorEvent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentErrorEvent f101018e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(b7 b7Var, FinderCommentErrorEvent finderCommentErrorEvent) {
        super(0);
        this.f101017d = b7Var;
        this.f101018e = finderCommentErrorEvent;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        TextView textView;
        b7 b7Var = this.f101017d;
        tn2.n nVar = b7Var.f100482o;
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
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentErrorListener$1$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$commentErrorListener$1$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        tn2.n nVar2 = b7Var.f100482o;
        if (nVar2 != null) {
            textView = nVar2.f366038y;
            if (textView == null) {
                kotlin.jvm.internal.o.o("headerErrTv");
                throw null;
            }
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setText(this.f101018e.f51612g.f214460b);
        }
        tn2.n nVar3 = b7Var.f100482o;
        if (nVar3 != null) {
            View view2 = nVar3.f366037x;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("headerErrTip");
                throw null;
            }
            view2.setOnClickListener(new g3(b7Var));
        }
        return oh5.f0.f319900a;
    }
}
