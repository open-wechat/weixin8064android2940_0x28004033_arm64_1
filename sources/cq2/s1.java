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
public class s1 implements fq2.d {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f205360a;

    /* renamed from: b, reason: collision with root package name */
    public fq2.b f205361b;

    /* renamed from: c, reason: collision with root package name */
    public fq2.b f205362c;

    /* renamed from: d, reason: collision with root package name */
    public String f205363d;

    /* renamed from: e, reason: collision with root package name */
    public z00.q f205364e;

    @Override // fq2.d
    public void a(Context context, fq2.b bVar) {
    }

    @Override // fq2.d
    public void b(Context context, fq2.b bVar, String str) {
        m2.j("MicroMsg.SoterFaceIdOpenDelegate", "do prepare", null);
        this.f205361b = bVar;
        this.f205363d = str;
        this.f205360a = new WeakReference((WalletBaseUI) context);
        ((u90.o) ((v90.j) bv4.n0.c(v90.j.class))).getClass();
        this.f205364e = new e14.m();
        ((WalletBaseUI) this.f205360a.get()).addSceneEndListener(1586);
        ((WalletBaseUI) this.f205360a.get()).addSceneEndListener(1638);
        ((dq2.o) rg0.j1.s(dq2.o.class)).P0(new Object[0]);
        z00.q qVar = this.f205364e;
        r1 r1Var = new r1(this);
        z00.k kVar = (z00.k) bv4.n0.c(z00.k.class);
        String str2 = this.f205363d;
        ((z00.i) kVar).getClass();
        ((e14.m) qVar).b(r1Var, true, 1, new eq2.c(str2, 2), 0);
    }

    @Override // fq2.d
    public void c(fq2.b bVar, String str, int i16) {
        m2.j("MicroMsg.SoterFaceIdOpenDelegate", "hy: doOpenFP", null);
        this.f205362c = bVar;
        gd5.s sVar = d2.IML.f205295g;
        if (sVar == null) {
            m2.e("MicroMsg.SoterFaceIdOpenDelegate", "hy: signature is null", null);
            i14.n.e(9, -1000223, -1, "signature is null");
            String string = a3.f181960a.getString(R.string.c8v);
            fq2.b bVar2 = this.f205362c;
            if (bVar2 != null) {
                bVar2.e(-1, string);
                return;
            }
            return;
        }
        WeakReference weakReference = this.f205360a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        WalletBaseUI walletBaseUI = (WalletBaseUI) this.f205360a.get();
        z00.k kVar = (z00.k) bv4.n0.c(z00.k.class);
        String str2 = sVar.f237640j;
        String str3 = sVar.f237641k;
        String str4 = this.f205363d;
        ((z00.i) kVar).getClass();
        walletBaseUI.doSceneProgress(new eq2.b(str2, str3, str4, 2));
    }

    @Override // fq2.d
    public void clear() {
        m2.j("MicroMsg.SoterFaceIdOpenDelegate", "hy: clear", null);
        WeakReference weakReference = this.f205360a;
        if (weakReference != null && weakReference.get() != null) {
            ((WalletBaseUI) this.f205360a.get()).removeSceneEndListener(1586);
            ((WalletBaseUI) this.f205360a.get()).removeSceneEndListener(1638);
        }
        d2.IML.h();
        WeakReference weakReference2 = this.f205360a;
        if (weakReference2 == null || weakReference2.get() == null) {
            return;
        }
        this.f205360a.clear();
    }

    public final void d(int i16, String str) {
        fq2.b bVar = this.f205361b;
        if (bVar != null) {
            bVar.e(i16, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fq2.d
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.SoterFaceIdOpenDelegate", "hy: onSceneEnd: errType: %d, errCode: %d, errMsg: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.c8v);
        }
        if (n1Var instanceof z00.l) {
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.SoterFaceIdOpenDelegate", "hy: failed get challenge", null);
                d(i17, str);
                i14.n.e(7, i16, i17, "get challenge failed");
                return true;
            }
            m2.j("MicroMsg.SoterFaceIdOpenDelegate", "get challenge success", null);
            if (x8.K0(((eq2.a) ((z00.l) n1Var)).f223104f)) {
                d(-1, str);
                return true;
            }
            x3.h(new q1(this));
        }
        if (!(n1Var instanceof z00.m)) {
            return false;
        }
        if (i17 == 0 && i16 == 0) {
            m2.j("MicroMsg.SoterFaceIdOpenDelegate", "hy: open success", null);
            i14.n.h();
            i14.n.e(0, 0, 0, "OK");
            fq2.b bVar = this.f205362c;
            if (bVar != null) {
                bVar.e(0, str);
            }
        } else {
            m2.j("MicroMsg.SoterFaceIdOpenDelegate", "hy: open", null);
            i14.n.e(8, i16, i17, "open fp pay failed");
            fq2.b bVar2 = this.f205362c;
            if (bVar2 != null) {
                bVar2.e(-1, str);
            }
        }
        return true;
    }
}
