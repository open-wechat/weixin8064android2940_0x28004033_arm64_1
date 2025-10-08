package cq2;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fingerprint.FingerPrintAuth;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class d1 implements fq2.d {

    /* renamed from: g */
    public int f205288g;

    /* renamed from: a */
    public fq2.b f205282a = null;

    /* renamed from: b */
    public fq2.b f205283b = null;

    /* renamed from: c */
    public WalletBaseUI f205284c = null;

    /* renamed from: d */
    public String f205285d = null;

    /* renamed from: e */
    public String f205286e = null;

    /* renamed from: f */
    public String f205287f = null;

    /* renamed from: h */
    public final q3 f205289h = new q3(new y0(this));

    @Override // fq2.d
    public void a(Context context, fq2.b bVar) {
        ((dq2.o) rg0.j1.s(dq2.o.class)).k8(context, new dq2.f(""), new z0(this, bVar));
    }

    @Override // fq2.d
    public void b(Context context, fq2.b bVar, String str) {
        this.f205284c = (WalletBaseUI) context;
        this.f205282a = bVar;
        this.f205287f = str;
        String rsaKey = FingerPrintAuth.getRsaKey(n0.a(a3.f181960a), n0.b(), vn.w0.k());
        i14.n.j();
        if (TextUtils.isEmpty(rsaKey)) {
            m2.e("MicroMsg.HwFingerprintOpenDelegate", "FingerPrintAuth.getRsaKey() is null", null);
            ot4.d.b(new a2(new c2(new c1(this, null))), c2.class.getName());
        } else {
            m2.j("MicroMsg.HwFingerprintOpenDelegate", "do NetSceneTenpayGetOpenTouchCert", null);
            this.f205284c.doSceneProgress(new eq2.e(rsaKey), false);
        }
    }

    @Override // fq2.d
    public void c(fq2.b bVar, String str, int i16) {
        String strGenOpenFPEncrypt;
        String strGenOpenFPSign;
        this.f205283b = bVar;
        if (TextUtils.isEmpty(this.f205287f)) {
            m2.e("MicroMsg.HwFingerprintOpenDelegate", "get user pwd error", null);
            bVar.e(-1, this.f205284c.getString(R.string.f_k));
            return;
        }
        String strB = n0.b();
        String strK = vn.w0.k();
        String strA = com.tencent.mm.wallet_core.model.f1.a();
        if (n0.c()) {
            strGenOpenFPEncrypt = FingerPrintAuth.genOpenFPEncrypt(n0.a(a3.f181960a), strB, strK, String.valueOf(this.f205288g), strA, "", this.f205285d, this.f205286e, vn.w0.m());
            strGenOpenFPSign = FingerPrintAuth.genOpenFPSign(n0.a(a3.f181960a), n0.b(), vn.w0.k(), strGenOpenFPEncrypt);
        } else {
            strGenOpenFPEncrypt = "";
            strGenOpenFPSign = "";
        }
        if (TextUtils.isEmpty(this.f205285d)) {
            m2.e("MicroMsg.HwFingerprintOpenDelegate", "The value of encrypted_device_info which return by FingerPrintAuth.genOpenFPEncrypt is null", null);
        } else if (TextUtils.isEmpty(strGenOpenFPSign)) {
            m2.e("MicroMsg.HwFingerprintOpenDelegate", "The value of encrypto_open_sign which return by FingerPrintAuth.genOpenFPSign is null", null);
        }
        this.f205284c.doSceneProgress(new eq2.f(strGenOpenFPEncrypt, strGenOpenFPSign, this.f205287f, i16), false);
    }

    @Override // fq2.d
    public void clear() {
    }

    @Override // fq2.d
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof eq2.e)) {
            if (!(n1Var instanceof eq2.f)) {
                return false;
            }
            if (i16 == 0 && i17 == 0) {
                i14.n.h();
                i14.n.g(0, 0, 0, "OK");
                this.f205283b.e(0, "");
            } else {
                this.f205283b.e(-2, "");
            }
            return true;
        }
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.HwFingerprintOpenDelegate", "get FingerPrint cert success", null);
            eq2.e eVar = (eq2.e) n1Var;
            this.f205285d = eVar.f223115d;
            this.f205286e = eVar.f223116e;
            this.f205282a.e(0, "");
        } else {
            m2.j("MicroMsg.HwFingerprintOpenDelegate", "get FingerPrint cert error", null);
            fq2.b bVar = this.f205282a;
            if (x8.K0(str)) {
                str = this.f205284c.getString(R.string.f_k);
            }
            bVar.e(-1, str);
        }
        return true;
    }
}
