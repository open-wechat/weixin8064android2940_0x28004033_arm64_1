package com.tencent.mm.plugin.textstatus.convert.album;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.TextStatusCircleIconLayout;
import com.tencent.mm.ui.oj;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class d extends r {

    /* renamed from: e, reason: collision with root package name */
    public final b f163313e;

    public d(b onItemClickListener) {
        o.g(onItemClickListener, "onItemClickListener");
        this.f163313e = onItemClickListener;
    }

    @Override // c75.r
    public int e() {
        return R.layout.czk;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        u54.c item = (u54.c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.f43599om4);
        TextStatusCircleIconLayout textStatusCircleIconLayout = (TextStatusCircleIconLayout) holder.n(R.id.f41756h75);
        textView.setText(item.f370163g);
        oj.p0(textView.getPaint());
        List list2 = item.f370161e;
        boolean z17 = list2 == null || list2.isEmpty();
        Context context = holder.f20431e;
        if (z17) {
            textView.setTextColor(is4.a.d(context, R.color.f36062tk));
            textStatusCircleIconLayout.setVisibility(4);
        } else {
            textView.setTextColor(is4.a.d(context, R.color.f35557fa));
            textStatusCircleIconLayout.setVisibility(0);
            textStatusCircleIconLayout.b(item.f370161e, item.f370162f);
            holder.itemView.setOnClickListener(new c(this, holder, item));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
