package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Intent;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdNewUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public class v implements y45.u1 {

    /* renamed from: a */
    public long f168384a = 0;

    /* renamed from: b */
    public final /* synthetic */ WalletLqtBalanceAutoTransferUI f168385b;

    public v(WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI) {
        this.f168385b = walletLqtBalanceAutoTransferUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "click switch: %s", Boolean.valueOf(z16));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = jElapsedRealtime - this.f168384a;
        WalletLqtBalanceAutoTransferUI walletLqtBalanceAutoTransferUI = this.f168385b;
        if (j16 < 1000) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "skip", null);
            walletLqtBalanceAutoTransferUI.f167904e.setCheck(!z16);
            this.f168384a = jElapsedRealtime;
            return;
        }
        this.f168384a = jElapsedRealtime;
        if (z16) {
            int i16 = WalletLqtBalanceAutoTransferUI.f167903u;
            walletLqtBalanceAutoTransferUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "go to pwd", null);
            Intent intent = new Intent(walletLqtBalanceAutoTransferUI, (Class<?>) WalletCheckPwdNewUI.class);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
            walletLqtBalanceAutoTransferUI.startActivityForResult(intent, 16);
            return;
        }
        int i17 = WalletLqtBalanceAutoTransferUI.f167903u;
        walletLqtBalanceAutoTransferUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtBalanceAutoTransferUI", "show close alert", null);
        if (x8.K0(walletLqtBalanceAutoTransferUI.f167915s)) {
            walletLqtBalanceAutoTransferUI.f167915s = walletLqtBalanceAutoTransferUI.getString(R.string.kom);
        }
        AppCompatActivity context = walletLqtBalanceAutoTransferUI.getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.A = false;
        aVar.f198315a = "";
        aVar.f198335s = walletLqtBalanceAutoTransferUI.f167915s;
        aVar.f198338v = c05.b.a(context).getString(R.string.kon);
        aVar.f198339w = c05.b.a(context).getString(R.string.sg);
        aVar.W = walletLqtBalanceAutoTransferUI.getResources().getColor(R.color.Red_100);
        aVar.E = new x(walletLqtBalanceAutoTransferUI);
        aVar.Z = true;
        aVar.F = new y(walletLqtBalanceAutoTransferUI);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        walletLqtBalanceAutoTransferUI.addDialog(g0Var);
    }
}
