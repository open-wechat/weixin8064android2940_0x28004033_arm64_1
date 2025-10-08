package com.tencent.mm.plugin.luckymoney.ui;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class x8 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f139010d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        super(false);
        this.f139010d = luckyMoneyNewDetailUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        int I;
        com.tencent.mm.plugin.luckymoney.model.e0 e0Var;
        com.tencent.mm.plugin.luckymoney.model.e0 e0Var2;
        kotlin.jvm.internal.o.g(v16, "v");
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f139010d;
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = luckyMoneyNewDetailUI.O2;
        if (z0Var == null || z0Var.W == null) {
            return;
        }
        LinkedList linkedList = null;
        View viewInflate = LayoutInflater.from(luckyMoneyNewDetailUI.getContext()).inflate(R.layout.bul, (ViewGroup) null);
        ViewGroup viewGroup = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        TextView textView = viewGroup != null ? (TextView) viewGroup.findViewById(R.id.f42176j24) : null;
        LinearLayout linearLayout = viewGroup != null ? (LinearLayout) viewGroup.findViewById(R.id.f42175j23) : null;
        if (textView != null) {
            com.tencent.mm.plugin.luckymoney.model.z0 z0Var2 = luckyMoneyNewDetailUI.O2;
            textView.setText((z0Var2 == null || (e0Var2 = z0Var2.W) == null) ? null : e0Var2.f136575d);
        }
        com.tencent.mm.ui.oj.o0(textView != null ? textView.getPaint() : null, 0.8f);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = is4.a.b(luckyMoneyNewDetailUI.getContext(), 16);
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var3 = luckyMoneyNewDetailUI.O2;
        if (z0Var3 != null && (e0Var = z0Var3.W) != null) {
            linkedList = e0Var.f136576e;
        }
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            boolean z16 = true;
            while (it.hasNext()) {
                com.tencent.mm.plugin.luckymoney.model.k kVar = (com.tencent.mm.plugin.luckymoney.model.k) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(kVar.f136725d)) {
                    TextView textView2 = new TextView(luckyMoneyNewDetailUI.getContext());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kVar.f136725d);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(kVar.f136726e)) {
                        String str = kVar.f136725d;
                        if (str != null) {
                            String str2 = kVar.f136726e;
                            if (str2 == null) {
                                str2 = "";
                            }
                            I = wk5.n0.I(str, str2, 0, false, 6, null);
                        } else {
                            I = 0;
                        }
                        if (I > 0) {
                            com.tencent.mm.plugin.wallet_core.ui.d7 d7Var = new com.tencent.mm.plugin.wallet_core.ui.d7(2, new j9(luckyMoneyNewDetailUI, kVar));
                            String str3 = kVar.f136726e;
                            spannableStringBuilder.setSpan(d7Var, I, (str3 != null ? str3.length() : 0) + I, 18);
                            textView2.setClickable(true);
                            textView2.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(luckyMoneyNewDetailUI.getContext()));
                        }
                    }
                    textView2.setText(spannableStringBuilder);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setTextColor(luckyMoneyNewDetailUI.getResources().getColor(R.color.t_));
                    if (z16) {
                        if (linearLayout != null) {
                            linearLayout.addView(textView2);
                        }
                    } else if (linearLayout != null) {
                        linearLayout.addView(textView2, marginLayoutParams);
                    }
                    if (z16) {
                        z16 = false;
                    }
                }
            }
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(luckyMoneyNewDetailUI.getContext(), 2, 0);
        o3Var.w(luckyMoneyNewDetailUI.getResources().getString(R.string.f46425vi));
        o3Var.v(1);
        o3Var.F = new i9(o3Var);
        o3Var.j(viewGroup);
        o3Var.A();
    }
}
