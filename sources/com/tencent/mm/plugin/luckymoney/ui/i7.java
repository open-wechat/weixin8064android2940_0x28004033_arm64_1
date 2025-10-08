package com.tencent.mm.plugin.luckymoney.ui;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes10.dex */
public final class i7 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138398e;

    public i7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138398e = luckyMoneyNewDetailUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.bv7;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        e7 item = (e7) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.plugin.luckymoney.model.u4 u4Var = item.f138208d;
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138398e;
        if (luckyMoneyNewDetailUI.K2 == 7) {
            holder.s(R.id.j6l, 8);
        } else {
            View viewN = holder.n(R.id.j6l);
            com.tencent.mm.plugin.luckymoney.model.z4.b(viewN instanceof ImageView ? (ImageView) viewN : null, u4Var != null ? u4Var.f136926e : null, u4Var != null ? u4Var.f136932n : null);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var != null ? u4Var.f136929h : null)) {
            holder.s(R.id.j6k, 8);
        } else {
            AppCompatActivity context = luckyMoneyNewDetailUI.getContext();
            View viewN2 = holder.n(R.id.j6k);
            com.tencent.mm.plugin.luckymoney.model.z4.E(context, viewN2 instanceof TextView ? (TextView) viewN2 : null, u4Var != null ? u4Var.f136929h : null);
            holder.s(R.id.j6k, 0);
        }
        holder.q(R.id.j6q, com.tencent.mm.plugin.luckymoney.model.z4.f(luckyMoneyNewDetailUI.getContext(), com.tencent.mm.sdk.platformtools.x8.U(u4Var != null ? u4Var.f136928g : null, 0L) * 1000));
        holder.s(R.id.j6q, 0);
        holder.s(R.id.j6r, 8);
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var != null ? u4Var.f136934p : null)) {
            if (u4Var != null && u4Var.f136935q) {
                holder.q(R.id.j6p, "");
                View viewN3 = holder.n(R.id.j6p);
                TextView textView = viewN3 instanceof TextView ? (TextView) viewN3 : null;
                Object[] objArr = new Object[1];
                objArr[0] = u4Var != null ? u4Var.f136932n : null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[tryGetReceiveName] username: %s", objArr);
                if (textView != null) {
                    textView.setTag(u4Var != null ? u4Var.f136932n : null);
                }
                ((HashSet) luckyMoneyNewDetailUI.f137505l2).add(u4Var != null ? u4Var.f136932n : null);
                ((nt0.w6) nt0.x7.a()).a(u4Var != null ? u4Var.f136932n : null, "", new h7(u4Var, luckyMoneyNewDetailUI, textView));
            } else {
                AppCompatActivity context2 = luckyMoneyNewDetailUI.getContext();
                View viewN4 = holder.n(R.id.j6p);
                com.tencent.mm.plugin.luckymoney.model.z4.E(context2, viewN4 instanceof TextView ? (TextView) viewN4 : null, u4Var != null ? u4Var.f136925d : null);
            }
        } else {
            View viewN5 = holder.n(R.id.j6p);
            TextView textView2 = viewN5 instanceof TextView ? (TextView) viewN5 : null;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context3 = luckyMoneyNewDetailUI.getContext();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(u4Var != null ? u4Var.f136925d : null);
            sb6.append(u4Var != null ? u4Var.f136934p : null);
            String string = sb6.toString();
            float textSize = textView2 != null ? textView2.getTextSize() : 0.0f;
            ((w90.e) xVar).getClass();
            SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context3, string, textSize);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context4 = luckyMoneyNewDetailUI.getContext();
            String str = u4Var != null ? u4Var.f136925d : null;
            float textSize2 = textView2 != null ? textView2.getTextSize() : 0.0f;
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(context4, str, textSize2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringJ);
            spannableStringBuilder.setSpan(new com.tencent.mm.plugin.wallet_core.ui.d7("#FA9D3B", f7.f138262a), spannableStringJ2.length(), spannableStringJ.length(), 18);
            if (textView2 != null) {
                textView2.setText(spannableStringBuilder);
            }
        }
        AppCompatActivity context5 = luckyMoneyNewDetailUI.getContext();
        Object[] objArr2 = new Object[1];
        objArr2[0] = com.tencent.mm.wallet_core.ui.r1.o((u4Var != null ? u4Var.f136927f : 0L) / 100.0d);
        String string2 = context5.getString(R.string.gna, objArr2);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        holder.q(R.id.j6j, string2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var != null ? u4Var.f136933o : null)) {
            holder.s(R.id.j6o, 8);
        } else {
            holder.q(R.id.j6o, u4Var != null ? u4Var.f136933o : null);
            holder.s(R.id.j6o, 0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var != null ? u4Var.f136931m : null)) {
            holder.s(R.id.j6m, 8);
            holder.s(R.id.j6n, 8);
        } else {
            holder.q(R.id.j6n, u4Var != null ? u4Var.f136931m : null);
            if (luckyMoneyNewDetailUI.K2 == 2) {
                View viewN6 = holder.n(R.id.j6m);
                ImageView imageView = viewN6 instanceof ImageView ? (ImageView) viewN6 : null;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.c_a);
                }
            } else {
                View viewN7 = holder.n(R.id.j6m);
                ImageView imageView2 = viewN7 instanceof ImageView ? (ImageView) viewN7 : null;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.c99);
                }
            }
            holder.s(R.id.j6m, 0);
            holder.s(R.id.j6n, 0);
        }
        ArrayList arrayList = luckyMoneyNewDetailUI.N1;
        if (!arrayList.isEmpty()) {
            View viewN8 = holder.n(R.id.f42201tg2);
            if (!(viewN8 instanceof View)) {
                viewN8 = null;
            }
            if (viewN8 != null) {
                ViewGroup.LayoutParams layoutParams = viewN8.getLayoutParams();
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (i16 == arrayList.size() - 1) {
                    if (layoutParams2 != null) {
                        layoutParams2.leftMargin = is4.a.b(luckyMoneyNewDetailUI.getContext(), 0);
                    }
                } else if (layoutParams2 != null) {
                    layoutParams2.leftMargin = is4.a.b(luckyMoneyNewDetailUI.getContext(), 76);
                }
                viewN8.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
