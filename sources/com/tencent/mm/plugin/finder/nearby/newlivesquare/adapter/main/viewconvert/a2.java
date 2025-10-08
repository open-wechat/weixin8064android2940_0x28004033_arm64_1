package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.LiveTabJumpersItemConvertFactory;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.List;
import wq4.al2;

/* loaded from: classes2.dex */
public class a2 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public al2 f114649e;

    public a2(rg2.y2 outsideEventListener, rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(outsideEventListener, "outsideEventListener");
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45351c70;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.t item = (ug2.t) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        w1 w1Var = new w1(this);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.lqa);
        kotlin.jvm.internal.o.d(wxRecyclerView);
        c75.o.b(wxRecyclerView, new x1(holder), c75.k.f20390d);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        tg2.g gVar = new tg2.g(new LiveTabJumpersItemConvertFactory(), item.f372875e);
        gVar.f20416o = new y1(item, this);
        wxRecyclerView.setAdapter(gVar);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(holder.f20431e);
        linearLayoutManager.Q(0);
        wxRecyclerView.setLayoutManager(linearLayoutManager);
        holder.f20434h = w1Var;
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
        this.f114649e = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.lqa);
        if (wxRecyclerView != null) {
            s65.a1.g(wxRecyclerView, new z1(this));
        }
    }
}
