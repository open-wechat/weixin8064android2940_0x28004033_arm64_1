package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.ja5;

/* loaded from: classes10.dex */
public final class oa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138630d;

    public oa(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138630d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138630d;
        if (luckyMoneyNewPrepareUI.isFinishing() || luckyMoneyNewPrepareUI.isDestroyed()) {
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewPrepareUI", "[onClickEnvelopeLayout] isFinishing() || isDestroyed()", null);
            return;
        }
        AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        xc xcVar = (xc) zVar.a(context).a(xc.class);
        AppCompatActivity activity = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        TextView textView = luckyMoneyNewPrepareUI2 != null ? luckyMoneyNewPrepareUI2.H : null;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = xcVar.f139019d;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = xcVar.f139023h;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        xcVar.C3();
        AppCompatActivity activity2 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI3 = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
        if (luckyMoneyNewPrepareUI3 != null && luckyMoneyNewPrepareUI3.f137558a2) {
            AppCompatActivity activity3 = xcVar.getActivity();
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI4 = activity3 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity3 : null;
            if (luckyMoneyNewPrepareUI4 != null) {
                luckyMoneyNewPrepareUI4.f137558a2 = false;
            }
            AppCompatActivity activity4 = xcVar.getActivity();
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI5 = activity4 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity4 : null;
            ja5 ja5VarW6 = luckyMoneyNewPrepareUI5 != null ? luckyMoneyNewPrepareUI5.W6() : null;
            if (ja5VarW6 != null) {
                ja5VarW6.f402207g = false;
                com.tencent.mm.plugin.luckymoney.model.z4.a(ja5VarW6.f402205e);
                xcVar.E3(ja5VarW6);
            }
        }
        AppCompatActivity context2 = luckyMoneyNewPrepareUI.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        cd cdVar = (cd) zVar.a(context2).a(cd.class);
        AppCompatActivity activity5 = cdVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI6 = activity5 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity5 : null;
        boolean z16 = luckyMoneyNewPrepareUI6 != null ? luckyMoneyNewPrepareUI6.f137560c2 : false;
        AppCompatActivity activity6 = cdVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI7 = activity6 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity6 : null;
        if ((luckyMoneyNewPrepareUI7 != null ? luckyMoneyNewPrepareUI7.Z6() : false) && z16) {
            LinearLayout linearLayout3 = (LinearLayout) cdVar.findViewById(R.id.tf_);
            if (linearLayout3 != null && linearLayout3.getVisibility() == 8) {
                TextView textViewD3 = cdVar.D3();
                if (com.tencent.mm.sdk.platformtools.x8.J0(textViewD3 != null ? textViewD3.getText() : null)) {
                    return;
                }
                TextView textViewD32 = cdVar.D3();
                if (textViewD32 != null) {
                    textViewD32.setVisibility(0);
                }
                LinearLayout linearLayout4 = (LinearLayout) cdVar.findViewById(R.id.tf_);
                if (linearLayout4 == null) {
                    return;
                }
                linearLayout4.setVisibility(0);
            }
        }
    }
}
