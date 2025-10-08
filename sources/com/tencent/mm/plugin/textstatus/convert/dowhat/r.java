package com.tencent.mm.plugin.textstatus.convert.dowhat;

import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.TextStatusRecentStatusView;
import java.util.List;

/* loaded from: classes7.dex */
public final class r extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final v f163344e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f163345f;

    public r(v mOnItemClickListener, di5.a aVar) {
        kotlin.jvm.internal.o.g(mOnItemClickListener, "mOnItemClickListener");
        this.f163344e = mOnItemClickListener;
        this.f163345f = aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.cz_;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a64.f item = (a64.f) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextStatusRecentStatusView textStatusRecentStatusView = (TextStatusRecentStatusView) holder.n(R.id.lm7);
        textStatusRecentStatusView.setOnItemClickListener(this.f163344e);
        textStatusRecentStatusView.setOnRemoveListener(this.f163345f);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
