package com.tencent.mm.plugin.finder.live.ui.at;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bu0.j1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.MaskLayout;
import java.util.List;
import md2.j4;
import mx0.b0;
import nt0.x7;
import ox0.i2;
import rt.z;
import tw4.s8;
import xt.y;
import yt.b3;

/* loaded from: classes7.dex */
public final class q extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f109364e;

    public q(Boolean bool) {
        this.f109364e = bool;
    }

    @Override // c75.r
    public int e() {
        return R.layout.anx;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        com.tencent.mm.plugin.finder.ui.at.s item = (com.tencent.mm.plugin.finder.ui.at.s) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.itemView.getContext();
        MaskLayout maskLayout = (MaskLayout) holder.itemView.findViewById(R.id.a5y);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.a5z);
        View contentView = maskLayout.getContentView();
        kotlin.jvm.internal.o.e(contentView, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) contentView;
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = this.f109364e;
        textView.setTextColor(kotlin.jvm.internal.o.b(bool2, bool) ? Color.parseColor("#CCFFFFFF") : context.getResources().getColor(R.color.f36248yk));
        if (kotlin.jvm.internal.o.b(bool2, bool)) {
            holder.itemView.findViewById(R.id.a5x).setBackgroundDrawable(context.getResources().getDrawable(R.drawable.f38336vy));
        }
        d3 d3Var = item.f121234e;
        if (kotlin.jvm.internal.o.b("notify@all", d3Var.h1())) {
            imageView.setImageBitmap(x.G0(context.getResources().getDrawable(R.raw.icons_filled_red_chatroom)));
            textView.setText(context.getResources().getString(R.string.f47375d63));
            return;
        }
        z zVar = (z) n0.c(z.class);
        View contentView2 = maskLayout.getContentView();
        kotlin.jvm.internal.o.e(contentView2, "null cannot be cast to non-null type android.widget.ImageView");
        ((w) zVar).aa((ImageView) contentView2, d3Var.h1());
        if (d3Var.l1() == 0 || x7.b() == null) {
            maskLayout.setMaskDrawable(null);
        } else {
            String strB = ((o24.d) x7.b()).b(d3Var.l1(), false);
            if (strB != null) {
                ((y) ((b3) n0.c(b3.class))).getClass();
                maskLayout.b(j1.b(strB, 1.5f), s8.SUBSCRIPT_DRAWABLE_DIRECTION_BOTTOM_RIGHT);
            } else {
                maskLayout.setMaskDrawable(null);
            }
        }
        String strP = j4.f304079a.p(d3Var.h1(), d3Var.S0(), false);
        if (d3.d4(d3Var.h1())) {
            ((i2) ((b0) n0.c(b0.class))).Ra(context, textView, strP, d3Var.V0(), d3Var.O0(), (int) textView.getTextSize());
        } else {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(a0.j(context, strP, textSize));
        }
        if (!item.f121238i) {
            TextView textView2 = (TextView) holder.itemView.findViewById(R.id.bde);
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.bde);
        if (textView3 != null) {
            textView3.setText(item.f121240n);
            textView3.setVisibility(0);
            if (kotlin.jvm.internal.o.b(bool2, bool)) {
                textView3.setBackgroundColor(Color.parseColor("#0DFFFFFF"));
                textView3.setTextColor(Color.parseColor("#80FFFFFF"));
            }
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
