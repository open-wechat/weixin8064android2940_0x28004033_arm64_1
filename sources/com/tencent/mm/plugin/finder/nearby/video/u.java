package com.tencent.mm.plugin.finder.nearby.video;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bg2.u1;
import c75.s0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import fk2.f3;
import fk2.i0;
import java.util.ArrayList;
import org.json.JSONException;
import ph5.n0;
import sf2.j5;
import wq4.al2;

/* loaded from: classes9.dex */
public final class u implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f115284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f115285e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f115286f;

    public u(ArrayList arrayList, d0 d0Var, RecyclerView recyclerView) {
        this.f115284d = arrayList;
        this.f115285e = d0Var;
        this.f115286f = recyclerView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return;
        }
        int i17 = i16 - iX;
        ArrayList arrayList = this.f115284d;
        Object obj = arrayList.get(i17);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        j5 j5Var = (j5) obj;
        Intent intent = new Intent();
        fz fzVar = jz.f126821y1;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
        j5 j5Var2 = (j5) n0.Y(arrayList, i17);
        d0 d0Var = this.f115285e;
        d0Var.f115243i = i17;
        BaseFinderFeed baseFinderFeed = j5Var2 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var2 : null;
        if (baseFinderFeed != null) {
            ArrayList arrayList2 = this.f115284d;
            RecyclerView recyclerView = this.f115286f;
            if (baseFinderFeed.getFeedObject().isLiveFeed()) {
                u1 u1Var = d0Var.f115244m;
                String string = d0Var.a().getString(1);
                String str = string == null ? "" : string;
                String string2 = d0Var.a().getString(2);
                u1.d(u1Var, j5Var, i16, i17, view, arrayList2, str, string2 == null ? "" : string2, recyclerView, 0L, 256, null);
            } else {
                intent.putExtra("feed_object_id", baseFinderFeed.getItemId());
                intent.putExtra("feed_object_nonceId", baseFinderFeed.getFeedObject().getObjectNonceId());
                intent.putExtra("tab_type", 10);
                intent.putExtra("key_reuqest_scene", 17);
                intent.putExtra("key_comment_scene", 16);
                intent.putExtra("key_from_comment_scene", 15);
                z22.u uVar = z22.u.f441242d;
                RecyclerView recyclerView2 = d0Var.getRecyclerView();
                long itemId = baseFinderFeed.getItemId();
                a aVar = d0Var.f115240f;
                kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.video.NearbyVideoPresenter");
                z22.x.e(intent, view, 0L, false, false, z22.u.ya(uVar, recyclerView2, itemId, ((NearbyVideoPresenter) aVar).getFeedLoader().getDataListJustForAdapter(), null, 8, null), 14, null);
                ((j0) bv4.n0.c(j0.class)).Ie(d0Var.f115238d, intent, x41.g.CTRL_INDEX, false);
            }
        }
        AbsNearByFragment fragment = d0Var.f115239e;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        jz jzVar = (jz) d05.z.f207384a.b(fragment).a(jz.class);
        if (jzVar != null) {
            al2 al2VarJ3 = jzVar.J3();
            bv4.m mVarC = bv4.n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3.vb((f3) mVarC, al2VarJ3, j5Var.getItemId(), d0Var.e().getRecyclerView(), 0, null, 0L, null, 120, null);
            i0.f230361a.b(al2VarJ3, j5Var, 18);
        }
    }
}
