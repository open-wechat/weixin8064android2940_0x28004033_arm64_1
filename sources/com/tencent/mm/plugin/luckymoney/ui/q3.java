package com.tencent.mm.plugin.luckymoney.ui;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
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
public class q3 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138702e;

    public q3(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138702e = luckyMoneyDetailUI;
    }

    @Override // c75.r
    public int e() {
        return R.layout.bv7;
    }

    @Override // c75.r
    public void h(c75.s0 s0Var, c75.c cVar, int i16, int i17, boolean z16, List list) {
        View viewN;
        com.tencent.mm.plugin.luckymoney.model.u4 u4Var = ((m3) cVar).f138558d;
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138702e;
        if (luckyMoneyDetailUI.K2 == 7) {
            s0Var.s(R.id.j6l, 8);
        } else {
            com.tencent.mm.plugin.luckymoney.model.z4.b((ImageView) s0Var.n(R.id.j6l), u4Var.f136926e, u4Var.f136932n);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var.f136929h)) {
            s0Var.s(R.id.j6k, 8);
        } else {
            com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyDetailUI.getContext(), (TextView) s0Var.n(R.id.j6k), u4Var.f136929h);
            s0Var.s(R.id.j6k, 0);
        }
        s0Var.q(R.id.j6q, com.tencent.mm.plugin.luckymoney.model.z4.f(luckyMoneyDetailUI.getContext(), com.tencent.mm.sdk.platformtools.x8.U(u4Var.f136928g, 0L) * 1000));
        s0Var.s(R.id.j6q, 0);
        s0Var.s(R.id.j6r, 8);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(u4Var.f136934p)) {
            TextView textView = (TextView) s0Var.n(R.id.j6p);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = luckyMoneyDetailUI.getContext();
            String str = u4Var.f136925d + u4Var.f136934p;
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context2 = luckyMoneyDetailUI.getContext();
            String str2 = u4Var.f136925d;
            float textSize2 = textView.getTextSize();
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str2, textSize2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringJ);
            spannableStringBuilder.setSpan(new com.tencent.mm.plugin.wallet_core.ui.d7("#FA9D3B", new n3(this)), spannableStringJ2.length(), spannableStringJ.length(), 18);
            textView.setText(spannableStringBuilder);
        } else if (u4Var.f136935q) {
            s0Var.q(R.id.j6p, "");
            TextView textView2 = (TextView) s0Var.n(R.id.j6p);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "try get user contact: %s", u4Var.f136932n);
            textView2.setTag(u4Var.f136932n);
            ((HashSet) luckyMoneyDetailUI.f137381l2).add(u4Var.f136932n);
            ((nt0.w6) nt0.x7.a()).a(u4Var.f136932n, "", new p3(this, u4Var, textView2));
        } else {
            com.tencent.mm.plugin.luckymoney.model.z4.E(luckyMoneyDetailUI.getContext(), (TextView) s0Var.n(R.id.j6p), u4Var.f136925d);
        }
        s0Var.q(R.id.j6j, luckyMoneyDetailUI.getContext().getString(R.string.gna, com.tencent.mm.wallet_core.ui.r1.o(u4Var.f136927f / 100.0d)));
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var.f136933o)) {
            s0Var.s(R.id.j6o, 8);
        } else {
            s0Var.q(R.id.j6o, u4Var.f136933o);
            s0Var.s(R.id.j6o, 0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(u4Var.f136931m)) {
            s0Var.s(R.id.j6m, 8);
            s0Var.s(R.id.j6n, 8);
        } else {
            s0Var.q(R.id.j6n, u4Var.f136931m);
            if (luckyMoneyDetailUI.K2 == 2) {
                ((ImageView) s0Var.n(R.id.j6m)).setImageResource(R.drawable.c_a);
            } else {
                ((ImageView) s0Var.n(R.id.j6m)).setImageResource(R.drawable.c99);
            }
            s0Var.s(R.id.j6m, 0);
            s0Var.s(R.id.j6n, 0);
        }
        ArrayList arrayList = luckyMoneyDetailUI.N1;
        if (arrayList == null || arrayList.isEmpty() || (viewN = s0Var.n(R.id.f42201tg2)) == null) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewN.getLayoutParams();
        if (i16 == arrayList.size() - 1) {
            layoutParams.leftMargin = is4.a.b(luckyMoneyDetailUI.getContext(), 0);
        } else {
            layoutParams.leftMargin = is4.a.b(luckyMoneyDetailUI.getContext(), 76);
        }
        viewN.setLayoutParams(layoutParams);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 s0Var, int i16) {
    }
}
