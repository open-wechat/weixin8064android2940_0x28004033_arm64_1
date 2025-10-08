package k22;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;
import wq4.z71;

/* loaded from: classes2.dex */
public final class l extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.dlm;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0173  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r33, c75.c r34, int r35, int r36, boolean r37, java.util.List r38) {
        /*
            Method dump skipped, instructions count: 1313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k22.l.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        m2.j("Finder.FinderPoiLbsConvert", "onCreateViewHolder type=" + i16, null);
        if (i16 != 0) {
            if (i16 == 1) {
                View viewN = holder.n(R.id.qvl);
                if (viewN != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN2 = holder.n(R.id.qvp);
                if (viewN2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN3 = holder.n(R.id.qvn);
                if (viewN3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN4 = holder.n(R.id.qvj);
                if (viewN4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN5 = holder.n(R.id.qvq);
                if (viewN5 == null) {
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 != 3) {
                return;
            }
        }
        View viewN6 = holder.n(R.id.qvl);
        if (viewN6 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN7 = holder.n(R.id.qvp);
        if (viewN7 != null) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewN7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN8 = holder.n(R.id.qvn);
        if (viewN8 != null) {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewN8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewN8, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN9 = holder.n(R.id.qvj);
        if (viewN9 != null) {
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(viewN9, arrayList9.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewN9, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN10 = holder.n(R.id.qvq);
        if (viewN10 == null) {
            return;
        }
        ArrayList arrayList10 = new ArrayList();
        ThreadLocal threadLocal10 = je0.c.f279565a;
        arrayList10.add(8);
        Collections.reverse(arrayList10);
        ie0.a.d(viewN10, arrayList10.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN10.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(viewN10, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void n(TextView textView, z71 z71Var) {
        f0 f0Var = null;
        if (z71Var != null) {
            textView.setText(z71Var.getString(0));
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String string = z71Var.getString(1);
            if (string == null) {
                string = "";
            }
            int identifier = context.getResources().getIdentifier(string, "color", context.getPackageName());
            if (identifier <= 0) {
                m2.j("Finder.FinderPoiLbsConvert", "getColor fail. " + z71Var, null);
            } else {
                textView.setTextColor(a3.f181960a.getResources().getColor(identifier));
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            textView.setVisibility(8);
        }
    }
}
