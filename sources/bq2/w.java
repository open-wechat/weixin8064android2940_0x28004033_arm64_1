package bq2;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cq2.d2;
import rg0.j1;

/* loaded from: classes14.dex */
public class w implements DialogInterface.OnShowListener, DialogInterface.OnDismissListener, DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final WalletFaceIdDialog f17402d;

    /* renamed from: e */
    public fq2.a f17403e;

    /* renamed from: f */
    public a f17404f;

    /* renamed from: g */
    public int f17405g;

    /* renamed from: h */
    public int f17406h = 0;

    /* renamed from: i */
    public boolean f17407i = false;

    /* renamed from: m */
    public final fq2.c f17408m = new t(this);

    public w(WalletFaceIdDialog walletFaceIdDialog, a aVar, Bundle bundle) {
        this.f17402d = walletFaceIdDialog;
        this.f17404f = aVar;
        if (bundle != null) {
            this.f17405g = bundle.getInt("face_auth_scene");
        }
    }

    public final void a() {
        m2.j("MicroMsg.WalletFaceIdDialog", "auth cancel", null);
        a aVar = this.f17404f;
        if (aVar != null) {
            aVar.onAuthCancel();
            this.f17404f = null;
        }
    }

    public final void b(int i16) {
        m2.j("MicroMsg.WalletFaceIdDialog", "auth fail", null);
        a aVar = this.f17404f;
        if (aVar != null) {
            aVar.onAuthFail(i16);
            this.f17404f = null;
        }
        this.f17402d.dismiss();
    }

    public final void c() {
        m2.j("MicroMsg.WalletFaceIdDialog", "req faceid auth", null);
        fq2.a aVar = this.f17403e;
        if (aVar == null) {
            m2.s("MicroMsg.WalletFaceIdDialog", "mgr is null", null);
            return;
        }
        aVar.userCancel();
        if (!this.f17403e.l0()) {
            m2.s("MicroMsg.WalletFaceIdDialog", "no faceid enrolled", null);
            b(-2);
        } else if (x8.K0(d2.IML.f205292d)) {
            m2.j("MicroMsg.WalletFaceIdDialog", "no challenge", null);
            b(-3);
        } else {
            this.f17403e.L1(this.f17408m, 3000, this.f17405g);
            WalletFaceIdDialog walletFaceIdDialog = this.f17402d;
            walletFaceIdDialog.f128790d.a(R.drawable.th, new s(walletFaceIdDialog));
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.WalletFaceIdDialog", "face id dialog dismiss", null);
        this.f17403e.userCancel();
        if (this.f17405g == 1) {
            a();
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        m2.j("MicroMsg.WalletFaceIdDialog", "face id dialog show", null);
        this.f17403e = (fq2.a) j1.s(fq2.a.class);
        qd5.m.c().b();
        c();
    }
}
