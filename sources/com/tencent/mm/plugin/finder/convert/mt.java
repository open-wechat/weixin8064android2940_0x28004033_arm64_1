package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes.dex */
public final class mt extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b8g;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.o1 item = (sf2.o1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.mfh);
        Context context = holder.f20431e;
        if (viewN != null) {
            viewN.setBackground(context.getResources().getDrawable(R.color.BW_0));
        }
        TextView textView = (TextView) holder.n(R.id.me_);
        if (textView != null) {
            textView.setTextSize(1, 15.0f);
        }
        TextView textView2 = (TextView) holder.n(R.id.me_);
        if (textView2 != null) {
            textView2.setTextColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
        }
        TextView textView3 = (TextView) holder.n(R.id.me_);
        if (textView3 != null) {
            textView3.setText(context.getResources().getString(R.string.f2x, "\"" + item.f355498d + '\"'));
        }
        TextView textView4 = (TextView) holder.n(R.id.me_);
        if (textView4 != null) {
            textView4.setTag(R.id.g1x, item.f355498d);
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.me9);
        if (weImageView != null) {
            weImageView.setIconColor(context.getResources().getColor(R.color.BW_100_Alpha_0_8));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
