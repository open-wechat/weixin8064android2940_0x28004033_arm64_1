package cq2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class r1 implements z00.p {

    /* renamed from: a */
    public final /* synthetic */ s1 f205358a;

    public r1(s1 s1Var) {
        this.f205358a = s1Var;
    }

    @Override // z00.p
    public void a(int i16) {
    }

    @Override // z00.p
    public void b(ld5.c cVar) {
        int i16 = cVar.f237616a;
        s1 s1Var = this.f205358a;
        if (i16 == 1006) {
            m2.e("MicroMsg.SoterFaceIdOpenDelegate", "hy: failed upload: model is null or necessary elements null", null);
            i14.n.e(4, -1000223, -1, "gen auth key failed: unexpected! generated but cannot get");
        } else if (i16 == 6) {
            i14.n.e(4, -1000223, -1, "gen auth key failed");
            if (!x8.K0(cVar.f237617b) && cVar.f237617b.startsWith("java.security.ProviderException")) {
                s1Var.d(-2, a3.f181960a.getString(R.string.aix));
                return;
            } else if (dd5.a.g() == 1 && !x8.K0(cVar.f237617b) && cVar.f237617b.equals("errmsg not specified")) {
                s1Var.d(-2, a3.f181960a.getString(R.string.aiy));
                return;
            }
        } else if (i16 == 1004) {
            m2.e("MicroMsg.SoterFaceIdOpenDelegate", "hy: update pay auth key failed. remove", null);
            i14.n.e(5, 4, cVar.f237616a, "upload auth key failed");
        } else if (i16 == 4 || i16 == 3) {
            m2.e("MicroMsg.SoterFaceIdOpenDelegate", "hy: gen auth key failed", null);
            i14.n.e(2, -1000223, -1, "gen ask failed");
        } else if (i16 == 1003) {
            m2.e("MicroMsg.SoterFaceIdOpenDelegate", "upload ask failed", null);
            i14.n.e(3, 4, cVar.f237616a, cVar.f237617b);
        } else {
            m2.e("MicroMsg.SoterFaceIdOpenDelegate", "unknown error when prepare auth key", null);
            i14.n.e(1000, -1000223, cVar.f237616a, cVar.f237617b);
        }
        s1Var.d(-1, a3.f181960a.getString(R.string.aiw));
    }

    @Override // z00.p
    public void c(ld5.c cVar) {
        m2.j("MicroMsg.SoterFaceIdOpenDelegate", "hy: update pay auth key success", null);
        s1 s1Var = this.f205358a;
        WeakReference weakReference = s1Var.f205360a;
        if (weakReference == null || weakReference.get() == null) {
            s1Var.d(-1, "base ui is null");
            return;
        }
        WalletBaseUI walletBaseUI = (WalletBaseUI) s1Var.f205360a.get();
        ((z00.i) ((z00.k) bv4.n0.c(z00.k.class))).getClass();
        walletBaseUI.doSceneProgress(new eq2.a(2), false);
    }
}
