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
public class ak extends qj {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(com.tencent.mm.plugin.finder.view.m9 controller) {
        super(controller, R.layout.aiw);
        kotlin.jvm.internal.o.g(controller, "controller");
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.n(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.n(R.id.jef);
        if (item.getFeedObject().getMediaList().size() > 1) {
            imageView.setImageDrawable(com.tencent.mm.ui.gk.e(imageView.getContext(), R.raw.icons_filled_album, is4.a.d(imageView.getContext(), R.color.f35393an)));
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        q04 q04Var = (q04) ph5.n0.V(item.getFeedObject().getMediaList());
        ImageView imageView2 = (ImageView) holder.n(R.id.f43475o70);
        ((WeImageView) holder.n(R.id.i1n)).setImageDrawable(fv4.a.e(holder.f20431e.getResources(), R.raw.icon_filled_awesome, 0.0f));
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), p1Var.h(oe2.o1.f319025d));
        a20 a20Var = a20.f118939a;
        cVarB.f247286e = ((Number) ((o32.g) ((oh5.n) a20.f119120m1).getValue()).p()).intValue() > 0 ? new kj0.g(null, new mj0.n(imageView2), 1, null) : null;
        kotlin.jvm.internal.o.d(imageView2);
        cVarB.c(imageView2);
    }
}
