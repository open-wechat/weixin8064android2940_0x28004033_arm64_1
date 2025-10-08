package o91;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import lb1.l0;
import lb1.l1;

/* loaded from: classes8.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f317421d;

    public y(c0 c0Var) {
        this.f317421d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f317421d;
        String appId = c0Var.f317378w.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        Context context = c0Var.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c0Var.K = new l0(appId, context, c0Var.getPhoneItems());
        RecyclerView recyclerView = c0Var.G;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("mRecyclerView");
            throw null;
        }
        l0 l0Var = c0Var.K;
        if (l0Var == null) {
            kotlin.jvm.internal.o.o("mItemAdapter");
            throw null;
        }
        recyclerView.setAdapter(l0Var);
        LinearLayout linearLayout = c0Var.F;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("mContentLayout");
            throw null;
        }
        linearLayout.setVisibility(0);
        if (c0Var.getPhoneItems().size() == 0) {
            View view = c0Var.I;
            if (view == null) {
                kotlin.jvm.internal.o.o("mLoadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RecyclerView recyclerView2 = c0Var.G;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("mRecyclerView");
                throw null;
            }
            recyclerView2.setVisibility(8);
            TextView textView = c0Var.H;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("mFuncTv");
                throw null;
            }
        }
        if (c0Var.getPhoneItems().size() == 1) {
            View view2 = c0Var.I;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("mLoadingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RecyclerView recyclerView3 = c0Var.G;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.o.o("mRecyclerView");
                throw null;
            }
            recyclerView3.setVisibility(0);
            RecyclerView recyclerView4 = c0Var.G;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.o.o("mRecyclerView");
                throw null;
            }
            c2 adapter = recyclerView4.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            TextView textView2 = c0Var.H;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mFuncTv");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = c0Var.H;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("mFuncTv");
                throw null;
            }
            textView3.setText(c0Var.getContext().getString(R.string.a3s));
            TextView textView4 = c0Var.H;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("mFuncTv");
                throw null;
            }
            textView4.setOnClickListener(new w(c0Var));
            if (l1.f297216a.a().C7()) {
                return;
            }
            TextView textView5 = c0Var.H;
            if (textView5 != null) {
                textView5.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("mFuncTv");
                throw null;
            }
        }
        View view3 = c0Var.I;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("mLoadingView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/luggage/export/functionalpage/ui/FunctionalPagePhoneNumberManagerPresenterUIView$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView5 = c0Var.G;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("mRecyclerView");
            throw null;
        }
        recyclerView5.setVisibility(0);
        TextView textView6 = c0Var.H;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("mFuncTv");
            throw null;
        }
        textView6.setVisibility(0);
        RecyclerView recyclerView6 = c0Var.G;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("mRecyclerView");
            throw null;
        }
        c2 adapter2 = recyclerView6.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        TextView textView7 = c0Var.H;
        if (textView7 == null) {
            kotlin.jvm.internal.o.o("mFuncTv");
            throw null;
        }
        textView7.setText(c0Var.getContext().getString(R.string.a3r));
        TextView textView8 = c0Var.H;
        if (textView8 == null) {
            kotlin.jvm.internal.o.o("mFuncTv");
            throw null;
        }
        textView8.setOnClickListener(new x(c0Var));
        if (l1.f297216a.a().C7()) {
            return;
        }
        TextView textView9 = c0Var.H;
        if (textView9 != null) {
            textView9.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("mFuncTv");
            throw null;
        }
    }
}
