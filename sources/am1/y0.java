package am1;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.car_license_plate.api.entity.MMCarLicensePlateInfo;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListViewContract$ViewModel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class y0 implements b1 {

    /* renamed from: a */
    public final /* synthetic */ CarLicensePlateListUI f4436a;

    public y0(CarLicensePlateListUI carLicensePlateListUI) {
        this.f4436a = carLicensePlateListUI;
    }

    @Override // am1.b1
    public void a(a1 request) {
        kotlin.jvm.internal.o.g(request, "request");
        if (a1.f4322d == request) {
            CarLicensePlateListUI carLicensePlateListUI = this.f4436a;
            View view = carLicensePlateListUI.f89251n;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderLoading", "(Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListViewContract$ViewCallback$Request;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderLoading", "(Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListViewContract$ViewCallback$Request;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = carLicensePlateListUI.f89250m;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("emptyView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderLoading", "(Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListViewContract$ViewCallback$Request;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderLoading", "(Lcom/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListViewContract$ViewCallback$Request;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            MRecyclerView mRecyclerView = carLicensePlateListUI.f89248h;
            if (mRecyclerView != null) {
                mRecyclerView.setVisibility(8);
            } else {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
        }
    }

    @Override // am1.b1
    public kotlinx.coroutines.x0 b() {
        return this.f4436a.f89238e;
    }

    @Override // am1.b1
    public void c(MMCarLicensePlateInfo mMCarLicensePlateInfo) {
        ArrayList arrayList;
        CarLicensePlateListUI carLicensePlateListUI = this.f4436a;
        View view = carLicensePlateListUI.f89251n;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderData", "(Lcom/tencent/mm/plugin/car_license_plate/api/entity/MMCarLicensePlateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = false;
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderData", "(Lcom/tencent/mm/plugin/car_license_plate/api/entity/MMCarLicensePlateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (!((mMCarLicensePlateInfo == null || (arrayList = mMCarLicensePlateInfo.f89234d) == null || !(arrayList.isEmpty() ^ true)) ? false : true)) {
            View view2 = carLicensePlateListUI.f89250m;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("emptyView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderData", "(Lcom/tencent/mm/plugin/car_license_plate/api/entity/MMCarLicensePlateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderData", "(Lcom/tencent/mm/plugin/car_license_plate/api/entity/MMCarLicensePlateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            MRecyclerView mRecyclerView = carLicensePlateListUI.f89248h;
            if (mRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            mRecyclerView.setVisibility(8);
            r0 r0Var = carLicensePlateListUI.f89249i;
            if (r0Var == null) {
                kotlin.jvm.internal.o.o("recyclerAdapter");
                throw null;
            }
            ArrayList arrayList4 = r0Var.f4417d;
            if (true ^ arrayList4.isEmpty()) {
                r0Var.notifyItemRangeRemoved(0, arrayList4.size());
                arrayList4.clear();
                return;
            }
            return;
        }
        View view3 = carLicensePlateListUI.f89250m;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("emptyView");
            throw null;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderData", "(Lcom/tencent/mm/plugin/car_license_plate/api/entity/MMCarLicensePlateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/car_license_plate/ui/CarLicensePlateListUI$viewCallback$1", "onRenderData", "(Lcom/tencent/mm/plugin/car_license_plate/api/entity/MMCarLicensePlateInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MRecyclerView mRecyclerView2 = carLicensePlateListUI.f89248h;
        if (mRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        mRecyclerView2.setVisibility(0);
        r0 r0Var2 = carLicensePlateListUI.f89249i;
        if (r0Var2 == null) {
            kotlin.jvm.internal.o.o("recyclerAdapter");
            throw null;
        }
        ArrayList newList = mMCarLicensePlateInfo.f89234d;
        kotlin.jvm.internal.o.g(newList, "newList");
        ArrayList arrayList6 = r0Var2.f4417d;
        if (!arrayList6.isEmpty()) {
            androidx.recyclerview.widget.c0 c0VarA = androidx.recyclerview.widget.h0.a(new s0(new ArrayList(arrayList6), new ArrayList(newList)), true);
            arrayList6.clear();
            arrayList6.addAll(newList);
            c0VarA.b(r0Var2);
        } else if (!newList.isEmpty()) {
            arrayList6.addAll(newList);
            r0Var2.notifyItemRangeInserted(0, newList.size());
        }
        CarLicensePlateListViewContract$ViewModel carLicensePlateListViewContract$ViewModel = carLicensePlateListUI.f89246f;
        if (carLicensePlateListViewContract$ViewModel != null && carLicensePlateListViewContract$ViewModel.f89254e) {
            z16 = true;
        }
        if (z16) {
            carLicensePlateListUI.finish();
        }
    }

    @Override // am1.b1
    public void d(zl1.f exception) {
        kotlin.jvm.internal.o.g(exception, "exception");
        if (exception.f446023g instanceof zl1.e) {
            bm1.g.b(exception);
        }
    }

    @Override // am1.b1
    public Activity e() {
        return this.f4436a;
    }
}
