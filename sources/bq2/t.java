package bq2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.g6;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class t implements fq2.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f17398a;

    public t(w wVar) {
        this.f17398a = wVar;
    }

    @Override // fq2.c
    public void a(int i16, int i17, int i18, int i19) throws Resources.NotFoundException {
        Integer numValueOf = Integer.valueOf(i16);
        w wVar = this.f17398a;
        m2.j("MicroMsg.WalletFaceIdDialog", "auth result: %s, retry: %s", numValueOf, Integer.valueOf(wVar.f17406h));
        WalletFaceIdDialog walletFaceIdDialog = wVar.f17402d;
        if (i16 == 0) {
            m2.j("MicroMsg.WalletFaceIdDialog", "identify success", null);
            wVar.f17406h++;
            m2.j("MicroMsg.WalletFaceIdDialog", "auth success", null);
            if (wVar.f17406h == 0) {
                g0.INSTANCE.y(g6.CTRL_INDEX, 3);
            } else {
                g0.INSTANCE.y(g6.CTRL_INDEX, 4);
            }
            i14.n.d(0);
            walletFaceIdDialog.f128790d.a(R.drawable.f38252tf, new u(wVar, i17));
            return;
        }
        if (i16 != 2005 && i16 != 2007 && i16 != 2009 && i16 != 10308) {
            switch (i16) {
            }
            return;
        }
        int i26 = wVar.f17406h + 1;
        wVar.f17406h = i26;
        if (i26 < 2) {
            walletFaceIdDialog.getWindow().setDimAmount(0.5f);
            walletFaceIdDialog.f128795i.setBackgroundResource(R.drawable.aun);
            walletFaceIdDialog.f128796m.setBackground(null);
            walletFaceIdDialog.e(null);
            walletFaceIdDialog.f128794h.setVisibility(0);
            walletFaceIdDialog.f128792f.setVisibility(0);
            walletFaceIdDialog.f128791e.setText(R.string.f47122c90);
            walletFaceIdDialog.f128792f.setText(R.string.c8z);
            walletFaceIdDialog.f128791e.post(new q(walletFaceIdDialog));
            i14.n.d(2);
            return;
        }
        m2.s("MicroMsg.WalletFaceIdDialog", "face id failed: %s", Integer.valueOf(wVar.f17405g));
        walletFaceIdDialog.getWindow().setDimAmount(0.5f);
        walletFaceIdDialog.f128795i.setBackgroundResource(R.drawable.aun);
        walletFaceIdDialog.f128796m.setBackground(null);
        i14.n.d(1);
        g0.INSTANCE.y(g6.CTRL_INDEX, 5);
        wVar.f17407i = true;
        if (wVar.f17405g != 0) {
            walletFaceIdDialog.e(new v(wVar));
            return;
        }
        walletFaceIdDialog.e(null);
        walletFaceIdDialog.f128791e.setText(R.string.c8t);
        walletFaceIdDialog.f128792f.setVisibility(8);
        if (i16 == 10308) {
            i14.n.e(6, -1000223, i16, "too many trial");
        } else {
            i14.n.e(1000, -1000223, i16, "fingerprint error");
        }
    }
}
