package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import j42.s;
import java.util.List;
import nt0.w1;
import x90.x;

/* loaded from: classes2.dex */
public final class k extends c75.r {

    /* renamed from: e */
    public final String f114222e;

    public k(String finderAuthorUsername) {
        kotlin.jvm.internal.o.g(finderAuthorUsername, "finderAuthorUsername");
        this.f114222e = finderAuthorUsername;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dc_;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kf2.d item = (kf2.d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        x05.a.a((ImageView) holder.n(R.id.mkt), w1.s());
        TextView textView = (TextView) holder.n(R.id.q15);
        x xVar = (x) n0.c(x.class);
        Context context = holder.f20431e;
        String strC = s.c(context, 2);
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(context, strC));
        holder.n(R.id.q0c).setOnClickListener(new j(holder, this));
    }
}
