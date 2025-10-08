package cq2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class w1 implements fq2.d {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f205379a = null;

    /* renamed from: b, reason: collision with root package name */
    public fq2.b f205380b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f205381c = "";

    /* renamed from: d, reason: collision with root package name */
    public fq2.b f205382d = null;

    /* renamed from: e, reason: collision with root package name */
    public z00.q f205383e;

    /* renamed from: f, reason: collision with root package name */
    public String f205384f;

    /* renamed from: g, reason: collision with root package name */
    public String f205385g;

    /* renamed from: h, reason: collision with root package name */
    public String f205386h;

    @Override // fq2.d
    public void a(Context context, fq2.b bVar) {
        m2.j("MicroMsg.SoterFingerprintOpenDelegate", "request authentication", null);
        if (x8.K0(this.f205384f)) {
            m2.s("MicroMsg.SoterFingerprintOpenDelegate", "no challenge!!", null);
        } else {
            if (bVar == null) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 41);
            ((dq2.o) rg0.j1.s(dq2.o.class)).k8(context, new dq2.f(this.f205384f, 1), new t1(this, bVar));
        }
    }

    @Override // fq2.d
    public void b(Context context, fq2.b bVar, String str) {
        m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: prepare", null);
        ((u90.o) ((v90.j) bv4.n0.c(v90.j.class))).getClass();
        this.f205383e = new e14.m();
        WeakReference weakReference = new WeakReference((WalletBaseUI) context);
        this.f205379a = weakReference;
        this.f205380b = bVar;
        this.f205381c = str;
        ((WalletBaseUI) weakReference.get()).addSceneEndListener(1586);
        ((WalletBaseUI) this.f205379a.get()).addSceneEndListener(1638);
        i14.n.j();
        ((dq2.o) rg0.j1.s(dq2.o.class)).P0(new Object[0]);
        m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: start gen auth key", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 35);
        z00.q qVar = this.f205383e;
        u1 u1Var = new u1(this);
        z00.k kVar = (z00.k) bv4.n0.c(z00.k.class);
        String str2 = this.f205381c;
        ((z00.i) kVar).getClass();
        ((e14.m) qVar).b(u1Var, true, 1, new eq2.c(str2, 1), 0);
    }

    @Override // fq2.d
    public void c(fq2.b bVar, String str, int i16) {
        m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: doOpenFP", null);
        this.f205382d = bVar;
        if (x8.K0(this.f205385g)) {
            m2.e("MicroMsg.SoterFingerprintOpenDelegate", "hy: signature is null", null);
            i14.n.g(9, -1000223, -1, "signature is null");
            d(-1, a3.f181960a.getString(R.string.f_k));
            return;
        }
        WeakReference weakReference = this.f205379a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        WalletBaseUI walletBaseUI = (WalletBaseUI) this.f205379a.get();
        z00.k kVar = (z00.k) bv4.n0.c(z00.k.class);
        String str2 = this.f205385g;
        String str3 = this.f205386h;
        String str4 = this.f205381c;
        ((z00.i) kVar).getClass();
        walletBaseUI.doSceneProgress(new eq2.b(str2, str3, str4, 1));
    }

    @Override // fq2.d
    public void clear() {
        m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: clear", null);
        WeakReference weakReference = this.f205379a;
        if (weakReference != null && weakReference.get() != null) {
            ((WalletBaseUI) this.f205379a.get()).removeSceneEndListener(1586);
            ((WalletBaseUI) this.f205379a.get()).removeSceneEndListener(1638);
        }
        this.f205380b = null;
        d2.IML.h();
        WeakReference weakReference2 = this.f205379a;
        if (weakReference2 == null || weakReference2.get() == null) {
            return;
        }
        this.f205379a.clear();
    }

    public final void d(int i16, String str) {
        fq2.b bVar = this.f205380b;
        if (bVar != null) {
            bVar.e(i16, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fq2.d
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: onSceneEnd: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.f_k);
        }
        if (n1Var instanceof z00.l) {
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.SoterFingerprintOpenDelegate", "hy: failed get challenge", null);
                d(i17, str);
                i14.n.g(7, i16, i17, "get challenge failed");
                return true;
            }
            m2.j("MicroMsg.SoterFingerprintOpenDelegate", "get challenge success", null);
            eq2.a aVar = (eq2.a) ((z00.l) n1Var);
            if (x8.K0(aVar.f223104f)) {
                d(-1, str);
                return true;
            }
            this.f205384f = aVar.f223104f;
            x3.h(new v1(this));
        }
        if (!(n1Var instanceof z00.m)) {
            return false;
        }
        if (i17 == 0 && i16 == 0) {
            m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: open success", null);
            i14.n.h();
            i14.n.g(0, 0, 0, "OK");
            m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: callback total", null);
            clear();
            this.f205382d.e(0, str);
            this.f205382d = null;
        } else {
            m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: open", null);
            i14.n.g(8, i16, i17, "open fp pay failed");
            m2.j("MicroMsg.SoterFingerprintOpenDelegate", "hy: callback total", null);
            clear();
            this.f205382d.e(-1, str);
            this.f205382d = null;
        }
        return true;
    }
}
