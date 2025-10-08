package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class ul implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cm f128028d;

    public ul(cm cmVar) {
        this.f128028d = cmVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException, Resources.NotFoundException {
        Object[] objArr;
        oh5.f0 f0Var;
        h42.p pVarS3;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.plugin.finder.playlist.a2 a2Var = (com.tencent.mm.plugin.finder.playlist.a2) holder.f20435i;
        StringBuilder sb6 = new StringBuilder("onItemClick: position:");
        sb6.append(i16);
        sb6.append(", item:");
        sb6.append(a2Var.getItemId());
        sb6.append(", scene:");
        cm cmVar = this.f128028d;
        sb6.append(cmVar.f125999o);
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", sb6.toString(), null);
        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(a2Var.getFeedObject());
        sf2.r1 r1Var = baseFinderFeedP instanceof sf2.r1 ? (sf2.r1) baseFinderFeedP : null;
        if (r1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "focusFeed " + j42.w.c(r1Var, i16), null);
            if (!cmVar.F3(cmVar.E3()) || cmVar.f126001q == null) {
                return;
            }
            com.tencent.mm.plugin.finder.playlist.a2 a2Var2 = cmVar.f126000p;
            if (a2Var2 != null) {
                a2Var2.f115352d = false;
            }
            a2Var.f115352d = true;
            cmVar.f126000p = a2Var;
            com.tencent.mm.plugin.finder.feed.zk zkVar = cmVar.f125992e;
            if (zkVar == null) {
                kotlin.jvm.internal.o.o("longVideoShareContract");
                throw null;
            }
            zkVar.f105447s.f102006a = null;
            ((com.tencent.mm.plugin.finder.convert.lm) ((oh5.n) zkVar.f105442n).getValue()).h(zkVar.f(), r1Var, 0, 0, false, null);
            MMActivity context = zkVar.f105435d;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            if (jzVar != null && (pVarS3 = jzVar.S3()) != null) {
                h42.r rVar = new h42.r(2);
                rVar.f258962e = r1Var;
                pVarS3.f258957d = r1Var;
                rVar.f258964g = pVarS3.f258955b;
                rVar.f258963f = r1Var.getItemId();
                pVarS3.f258955b = r1Var.getItemId();
                pVarS3.a(rVar);
            }
            ((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) zkVar.f105441m).getValue()).x0(r1Var.getFeedObject().getId(), r1Var.getFeedObject().getObjectNonceId(), zkVar.f105438g, r1Var.getFeedObject().getFeedObject().getSecondaryShowFlag() != 1, r1Var.getFeedObject().getUserName(), (32 & 32) != 0 ? -1 : 0, (32 & 64) != 0 ? com.tencent.mm.plugin.finder.feed.model.z.f102620d : com.tencent.mm.plugin.finder.feed.model.z.f102621e);
            cmVar.G3(i16);
            WxRecyclerAdapter wxRecyclerAdapter = cmVar.f126002r;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
            f0Var = oh5.f0.f319900a;
            objArr = null;
        } else {
            objArr = null;
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalCollectionUIC", "focusFeed invalid type " + j42.w.c(a2Var, i16), objArr);
        }
    }
}
