package com.tencent.mm.plugin.address.ui;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes10.dex */
public final class u0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f70258e;

    public u0(m1 m1Var) {
        this.f70258e = m1Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.cji;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        v0 addressItem = (v0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(addressItem, "addressItem");
        ((TextView) holder.n(R.id.f39470m9)).setText(addressItem.f70261d.f70006d);
        ((WeImageView) holder.n(R.id.nh8)).setVisibility(this.f70258e.D.contains(addressItem.f70261d) ? 0 : 4);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
