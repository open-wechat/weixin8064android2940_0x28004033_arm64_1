package s65;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RefreshLoadMoreLayout f352545d;

    /* renamed from: e */
    public final /* synthetic */ q3 f352546e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(RefreshLoadMoreLayout refreshLoadMoreLayout, q3 q3Var) {
        super(0);
        this.f352545d = refreshLoadMoreLayout;
        this.f352546e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById;
        View viewFindViewById2;
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352545d;
        refreshLoadMoreLayout.animate().cancel();
        q3 q3Var = this.f352546e;
        int iA = com.tencent.mm.view.e.a(refreshLoadMoreLayout, q3Var);
        q3Var.f352596i = iA > 0;
        if (q3Var.f352597j) {
            refreshLoadMoreLayout.setTranslationY(refreshLoadMoreLayout.getTranslationY() + iA);
            View view = refreshLoadMoreLayout.f200111x;
            if (view != null && view.getVisibility() == 0) {
                q3Var.f352598k = true;
            }
            View view2 = refreshLoadMoreLayout.f200111x;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        float f16 = -refreshLoadMoreLayout.A;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", "[onFinishRefresh2] targetY=" + f16 + " isSliceNoShowLoadingRefresh=" + q3Var.f352597j, null);
        if (!q3Var.f352597j) {
            refreshLoadMoreLayout.setTranslationY(f16);
        }
        View refreshHeader = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(refreshHeader, arrayList2.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            refreshHeader.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(refreshHeader, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View refreshHeader2 = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader2 != null && (viewFindViewById2 = refreshHeader2.findViewById(R.id.m6l)) != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View refreshHeader3 = refreshLoadMoreLayout.getRefreshHeader();
        if (refreshHeader3 == null || (viewFindViewById = refreshHeader3.findViewById(R.id.lr6)) == null) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/view/RefreshLoadMoreLayout$onFinishRefresh2$1$innerFunc$1", "invoke", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return viewFindViewById;
    }
}
