package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;
import wq4.af0;
import wq4.ff0;

/* loaded from: classes9.dex */
public final class g2 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final String f97824e;

    /* renamed from: f, reason: collision with root package name */
    public final int f97825f;

    /* renamed from: g, reason: collision with root package name */
    public final String f97826g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f97827h;

    public g2(String finderUserName, int i16, String sdkRequestID, boolean z16) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        this.f97824e = finderUserName;
        this.f97825f = i16;
        this.f97826g = sdkRequestID;
        this.f97827h = z16;
    }

    @Override // c75.r
    public int e() {
        return this.f97827h ? R.layout.f44890dc2 : R.layout.ces;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.n0 item = (sf2.n0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.d_l);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        ImageView imageView = (ImageView) viewN;
        boolean z17 = this.f97827h;
        af0 af0Var = item.f355480d;
        if (z17) {
            TextView textView = (TextView) holder.n(R.id.saj);
            Object[] objArr = new Object[1];
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            ff0 ff0Var = af0Var.f394732z;
            long j16 = ff0Var != null ? ff0Var.f399018d : 0L;
            ((f12.a1) qaVar).getClass();
            objArr[0] = md2.k4.f304092a.T(j16, 4);
            textView.setText(holder.f20431e.getString(R.string.dee, objArr));
        }
        ((com.tencent.mm.feature.emoji.i0) ((com.tencent.mm.feature.emoji.api.u5) bv4.n0.c(com.tencent.mm.feature.emoji.api.u5.class))).getClass();
        up.h.f374649a.d(ru1.m.i(af0Var), imageView, null);
        holder.itemView.setOnClickListener(new f2(holder, item, this));
    }
}
