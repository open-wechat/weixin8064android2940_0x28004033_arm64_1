package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class sp extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.zk f98849e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f98850f;

    public sp(com.tencent.mm.plugin.finder.feed.zk contract) {
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f98849e = contract;
        this.f98850f = oh5.h.a(qp.f98676d);
    }

    @Override // c75.r
    public int e() {
        return R.layout.b4i;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        View viewN = holder.n(R.id.f40094ah4);
        oh5.g gVar = this.f98850f;
        ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
        layoutParams.height = fi5.d.b((((Number) ((oh5.n) gVar).getValue()).intValue() / 16.0f) * 9.0f);
        com.tencent.mm.sdk.platformtools.m2.j("FinderNewStyleBigCardConvert", "onCreateViewHolder: screenWidth=" + ((Number) ((oh5.n) gVar).getValue()).intValue() + ", height=" + layoutParams.height, null);
        TextView textView = (TextView) holder.n(R.id.ah7);
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
    }

    public com.tencent.mm.plugin.finder.feed.zk n() {
        return this.f98849e;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x034e  */
    @Override // c75.r
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r23, sf2.r1 r24, int r25, int r26, boolean r27, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 997
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.sp.h(c75.s0, sf2.r1, int, int, boolean, java.util.List):void");
    }
}
