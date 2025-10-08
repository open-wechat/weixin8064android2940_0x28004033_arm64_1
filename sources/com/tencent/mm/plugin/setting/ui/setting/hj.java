package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class hj extends c75.r {
    public hj(kj kjVar) {
    }

    @Override // c75.r
    public int e() {
        return R.layout.bj7;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        lj data = (lj) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(data, "data");
        ((TextView) holder.n(R.id.odf)).setText(data.f151782d);
        ((TextView) holder.n(R.id.cut)).setText(data.f151783e);
        ((TextView) holder.n(R.id.o7z)).setText(data.f151784f);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
