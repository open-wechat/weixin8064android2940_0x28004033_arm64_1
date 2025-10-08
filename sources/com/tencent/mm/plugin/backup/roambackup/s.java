package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes7.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s f87295d = new s();

    public s() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ((s01.f) ((y20.i) bv4.n0.c(y20.i.class))).aa();
        u.f87310a.a();
        m2.j("MicroMsg.RoamBackup.NewRoamFetcher", "[+] Init iLink done.", null);
        com.tencent.wechat.aff.affroam.v0.f202616a = p.f87251a;
        com.tencent.wechat.aff.affroam.a1.f202388b = q.f87255a;
        com.tencent.wechat.aff.affroam.a1.f202387a = r.f87267a;
        m2.j("MicroMsg.RoamBackup.NewRoamFetcher", "[+] Register related zidl.", null);
        String strB = hh1.q.f261632a.b();
        com.tencent.wechat.aff.affroam.t1 t1Var = com.tencent.wechat.aff.affroam.t1.f202600b;
        r6 r6Var = u1.f87321c;
        if (!r6Var.m()) {
            m2.j("MicroMsg.RoamBackup.NewRoamFetcher", "mkdir for " + r6Var + ", ret=" + r6Var.H(), null);
        }
        m2.j("MicroMsg.RoamBackup.NewRoamFetcher", "[+] Init manager done, phoneId=" + strB + ", ret = %" + t1Var.i(r6Var.o(), nt0.w1.s(), strB, false), null);
        if (!(ig1.f.f().e().f269902o != 0)) {
            ig1.f.f().c();
        }
        return t1Var;
    }
}
