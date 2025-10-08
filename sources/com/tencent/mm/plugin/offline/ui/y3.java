package com.tencent.mm.plugin.offline.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdNewUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class y3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z3 f143960d;

    public y3(z3 z3Var) {
        this.f143960d = z3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/offline/ui/WalletOfflineEnableUIC$showEnableTokenAlert$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z3 z3Var = this.f143960d;
        z3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineEnableUIC", "goto pwd ui", null);
        Intent intent = new Intent(z3Var.getActivity(), (Class<?>) WalletCheckPwdNewUI.class);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
        z3Var.getActivity().startActivityForResult(intent, 256);
        ie0.a.h(this, "com/tencent/mm/plugin/offline/ui/WalletOfflineEnableUIC$showEnableTokenAlert$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
