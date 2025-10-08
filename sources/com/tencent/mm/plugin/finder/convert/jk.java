package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.w26;

/* loaded from: classes2.dex */
public final class jk extends c75.r {

    /* renamed from: e */
    public static final ik f98118e = new ik(null);

    @Override // c75.r
    public int e() {
        return R.layout.ako;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        Object next;
        t42.e8 item = (t42.e8) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        y42.l0 l0Var = item.f360887d;
        LinkedList<w26> style = l0Var.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((w26) next).getInteger(2) == 21) {
                    break;
                }
            }
        }
        w26 w26Var = (w26) next;
        wq4.is isVar = w26Var != null ? (wq4.is) w26Var.getCustom(29) : null;
        FinderJumpInfo finderJumpInfo = l0Var.f429607a;
        if (isVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("CarouselCardConvert", "onBindViewHolder: carousel_card_style is null, jumpInfoId=" + finderJumpInfo.getJump_id(), null);
            return;
        }
        TextView textView = (TextView) holder.n(R.id.bd3);
        h12.f fVar = h12.f.f257991a;
        if (textView != null) {
            textView.setText(isVar.getString(1));
            fVar.k(textView, 14.0f, false);
        }
        TextView textView2 = (TextView) holder.n(R.id.bd0);
        if (textView2 != null) {
            textView2.setText(isVar.getString(2));
            fVar.k(textView2, 12.0f, false);
        }
        TextView textView3 = (TextView) holder.n(R.id.bcz);
        if (textView3 != null) {
            textView3.setText(isVar.getString(3));
            fVar.k(textView3, 12.0f, false);
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(isVar.getString(0), f40.f119622f), p1Var.h(oe2.o1.C));
        View viewN = holder.n(R.id.bd2);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        cVarB.c((ImageView) viewN);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(isVar.getString(4)) || item.f360888e != -1) {
            try {
                int color = item.f360888e;
                if (color == -1) {
                    color = Color.parseColor(isVar.getString(4));
                }
                holder.n(R.id.bd1).setBackgroundColor(color);
                ((ImageView) holder.n(R.id.gtg)).setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{color, 0}));
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("CarouselCardConvert", th6, "parse color crash, carouselStyle.bg_color=" + isVar.getString(4), new Object[0]);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("CarouselCardConvert", "onBindViewHolder: pos=" + i16 + ", title=" + isVar.getString(1) + ", desc=" + isVar.getString(2) + ", btn_wording=" + isVar.getString(3) + ", bg_color=" + isVar.getString(4) + ", jumpId=" + finderJumpInfo.getJump_id(), null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        ik ikVar = f98118e;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        layoutParams.width = ikVar.a(context);
    }
}
