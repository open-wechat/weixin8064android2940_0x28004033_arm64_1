package tb4;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class g3 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final View f363117f;

    /* renamed from: g, reason: collision with root package name */
    public final f3 f363118g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(ViewGroup parent, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363117f = parent.findViewById(R.id.o19);
        View viewFindViewById = parent.findViewById(R.id.f43440o15);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        f3 f3Var = new f3();
        this.f363118g = f3Var;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(parent.getContext());
        linearLayoutManager.Q(0);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setItemAnimator(new androidx.recyclerview.widget.z());
        recyclerView.setHasFixedSize(true);
        LinkedList list = kb4.g.f288275d;
        kotlin.jvm.internal.o.g(list, "list");
        ArrayList arrayList = f3Var.f363100d;
        arrayList.clear();
        arrayList.addAll(list);
        f3Var.notifyDataSetChanged();
        recyclerView.setAdapter(f3Var);
        f3Var.f363102f = new d3(status);
        f3Var.f363101e = 0;
        f3Var.notifyDataSetChanged();
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f363117f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/TemplateModeContainer", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/TemplateModeContainer", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final kb4.b z() {
        f3 f3Var = this.f363118g;
        Object obj = f3Var.f363100d.get(f3Var.f363101e);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (kb4.b) obj;
    }
}
