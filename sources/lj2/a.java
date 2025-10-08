package lj2;

import android.view.View;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f298336d;

    public a(j jVar) {
        this.f298336d = jVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Result result = (Result) obj;
        o.d(result);
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(result.getValue());
        j jVar = this.f298336d;
        if (!zM318isSuccessimpl) {
            if (Result.m317isFailureimpl(result.getValue())) {
                View view = jVar.H;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "dealErrorCase", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "dealErrorCase", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                RecyclerView recyclerView = jVar.G;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
                View view2 = jVar.I;
                if (view2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "dealErrorCase", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "dealErrorCase", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view3 = jVar.f298350J;
                if (view3 == null) {
                    return;
                }
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "dealErrorCase", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "dealErrorCase", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        Object value = result.getValue();
        if (Result.m317isFailureimpl(value)) {
            value = null;
        }
        LinkedList linkedList = (LinkedList) value;
        if (linkedList != null) {
            jVar.getClass();
            b bVar = jVar.F;
            bVar.f298337d.addAll(linkedList);
            bVar.notifyDataSetChanged();
            View view4 = jVar.H;
            if (view4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (linkedList.size() > 0) {
                RecyclerView recyclerView2 = jVar.G;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(0);
                }
                View view5 = jVar.I;
                if (view5 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view6 = jVar.f298350J;
                if (view6 == null) {
                    return;
                }
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            RecyclerView recyclerView3 = jVar.G;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            View view7 = jVar.I;
            if (view7 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view8 = jVar.f298350J;
            if (view8 == null) {
                return;
            }
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/profile/moreInfo/ProfileMoreInfoVMDrawer", "refreshMoreInfoDrawer", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
