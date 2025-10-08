package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import hl.v0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class n0 implements yw0.n {

    /* renamed from: a */
    public mx4.b f271180a;

    /* renamed from: b */
    public v0 f271181b;

    /* renamed from: c */
    public final m0 f271182c = new m0();

    /* renamed from: d */
    public List f271183d;

    @Override // yw0.n
    public View a(Context context) {
        WxRecyclerView wxRecyclerViewA;
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f271181b == null) {
            Context context2 = null;
            v0 v0Var = new v0(LayoutInflater.from(context).inflate(R.layout.duy, (ViewGroup) null));
            this.f271181b = v0Var;
            WxRecyclerView wxRecyclerViewA2 = v0Var.a();
            if (wxRecyclerViewA2 != null) {
                wxRecyclerViewA2.setItemAnimator(new androidx.recyclerview.widget.z());
                v0 v0Var2 = this.f271181b;
                if (v0Var2 != null && (wxRecyclerViewA = v0Var2.a()) != null) {
                    context2 = wxRecyclerViewA.getContext();
                }
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context2);
                linearLayoutManager.Q(1);
                wxRecyclerViewA2.setLayoutManager(linearLayoutManager);
                wxRecyclerViewA2.setAdapter(this.f271182c);
            }
        }
        v0 v0Var3 = this.f271181b;
        kotlin.jvm.internal.o.d(v0Var3);
        View view = v0Var3.f263014a;
        kotlin.jvm.internal.o.f(view, "getInflateRootView(...)");
        return view;
    }

    @Override // yw0.n
    /* renamed from: c */
    public void b(mx4.b bVar) {
        WxRecyclerView wxRecyclerViewA;
        this.f271180a = bVar;
        if (bVar == null) {
            return;
        }
        List list = this.f271183d;
        if (list != null) {
            list.isEmpty();
        }
        List<mx4.a> list2 = bVar.f307687d;
        m0 m0Var = this.f271182c;
        m0Var.f271173d = list2;
        if (list2 != null) {
            for (mx4.a aVar : list2) {
                aVar.f307685g = bVar.f307688e;
                aVar.f307686h = bVar.f307689f;
            }
        }
        v0 v0Var = this.f271181b;
        if (v0Var != null && (wxRecyclerViewA = v0Var.a()) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerViewA, arrayList.toArray(), "com/tencent/mm/chatting/viewfactory/ContactListView", "updateViewModel", "(Lcom/tencent/mm/ui/chatting/contact/ContactListViewModel;)V", "Undefined", "scrollToPosition", "(I)V");
            wxRecyclerViewA.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerViewA, "com/tencent/mm/chatting/viewfactory/ContactListView", "updateViewModel", "(Lcom/tencent/mm/ui/chatting/contact/ContactListViewModel;)V", "Undefined", "scrollToPosition", "(I)V");
        }
        m0Var.notifyDataSetChanged();
        this.f271183d = bVar.f307687d;
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271180a;
    }
}
