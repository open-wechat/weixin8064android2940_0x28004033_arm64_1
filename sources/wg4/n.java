package wg4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import u90.o;
import z00.q;

/* loaded from: classes10.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public q f391932a;

    public void a(com.tencent.mm.plugin.walletlock.model.f fVar) {
        if (this.f391932a == null) {
            ((o) ((v90.j) n0.c(v90.j.class))).getClass();
            this.f391932a = new e14.m();
        }
        com.tencent.mm.plugin.walletlock.model.l lVar = com.tencent.mm.plugin.walletlock.model.l.instance;
        lVar.f171338e = null;
        ((e14.m) this.f391932a).c(new l(this, fVar), a3.f181960a, 3, 1, lVar.f171337d, null);
    }

    public void b(com.tencent.mm.plugin.walletlock.model.f fVar, z00.n nVar) {
        if (this.f391932a == null) {
            ((o) ((v90.j) n0.c(v90.j.class))).getClass();
            this.f391932a = new e14.m();
        }
        com.tencent.mm.plugin.walletlock.model.l lVar = com.tencent.mm.plugin.walletlock.model.l.instance;
        lVar.f171338e = null;
        ((e14.m) this.f391932a).c(new m(this, fVar), a3.f181960a, 3, 1, lVar.f171337d, nVar);
    }
}
