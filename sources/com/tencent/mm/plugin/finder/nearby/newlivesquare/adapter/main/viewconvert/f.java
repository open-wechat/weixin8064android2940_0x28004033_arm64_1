package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.AdItemConvertFactory;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;
import wq4.al2;

/* loaded from: classes9.dex */
public class f extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public sg2.e f114726e;

    /* renamed from: f, reason: collision with root package name */
    public al2 f114727f;

    public f(rg2.y2 outsideEventListener, rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(outsideEventListener, "outsideEventListener");
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6m;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.b item = (ug2.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Object obj = holder.f20434h;
        if (obj != null && (obj instanceof d)) {
            ((d) obj).f114692a.b(null);
        }
        holder.f20434h = null;
        d dVar = new d(this);
        RecyclerView recyclerView = (WxRecyclerView) holder.n(R.id.m8q);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) context;
        ArrayList arrayList = item.f372831e;
        tg2.a aVar = new tg2.a(new AdItemConvertFactory(mMActivity, false, false, 0, arrayList.size() > 1), arrayList);
        aVar.f20416o = new e(item, this);
        if (recyclerView != null) {
            recyclerView.setAdapter(aVar);
        }
        dVar.f114692a.b(recyclerView);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new FinderStaggeredGridLayoutManager(1, 0));
        }
        holder.f20434h = dVar;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f114726e = new sg2.e(al2VarJ3, (MMActivity) context, null, 0, null, 16, null);
        this.f114727f = al2VarJ3;
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("AdListConvert", "#onViewRecycled holder=" + holder, null);
        Object obj = holder.f20434h;
        if (obj != null && (obj instanceof d)) {
            ((d) obj).f114692a.b(null);
        }
        holder.f20434h = null;
    }
}
