package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class fc extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ TextStatusLikeListFragment f163983a;

    public fc(TextStatusLikeListFragment textStatusLikeListFragment) {
        this.f163983a = textStatusLikeListFragment;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        MMActivity mMActivity;
        TextStatusLikeListFragment textStatusLikeListFragment = this.f163983a;
        boolean zIsEmpty = textStatusLikeListFragment.f163710q.isEmpty();
        oh5.g gVar = textStatusLikeListFragment.f163714u;
        if (zIsEmpty) {
            Object value = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Context context = textStatusLikeListFragment.getContext();
            mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
            if (mMActivity != null) {
                mMActivity.enableOptionMenu(false);
                return;
            }
            return;
        }
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        View view2 = (View) value2;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "checkEmpty", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Context context2 = textStatusLikeListFragment.getContext();
        mMActivity = context2 instanceof MMActivity ? (MMActivity) context2 : null;
        if (mMActivity != null) {
            mMActivity.enableOptionMenu(true);
        }
    }
}
