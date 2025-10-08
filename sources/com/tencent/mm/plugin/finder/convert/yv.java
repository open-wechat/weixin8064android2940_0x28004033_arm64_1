package com.tencent.mm.plugin.finder.convert;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public final class yv extends qj {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(com.tencent.mm.plugin.finder.view.m9 controller) {
        super(controller, R.layout.aiw);
        kotlin.jvm.internal.o.g(controller, "controller");
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.n(holder, item, i16, i17, z16, list);
        q04 q04Var = (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        ImageView imageView = (ImageView) holder.n(R.id.f43475o70);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16));
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (zK0) {
            gj0.c cVarB = p1Var.e().b(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), p1Var.h(oe2.o1.f319025d));
            a20 a20Var = a20.f118939a;
            cVarB.f247286e = ((Number) ((o32.g) ((oh5.n) a20.f119120m1).getValue()).p()).intValue() > 0 ? new kj0.g(null, new mj0.n(imageView), 1, null) : null;
            kotlin.jvm.internal.o.d(imageView);
            cVarB.c(imageView);
        } else {
            gj0.c cVarB2 = p1Var.e().b(new oe2.a4(q04Var, f40.f119621e, null, 4, null), p1Var.h(oe2.o1.f319025d));
            a20 a20Var2 = a20.f118939a;
            cVarB2.f247286e = ((Number) ((o32.g) ((oh5.n) a20.f119120m1).getValue()).p()).intValue() > 0 ? new kj0.g(null, new mj0.n(imageView), 1, null) : null;
            kotlin.jvm.internal.o.d(imageView);
            cVarB2.c(imageView);
        }
        ((WeImageView) holder.n(R.id.i1n)).setImageDrawable(fv4.a.e(holder.f20431e.getResources(), R.raw.icon_filled_awesome, 0.0f));
    }
}
