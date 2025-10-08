package com.tencent.mm.plugin.finder.lottery.history;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import qp4.m1;
import sf2.v2;
import wq4.x05;

/* loaded from: classes.dex */
public final class i extends r {
    @Override // c75.r
    public int e() {
        return R.layout.ats;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        v2 item = (v2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.f20435i = item;
        Context context = holder.f20431e;
        Resources resources = context.getResources();
        TextView textView = (TextView) holder.n(R.id.ir8);
        x05 x05Var = item.f355632d;
        String string = x05Var.getString(2);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
        String string2 = x05Var.getString(2);
        String str = string2 != null ? string2 : "";
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str != null) {
            TextView textView2 = (TextView) holder.n(R.id.isl);
            textView2.setText(str);
            textView2.getVisibility();
        } else {
            ((TextView) holder.n(R.id.isl)).getVisibility();
        }
        if (x05Var.getInteger(0) == 2) {
            holder.n(R.id.tf7).setBackgroundColor(Color.parseColor("#215CB5"));
            ((WeImageView) holder.n(R.id.tf6)).setIconColor(resources.getColor(R.color.aay));
            ((WeImageView) holder.n(R.id.tf6)).setImageDrawable(gk.e(context, R.raw.icons_filled_gift_chatting, resources.getColor(R.color.aay)));
        } else {
            holder.n(R.id.tf7).setBackgroundColor(Color.parseColor("#FA5151"));
            ((WeImageView) holder.n(R.id.tf6)).setIconColor(resources.getColor(R.color.aay));
            ((WeImageView) holder.n(R.id.tf6)).setImageDrawable(gk.e(context, R.raw.icons_filled_reward_new, resources.getColor(R.color.aay)));
        }
        ((TextView) holder.n(R.id.ir8)).setText(m1.g(context.getString(R.string.ley), x05Var.getLong(1) * 1000));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
