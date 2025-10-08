package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import nt0.kc;
import wq4.d82;
import wq4.hx0;
import wq4.k91;
import wq4.kr2;
import wq4.lk2;
import wq4.ms0;
import wq4.qb2;
import wq4.vj2;

/* loaded from: classes9.dex */
public final class q implements b32.o1 {
    public final void a(ms0 ms0Var) {
        hx0 hx0Var = new hx0();
        com.tencent.mm.protobuf.g byteString = ms0Var.getByteString(1);
        hx0Var.parseFrom(byteString != null ? byteString.g() : null);
        String string = hx0Var.getString(2);
        if (string == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[processFansCount] finderUsername=" + string + " fansCount " + hx0Var.getInteger(0) + " fansAddCount:" + hx0Var.getInteger(1), null);
        k12.b bVar = k12.b.f285577e;
        if (bVar.h(string)) {
            q12.c cVar = new q12.c(string);
            cVar.D0().set(20, Integer.valueOf(hx0Var.getInteger(0)));
            if (hx0Var.getInteger(1) != 0) {
                cVar.field_fansAddCount = hx0Var.getInteger(1);
            }
            bVar.P2(cVar, q12.j.C);
        }
        int integer = hx0Var.getInteger(1);
        if (integer <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[notifyFinderFansAddCount] server error.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[notifyFinderFansAddCount] count = " + integer, null);
        lk2 lk2Var = new lk2();
        lk2Var.f404138h = String.valueOf(kc.c());
        lk2Var.f404134d = 100000;
        lk2Var.f404135e = 2;
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = 2;
        kr2Var.f403376h = 1;
        kr2Var.f403377i = "AuthorProfileFans";
        kr2Var.f403373e = integer;
        lk2Var.f404137g.add(kr2Var);
        pp2.z8.u0(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), lk2Var, "notifyFinderFansAddCount", null, true, null, 20, null);
    }

    public final void b(ms0 ms0Var) {
        d82 d82Var = new d82();
        com.tencent.mm.protobuf.g byteString = ms0Var.getByteString(1);
        d82Var.parseFrom(byteString != null ? byteString.g() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[processGetMemberMentionCount] finderUsername=" + d82Var.getString(0) + ", msg like count:" + d82Var.getInteger(2) + ", mentionCommentCount:" + d82Var.getInteger(3) + ", followCount:" + d82Var.getInteger(5) + ",  updatetime:" + d82Var.getLong(1), null);
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        int integer = d82Var.getInteger(2);
        int integer2 = d82Var.getInteger(3);
        int integer3 = d82Var.getInteger(5);
        String string = d82Var.getString(0);
        if (string == null) {
            string = "";
        }
        z8VarKe.l(integer, integer2, integer3, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(wq4.ms0 r20) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.q.c(wq4.ms0):void");
    }

    public final void d(ms0 ms0Var) {
        qb2 qb2Var = new qb2();
        boolean z16 = true;
        com.tencent.mm.protobuf.g byteString = ms0Var.getByteString(1);
        qb2Var.parseFrom(byteString != null ? byteString.g() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[processMyAccountSync] finderUsername=" + qb2Var.getString(1), null);
        String string = qb2Var.getString(1);
        if (string != null && string.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        ah0.z.a(np2.b.f313277b, "processMyAccountSync", false, null, null, false, false, new p(qb2Var), 60, null);
    }

    public final void e(ms0 ms0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[processReInit] ...", null);
        vj2 vj2Var = new vj2();
        com.tencent.mm.protobuf.g byteString = ms0Var.getByteString(1);
        if (byteString != null) {
            vj2Var.parseFrom(byteString.g());
            if (vj2Var.getInteger(2) != 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 20L, 1L);
                kotlin.jvm.internal.o.f(vj2Var.getList(0), "getSelf(...)");
                if (!r4.isEmpty()) {
                    LinkedList list = vj2Var.getList(0);
                    kotlin.jvm.internal.o.f(list, "getSelf(...)");
                    ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FinderContact) it.next()).getUsername());
                    }
                    String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ";");
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "replace new finder username %s", strC1);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_REINIT_USERNAME_STRING_SYNC, strC1);
                } else {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_REINIT_USERNAME_STRING_SYNC, "");
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_REINIT_USER_VERSION_INT_SYNC, Integer.valueOf(vj2Var.getInteger(1)));
                int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_USER_VERSION_INT_SYNC, 0);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[processReInit] userVersion=" + iR + " userVersion=" + vj2Var.getInteger(1), null);
                if (iR == vj2Var.getInteger(1) || vj2Var.getInteger(1) == 0) {
                    return;
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_USER_HARD_REINIT_INT_SYNC, 1);
            }
        }
    }

    @Override // b32.o1
    public void e1(ms0 cmdItem, int i16, int i17) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AccountSyncHandler", "[handleCmd] cmdId=" + cmdItem.getInteger(0) + " selector=" + i16 + " scene=" + i17 + ", " + cmdItem.getString(2), null);
        try {
            Result.Companion companion = Result.INSTANCE;
            int integer = cmdItem.getInteger(0);
            if (integer == 101) {
                c(cmdItem);
            } else if (integer == 106) {
                a(cmdItem);
            } else if (integer == 118) {
                k91 k91Var = new k91();
                com.tencent.mm.protobuf.g byteString = cmdItem.getByteString(1);
                k91Var.parseFrom(byteString != null ? byteString.g() : null);
                ((dz0.w6) bv4.n0.c(dz0.w6.class)).Vf(k91Var, true, "FinderAccountSyncHandler");
            } else if (integer == 121) {
                b(cmdItem);
            } else if (integer == 110) {
                e(cmdItem);
            } else if (integer == 111) {
                d(cmdItem);
            }
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.AccountSyncHandler", thM314exceptionOrNullimpl, "", new Object[0]);
            ah0.z.a(np2.b.f313277b, "Finder.AccountSyncHandler", false, null, null, false, false, new o(cmdItem, i16, i17), 60, null);
        }
    }
}
