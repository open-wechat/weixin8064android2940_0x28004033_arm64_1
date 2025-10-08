package e72;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class g extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final LiveRoomControllerStore H;
    public WxRecyclerView I;

    /* renamed from: J */
    public final LinkedList f219538J;
    public final oh5.g K;
    public final oh5.g L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, LiveRoomControllerStore store) {
        super(context, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(store, "store");
        this.H = store;
        this.f219538J = new LinkedList();
        this.K = oh5.h.a(new b(context));
        this.L = oh5.h.a(new f(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.rpw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
        this.I = wxRecyclerView;
        Context context = this.f111497e;
        wxRecyclerView.setLayoutManager(new GridLayoutManager(context, 5, 1, false));
        WxRecyclerView wxRecyclerView2 = this.I;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("rv");
            throw null;
        }
        wxRecyclerView2.setAdapter((e) ((oh5.n) this.L).getValue());
        M(context.getDrawable(R.drawable.clh));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        LinkedList linkedList;
        super.I(d0Var, z16, i16);
        LinkedList linkedList2 = this.f219538J;
        linkedList2.clear();
        d0 d0Var2 = (d0) this.H.controller(d0.class);
        if (d0Var2 != null && (linkedList = d0Var2.f219525q) != null) {
            linkedList2.addAll(linkedList);
        }
        ((e) ((oh5.n) this.L).getValue()).notifyDataSetChanged();
        int i17 = 0;
        for (Object obj : linkedList2) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            o oVar = (o) obj;
            l lVar = oVar instanceof l ? (l) oVar : null;
            if (lVar != null) {
                lVar.F(i17);
            }
            i17 = i18;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dr8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 0;
    }
}
