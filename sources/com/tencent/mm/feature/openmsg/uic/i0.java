package com.tencent.mm.feature.openmsg.uic;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;

/* loaded from: classes3.dex */
public final class i0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f63394e;

    public i0(n0 n0Var) {
        this.f63394e = n0Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45362ea0;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j0 item = (j0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        RelativeLayout relativeLayout = (RelativeLayout) holder.n(R.id.f40690sr4);
        boolean z17 = item.f63397d;
        n0 n0Var = this.f63394e;
        if (z17) {
            kotlin.jvm.internal.o.d(relativeLayout);
            n0.J3(n0Var, relativeLayout, 0);
        } else {
            kotlin.jvm.internal.o.d(relativeLayout);
            n0.J3(n0Var, relativeLayout, yq.h.a(a3.f181960a, 20));
        }
        relativeLayout.setOnClickListener(new h0(n0Var));
        ((ImageView) holder.n(R.id.h6y)).setImageResource(R.drawable.d2s);
        ((TextView) holder.n(R.id.k3s)).setText(a3.f181960a.getString(R.string.f48482o20));
    }
}
