package me1;

import android.view.View;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class k extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MRecyclerView f304438a;

    public k(MRecyclerView mRecyclerView) {
        this.f304438a = mRecyclerView;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        MRecyclerView mRecyclerView = this.f304438a;
        View view = mRecyclerView.X1;
        if (view != null) {
            int i16 = mRecyclerView.i1() ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/recyclerview/MRecyclerView$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/recyclerview/MRecyclerView$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
