package wg4;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import i14.u;
import i14.v;
import rg0.j1;
import u90.o;

/* loaded from: classes10.dex */
public class f implements h, u0 {

    /* renamed from: d, reason: collision with root package name */
    public g f391915d = null;

    /* renamed from: e, reason: collision with root package name */
    public g f391916e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f391917f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f391918g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f391919h = false;

    public void a(Context context, g gVar, Bundle bundle) {
        if (bundle != null) {
            this.f391917f = bundle.getString("key_pay_passwd");
            boolean z16 = bundle.getBoolean("key_fp_lock_offline_mode");
            this.f391918g = z16;
            m2.j("MicroMsg.FingerprintLockOpenDelegate", "prepare pwd: %s, isOfflineMode: %b", this.f391917f, Boolean.valueOf(z16));
        }
        this.f391915d = gVar;
        this.f391919h = false;
        com.tencent.mm.plugin.walletlock.model.l lVar = com.tencent.mm.plugin.walletlock.model.l.instance;
        lVar.f171337d = null;
        lVar.f171338e = null;
        j1.d().a(1967, this);
        j1.d().a(1548, this);
        if (this.f391918g) {
            lVar.f171337d = String.valueOf(System.currentTimeMillis());
            b(false);
            return;
        }
        if (a3.d() == null) {
            g gVar2 = this.f391915d;
            if (gVar2 != null) {
                gVar2.e(2, "system error");
                return;
            }
            return;
        }
        v vVarA = u.a();
        String str = vVarA.f266270a;
        String str2 = vVarA.f266271b;
        m2.j("MicroMsg.FingerprintLockOpenDelegate", "cpuId: %s, uid: %s", str, str2);
        if (!x8.K0(str) && !x8.K0(str2)) {
            j1.d().g(new i(str, str2));
        } else {
            v90.i iVar = (v90.i) n0.c(v90.i.class);
            e eVar = new e(this);
            ((u90.m) iVar).getClass();
            j14.h.a(true, true, eVar);
        }
    }

    public final void b(boolean z16) {
        k kVar;
        m2.j("MicroMsg.FingerprintLockOpenDelegate", "prepareAuthKey isNeedChangeAuthKey: %b", Boolean.valueOf(z16));
        d dVar = new d(this);
        if (this.f391918g) {
            kVar = null;
        } else {
            v90.j jVar = (v90.j) n0.c(v90.j.class);
            String str = this.f391917f;
            ((o) jVar).getClass();
            kVar = new k(str);
        }
        ((o) ((v90.j) n0.c(v90.j.class))).getClass();
        jd5.b.e(dVar, z16, true, 3, kVar, new f14.i());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.FingerprintLockOpenDelegate", "fingerprint wallet lock open delegate errType: %d, errCode: %d, errMsg: %s, cgi type: %d", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        if (this.f391919h) {
            return;
        }
        if (n1Var instanceof i) {
            if (i16 == 0 && i17 == 0) {
                i iVar = (i) n1Var;
                com.tencent.mm.plugin.walletlock.model.l.instance.f171337d = iVar.f391922f;
                b(iVar.f391923g);
                return;
            } else {
                g gVar = this.f391915d;
                if (gVar != null) {
                    gVar.e(7, "get challenge failed");
                    return;
                }
                return;
            }
        }
        if (n1Var instanceof j) {
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.plugin.walletlock.model.m.a(true);
                g gVar2 = this.f391916e;
                if (gVar2 != null) {
                    gVar2.e(0, "open touch lock ok");
                    return;
                }
                return;
            }
            jd5.b.f(3);
            com.tencent.mm.plugin.walletlock.model.m.a(false);
            g gVar3 = this.f391916e;
            if (gVar3 != null) {
                gVar3.e(6, "open touch lock failed");
            }
        }
    }
}
