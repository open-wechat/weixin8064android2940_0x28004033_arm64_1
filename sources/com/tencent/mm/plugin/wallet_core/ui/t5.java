package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import wq4.ny;

/* loaded from: classes10.dex */
public class t5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletOrderInfoNewUI f170592a;

    public t5(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        this.f170592a = walletOrderInfoNewUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletOrderInfoNewUI walletOrderInfoNewUI = this.f170592a;
        walletOrderInfoNewUI.R1 = null;
        walletOrderInfoNewUI.A1.setVisibility(8);
        walletOrderInfoNewUI.f170016y1.setVisibility(0);
        int i16 = 2;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "retCode: %s, retMsg: %s", Integer.valueOf(((ny) fVar.f66523d).f406129d), ((ny) fVar.f66523d).f406130e);
            if (((ny) fVar.f66523d).f406129d == 0) {
                walletOrderInfoNewUI.J1 = true;
                fl5.d dVar = walletOrderInfoNewUI.G1.f231580r;
                if (dVar.f231587m == 1 && !walletOrderInfoNewUI.T1) {
                    fl5.h hVar = dVar.f231588n;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "show card mch alert", null);
                    if (hVar != null) {
                        walletOrderInfoNewUI.T1 = true;
                        AppCompatActivity context = walletOrderInfoNewUI.getContext();
                        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                        aVar.f198315a = hVar.f231610d;
                        View viewInflate = View.inflate(walletOrderInfoNewUI.getContext(), R.layout.f44441qm, null);
                        CdnImageView cdnImageView = (CdnImageView) viewInflate.findViewById(R.id.bzz);
                        TextView textView = (TextView) viewInflate.findViewById(R.id.bzy);
                        cdnImageView.setUrl(hVar.f231612f);
                        textView.setText(hVar.f231611e);
                        aVar.L = viewInflate;
                        aVar.f198338v = hVar.f231613g;
                        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
                        g0Var.e(aVar);
                        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                        if (a0Var != null) {
                            a0Var.a(g0Var.f198412r);
                        }
                        g0Var.show();
                        walletOrderInfoNewUI.addDialog(g0Var);
                    }
                    i16 = 1;
                }
                walletOrderInfoNewUI.b7();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17270, walletOrderInfoNewUI.f169997q, walletOrderInfoNewUI.G1.f231580r.f231591q, 1, 1, Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()));
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17270, walletOrderInfoNewUI.f169997q, walletOrderInfoNewUI.G1.f231580r.f231591q, 1, 2, 2, Long.valueOf(System.currentTimeMillis()));
            }
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17270, walletOrderInfoNewUI.f169997q, walletOrderInfoNewUI.G1.f231580r.f231591q, 1, 2, 2, Long.valueOf(System.currentTimeMillis()));
        }
        return null;
    }
}
