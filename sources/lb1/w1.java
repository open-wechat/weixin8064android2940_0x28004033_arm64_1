package lb1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f297301d;

    public w1(y1 y1Var) {
        this.f297301d = y1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y1 y1Var = this.f297301d;
        String str = y1Var.f297324y;
        Context context = y1Var.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y1Var.f297325z = new l0(str, context, y1Var.A);
        y1Var.f297126q.setAdapter(y1Var.f297325z);
        if (y1Var.A.size() == 0) {
            View view = y1Var.f297129t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManageDialog$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManageDialog$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            y1Var.f297126q.setVisibility(8);
            y1Var.f297127r.setVisibility(8);
            return;
        }
        if (y1Var.A.size() == 1) {
            View view2 = y1Var.f297129t;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManageDialog$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManageDialog$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            y1Var.f297126q.setVisibility(0);
            androidx.recyclerview.widget.c2 adapter = y1Var.f297126q.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            y1Var.f297127r.setVisibility(0);
            y1Var.f297127r.setText(y1Var.getContext().getString(R.string.a3s));
            if (l1.f297216a.a().C7()) {
                return;
            }
            y1Var.f297127r.setVisibility(8);
            return;
        }
        View view3 = y1Var.f297129t;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManageDialog$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManageDialog$phoneItems$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        y1Var.f297126q.setVisibility(0);
        y1Var.f297127r.setVisibility(0);
        androidx.recyclerview.widget.c2 adapter2 = y1Var.f297126q.getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        y1Var.f297127r.setText(y1Var.getContext().getString(R.string.a3r));
        if (l1.f297216a.a().C7()) {
            return;
        }
        y1Var.f297127r.setVisibility(8);
    }
}
