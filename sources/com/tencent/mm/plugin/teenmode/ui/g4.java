package com.tencent.mm.plugin.teenmode.ui;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class g4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsTeenModeMain f163109d;

    public g4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163109d = settingsTeenModeMain;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long j16 = nt0.w1.j();
        boolean z16 = (4398046511104L & j16) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "isCNPayWalletRegion() walletRegion:%s: force:%s", Long.valueOf(j16), Boolean.valueOf(z16));
        SettingsTeenModeMain settingsTeenModeMain = this.f163109d;
        if (z16) {
            int i16 = SettingsTeenModeMain.H;
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsTeenModeMain.getContext());
            r1Var.g(settingsTeenModeMain.getString(R.string.o_f));
            r1Var.m(R.string.vi);
            r1Var.k(settingsTeenModeMain.getContext().getResources().getColor(R.color.Link_100));
            r1Var.o();
        } else {
            int i17 = SettingsTeenModeMain.H;
            settingsTeenModeMain.getClass();
            settingsTeenModeMain.f162951f = new com.tencent.mm.ui.widget.dialog.i1((Context) settingsTeenModeMain, 1, true);
            TextView textView = new TextView(settingsTeenModeMain.getContext());
            textView.setGravity(17);
            textView.setHeight(is4.a.b(settingsTeenModeMain.getContext(), 40));
            textView.setTextSize(12.0f);
            textView.setTextColor(settingsTeenModeMain.getResources().getColor(R.color.FG_1));
            textView.setText(settingsTeenModeMain.getString(R.string.jrk));
            settingsTeenModeMain.f162951f.r(textView, false);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = settingsTeenModeMain.f162951f;
            i1Var.f198461i = new m4(settingsTeenModeMain);
            i1Var.f198469q = new p4(settingsTeenModeMain);
            i1Var.K1 = true;
            i1Var.O1 = true;
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
