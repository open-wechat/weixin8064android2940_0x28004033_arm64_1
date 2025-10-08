package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.HeadLivingItemConvertFactory;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class l0 extends c75.r {

    /* renamed from: e */
    public final Context f114851e;

    public l0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f114851e = context;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6o;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.i item = (ug2.i) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.m8y);
        if (wxRecyclerView.getItemDecorationCount() > 0) {
            wxRecyclerView.S0(0);
        }
        ArrayList arrayList = new ArrayList();
        for (int i18 = 0; i18 < 6; i18++) {
            arrayList.add(new ug2.h());
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        wxRecyclerView.setAdapter(new tg2.f(new HeadLivingItemConvertFactory((MMActivity) context, false, false, 0, false, 16, null), arrayList));
        wxRecyclerView.N(new k0(this, arrayList));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.Q(0);
        wxRecyclerView.setLayoutManager(linearLayoutManager);
    }
}
