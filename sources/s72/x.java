package s72;

import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f353458d;

    /* renamed from: e */
    public final /* synthetic */ List f353459e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var, List list) {
        super(0);
        this.f353458d = d0Var;
        this.f353459e = list;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f353458d;
        MaxHeightWxRecyclerView maxHeightWxRecyclerViewN3 = d0Var.N3();
        if (maxHeightWxRecyclerViewN3 != null) {
            maxHeightWxRecyclerViewN3.setVisibility(0);
        }
        r72.d dVar = d0Var.f352872g;
        if (dVar != null) {
            List list = this.f353459e;
            kotlin.jvm.internal.o.g(list, "new");
            LinkedList linkedList = dVar.f342950n;
            int size = linkedList.size();
            linkedList.addAll(list);
            dVar.notifyItemRangeInserted(size, list.size());
        }
        MaxHeightWxRecyclerView maxHeightWxRecyclerViewN32 = d0Var.N3();
        if (maxHeightWxRecyclerViewN32 != null) {
            maxHeightWxRecyclerViewN32.post(new w(d0Var));
        }
        d0Var.O3();
        return oh5.f0.f319900a;
    }
}
