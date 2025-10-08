package bq2;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdAuthUI;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import jf4.e0;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.e1;

/* loaded from: classes10.dex */
public class i extends n {

    /* renamed from: f */
    public final boolean f17383f;

    public i(WalletFaceIdAuthUI walletFaceIdAuthUI, boolean z16) {
        super(walletFaceIdAuthUI);
        this.f17383f = false;
        this.f17383f = z16;
        i14.n.f266260a = 0;
    }

    @Override // bq2.n
    public void b() {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do prepare ", null);
        WalletFaceIdAuthUI walletFaceIdAuthUI = this.f17391d;
        walletFaceIdAuthUI.showProgress();
        this.f17389b.b(walletFaceIdAuthUI, new g(this), this.f17392e);
    }

    @Override // bq2.n
    public int c() {
        return 1;
    }

    @Override // bq2.n
    public boolean d() {
        return true;
    }

    @Override // bq2.n
    public void e() {
    }

    @Override // bq2.n
    public void f() {
        WalletFaceIdAuthUI walletFaceIdAuthUI = this.f17391d;
        walletFaceIdAuthUI.getWindow().setDimAmount(0.0f);
        super.f();
        walletFaceIdAuthUI.hideTitleView();
        walletFaceIdAuthUI.hideActionbarLine();
        walletFaceIdAuthUI.setContentViewVisibility(8);
    }

    @Override // bq2.n
    public void g() {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do finish", null);
        this.f17391d.finish();
    }

    @Override // bq2.n
    public void h() {
        m2.j("MicroMsg.WalletFaceIdAuthUI", "do finish", null);
        this.f17391d.finish();
    }

    @Override // bq2.n
    public boolean i(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (this.f17389b.onSceneEnd(i16, i17, str, n1Var)) {
            return true;
        }
        if (!(n1Var instanceof e0)) {
            return false;
        }
        WalletFaceIdAuthUI walletFaceIdAuthUI = this.f17391d;
        walletFaceIdAuthUI.hideProgress();
        if (!this.f17383f) {
            m2.j("MicroMsg.WalletFaceIdAuthUI", "use old successpage", null);
            WalletFaceIdAuthUI walletFaceIdAuthUI2 = this.f17391d;
            e1.D(walletFaceIdAuthUI2, walletFaceIdAuthUI2.getString(R.string.c8x), walletFaceIdAuthUI.getString(R.string.c8w), walletFaceIdAuthUI.getString(R.string.kuq), false, new h(this));
        } else if (walletFaceIdAuthUI.f128788h) {
            m2.j("MicroMsg.WalletFaceIdAuthUI", "useLiteApp successpage", null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("event_name", "openFaceIdPaySuccess");
                ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
                com.tencent.mm.plugin.lite.w.k("wxalite2264f3d3bd4efb9d089e6893879d404f@pay", "pay.notifyAll", jSONObject);
                walletFaceIdAuthUI.f128789i = "";
                walletFaceIdAuthUI.finish();
            } catch (JSONException e16) {
                throw new RuntimeException(e16);
            }
        }
        return true;
    }
}
