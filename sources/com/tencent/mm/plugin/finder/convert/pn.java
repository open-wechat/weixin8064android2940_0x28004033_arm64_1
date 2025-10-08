package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class pn extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f98580e;

    public pn(boolean z16) {
        this.f98580e = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b3g;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        if (this.f98580e) {
            View viewN = holder.n(R.id.jru);
            Context context = holder.f20431e;
            viewN.setPadding(0, context.getResources().getDimensionPixelOffset(R.dimen.f36518cz), 0, context.getResources().getDimensionPixelOffset(R.dimen.f36506cn));
        }
    }
}
