package com.tencent.mm.plugin.luckymoney.ui;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class i2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138391d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        super(false);
        this.f138391d = luckyMoneyDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int iIndexOf;
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138391d;
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = luckyMoneyDetailUI.O2;
        if (z0Var == null || z0Var.W == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(luckyMoneyDetailUI.getContext()).inflate(R.layout.bul, (ViewGroup) null);
        TextView textView = (TextView) viewGroup.findViewById(R.id.f42176j24);
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewById(R.id.f42175j23);
        textView.setText(luckyMoneyDetailUI.O2.W.f136575d);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = is4.a.b(luckyMoneyDetailUI.getContext(), 16);
        Iterator it = luckyMoneyDetailUI.O2.W.f136576e.iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            com.tencent.mm.plugin.luckymoney.model.k kVar = (com.tencent.mm.plugin.luckymoney.model.k) it.next();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(kVar.f136725d)) {
                TextView textView2 = new TextView(luckyMoneyDetailUI.getContext());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kVar.f136725d);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(kVar.f136726e) && (iIndexOf = kVar.f136725d.indexOf(kVar.f136726e)) > 0) {
                    spannableStringBuilder.setSpan(new com.tencent.mm.plugin.wallet_core.ui.d7(2, new t1(luckyMoneyDetailUI, kVar)), iIndexOf, kVar.f136726e.length() + iIndexOf, 18);
                    textView2.setClickable(true);
                    textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(luckyMoneyDetailUI.getContext()));
                }
                textView2.setText(spannableStringBuilder);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(luckyMoneyDetailUI.getResources().getColor(R.color.t_));
                if (z16) {
                    linearLayout.addView(textView2);
                } else {
                    linearLayout.addView(textView2, marginLayoutParams);
                }
                if (z16) {
                    z16 = false;
                }
            }
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(luckyMoneyDetailUI.getContext(), 2, 0);
        o3Var.w(luckyMoneyDetailUI.getResources().getString(R.string.f46425vi));
        o3Var.v(1);
        o3Var.F = new u1(luckyMoneyDetailUI, o3Var);
        o3Var.j(viewGroup);
        o3Var.A();
    }
}
