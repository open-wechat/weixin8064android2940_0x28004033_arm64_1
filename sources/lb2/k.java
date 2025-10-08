package lb2;

import android.view.View;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.micintercom.MicIntercomConvertFactory;
import com.tencent.mm.plugin.finder.live.micintercom.widget.LiveMicIntercomWidget$1$1;
import com.tencent.mm.plugin.finder.live.widget.a1;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.d0;
import xd2.z;

/* loaded from: classes.dex */
public final class k extends a1 {

    /* renamed from: f, reason: collision with root package name */
    public final RecyclerView f297365f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f297366g;

    /* renamed from: h, reason: collision with root package name */
    public z f297367h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f297368i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f297369m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(View root, y owner, tb2.e liveBuContext, di5.l event) {
        super(owner);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(liveBuContext, "liveBuContext");
        kotlin.jvm.internal.o.g(event, "event");
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.f42297jj5);
        this.f297365f = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f297366g = arrayList;
        this.f297368i = oh5.h.a(new j(root, this));
        this.f297369m = oh5.h.a(new i(root, this, event));
        LiveMicIntercomWidget$1$1 liveMicIntercomWidget$1$1 = new LiveMicIntercomWidget$1$1(recyclerView.getRootView().getContext());
        liveMicIntercomWidget$1$1.Q(0);
        recyclerView.setLayoutManager(liveMicIntercomWidget$1$1);
        recyclerView.N(new e(root));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new MicIntercomConvertFactory(), arrayList, false);
        wxRecyclerAdapter.f20416o = new f(this);
        recyclerView.setAdapter(wxRecyclerAdapter);
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = this.f297366g;
        arrayList2.clear();
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList(d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(new jb2.d((z) it.next()));
            }
            arrayList2.addAll(arrayList3);
        }
        c2 adapter = this.f297365f.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
