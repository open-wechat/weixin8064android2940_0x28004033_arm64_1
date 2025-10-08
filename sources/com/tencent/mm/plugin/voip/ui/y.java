package com.tencent.mm.plugin.voip.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class y extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.p f166983e;

    public y(di5.p onClickDelete) {
        kotlin.jvm.internal.o.g(onClickDelete, "onClickDelete");
        this.f166983e = onClickDelete;
    }

    @Override // c75.r
    public int e() {
        return R.layout.cge;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        w item = (w) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder();
        int i18 = item.f166971d;
        sb6.append(i18 != 2 ? i18 != 4 ? i18 != 8 ? i18 != 16 ? i18 != 32 ? "\u672a\u77e5\u7f16\u7801" : "Vcodec\u6df7\u5206\u8f6f\u7f16" : "Vcodec2\u8f6f\u7f16" : "264\u786c\u7f16" : "265\u786c\u7f16" : "Vcodec\u8f6f\u7f16");
        sb6.append("  ");
        int i19 = item.f166972e;
        sb6.append(i19 != 4 ? i19 != 6 ? i19 != 8 ? i19 != 10 ? i19 != 12 ? "\u672a\u77e5\u5206\u8fa8\u7387" : "1920p" : "1280p" : "640p" : "480p" : "320p");
        sb6.append("  ");
        sb6.append(item.f166977m);
        sb6.append("kbps  ");
        sb6.append(item.f166973f);
        sb6.append("fps  ");
        sb6.append(item.f166975h);
        sb6.append('\u79d2');
        holder.q(R.id.o3b, sb6.toString());
        holder.n(R.id.f40661ct2).setOnClickListener(new x(this, holder, item));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
