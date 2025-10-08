package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes7.dex */
public final class o extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final u f163341e;

    public o(u onItemClickListener) {
        kotlin.jvm.internal.o.g(onItemClickListener, "onItemClickListener");
        this.f163341e = onItemClickListener;
    }

    @Override // c75.r
    public int e() {
        return R.layout.cz9;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a64.d item = (a64.d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.onk);
        textView.setText(item.f1452d);
        oj.p0(textView.getPaint());
        ImageView imageView = (ImageView) holder.n(R.id.hap);
        p64.f.U(p64.i.a(), imageView, item.f1453e, null, null, null, false, false, 124, null);
        imageView.setAlpha(0.8f);
        holder.itemView.setOnClickListener(new n(item, this));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
