package oc1;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class a0 extends h0 {

    /* renamed from: n, reason: collision with root package name */
    public final View f317781n;

    /* renamed from: o, reason: collision with root package name */
    public final View f317782o;

    /* renamed from: p, reason: collision with root package name */
    public final View f317783p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(View root) {
        super(root, null);
        kotlin.jvm.internal.o.g(root, "root");
        this.f317781n = root.findViewById(R.id.f39830wf);
        this.f317782o = root.findViewById(R.id.f39831wg);
        this.f317783p = root.findViewById(R.id.dlm);
        ViewGroup.LayoutParams layoutParams = this.f317801f.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = 0;
        }
        this.f317801f.requestLayout();
        View view = this.f317802g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/collection/CollectionSortViewHolder", "<init>", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/collection/CollectionSortViewHolder", "<init>", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // oc1.h0
    public boolean j() {
        return false;
    }
}
