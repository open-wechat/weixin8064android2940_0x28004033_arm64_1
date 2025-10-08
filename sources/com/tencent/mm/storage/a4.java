package com.tencent.mm.storage;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a4 {

    /* renamed from: a, reason: collision with root package name */
    public final z3 f183228a;

    public a4() throws Throwable {
        z3 z3Var = new z3();
        this.f183228a = z3Var;
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().h());
        sb6.append("checkmsgid.ini");
        byte[] bArrO = com.tencent.mm.vfs.w6.O(sb6.toString(), 0, -1);
        if (com.tencent.mm.sdk.platformtools.x8.M0(bArrO)) {
            return;
        }
        try {
            z3Var.parseFrom(bArrO);
            if (b()) {
                c();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.DelSvrIdMgr", "DelSvrIDs parse Error", null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DelSvrIdMgr", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
    }

    public void a(int i16, long j16, long j17, boolean z16) {
        if (j16 == 0) {
            return;
        }
        if (z16) {
            b();
        }
        int i17 = i16 - ((int) (j17 / 86400));
        z3 z3Var = this.f183228a;
        if (i17 == 0) {
            z3Var.f184819h.add(Long.valueOf(j16));
        } else if (i17 == 1) {
            z3Var.f184820i.add(Long.valueOf(j16));
        } else if (i17 != 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DelSvrIdMgr", "should not add to thease lists, dayIndex:%d", Integer.valueOf(i17));
        } else {
            z3Var.f184821m.add(Long.valueOf(j16));
        }
        if (z16) {
            c();
        }
    }

    public boolean b() {
        z3 z3Var = this.f183228a;
        int i16 = z3Var.f184815d;
        z3Var.f184819h.size();
        z3Var.f184820i.size();
        z3Var.f184821m.size();
        int iI1 = (int) (com.tencent.mm.sdk.platformtools.x8.i1() / 86400);
        int i17 = iI1 - z3Var.f184815d;
        z3Var.f184815d = iI1;
        if (i17 == 0) {
            return false;
        }
        if (i17 == 1) {
            z3Var.f184821m = z3Var.f184820i;
            LinkedList linkedList = z3Var.f184819h;
            z3Var.f184820i = linkedList;
            linkedList.clear();
            return true;
        }
        if (i17 != 2) {
            z3Var.f184821m.clear();
            z3Var.f184820i.clear();
            z3Var.f184819h.clear();
            return true;
        }
        z3Var.f184821m = z3Var.f184819h;
        z3Var.f184820i.clear();
        z3Var.f184819h.clear();
        return true;
    }

    public final void c() {
        Long lValueOf = Long.valueOf(Thread.currentThread().getId());
        z3 z3Var = this.f183228a;
        Integer numValueOf = Integer.valueOf(z3Var.f184819h.size());
        Integer numValueOf2 = Integer.valueOf(z3Var.f184820i.size());
        Integer numValueOf3 = Integer.valueOf(z3Var.f184821m.size());
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DelSvrIdMgr", "summerdel toFile tid[%d] [%d, %d ,%d] stack[%s]", lValueOf, numValueOf, numValueOf2, numValueOf3, new com.tencent.mm.sdk.platformtools.c4());
        try {
            z3Var.f184818g.clear();
            z3Var.f184817f.clear();
            z3Var.f184816e.clear();
            z3 z3Var2 = new z3();
            LinkedList linkedList = z3Var2.f184819h;
            linkedList.addAll(z3Var.f184819h);
            z3Var2.f184820i.addAll(z3Var.f184820i);
            z3Var2.f184821m.addAll(z3Var.f184821m);
            byte[] byteArray = z3Var2.toByteArray();
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.i();
            sb6.append(rg0.j1.u().h());
            sb6.append("checkmsgid.ini");
            com.tencent.mm.vfs.w6.T(sb6.toString(), byteArray, 0, byteArray.length);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DelSvrIdMgr", "summerdel toFile done [%d, %d, %d] data len[%d]", Integer.valueOf(linkedList.size()), Integer.valueOf(z3Var2.f184820i.size()), Integer.valueOf(z3Var2.f184821m.size()), Integer.valueOf(byteArray.length));
        } catch (Exception e16) {
            ql3.f.INSTANCE.idkeyStat(111L, 168L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DelSvrIdMgr", e16, "summerdel ", new Object[0]);
        }
    }
}
