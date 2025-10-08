package ec5;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fc5.f;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh2.e;
import pp2.f5;
import wq4.jq2;
import wq4.kr2;
import wq4.kz1;
import wq4.li1;
import wq4.lk2;
import wq4.mq2;
import wq4.nk2;
import wq4.nr2;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f220473a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static a f220474b;

    public static /* synthetic */ void g(c cVar, b bVar, boolean z16, boolean z17, boolean z18, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            z18 = false;
        }
        cVar.f(bVar, z16, z17, z18);
    }

    public final void a(lk2 lk2Var, boolean z16) {
        nk2 nk2VarC = c();
        nk2VarC.set(17, 1);
        nk2VarC.set(13, Integer.valueOf(z16 ? 1 : 0));
        lk2Var.f404136f = new g(nk2VarC.toByteArray());
        LinkedList linkedList = new LinkedList();
        kr2 kr2VarD = d();
        kr2VarD.f403377i = "NearbyEntrance";
        linkedList.add(kr2VarD);
        kr2 kr2VarE = e();
        kr2VarE.f403377i = "NearbyLiveTab";
        kr2VarE.f403378m = "NearbyEntrance";
        linkedList.add(kr2VarE);
        lk2Var.f404137g = linkedList;
    }

    public final void b(lk2 lk2Var, boolean z16, boolean z17, boolean z18, boolean z19) {
        nk2 nk2VarC = c();
        nk2VarC.set(17, 0);
        nk2VarC.set(13, Integer.valueOf(z16 ? 1 : 0));
        li1 li1Var = new li1();
        nk2VarC.set(0, String.valueOf(System.currentTimeMillis()));
        li1Var.set(0, Boolean.TRUE);
        long j16 = z17 ? 3L : 1L;
        if (z18) {
            j16 |= 8;
        }
        if (z19) {
            j16 |= 4;
        }
        li1Var.set(1, Long.valueOf(j16));
        li1Var.set(2, 100);
        li1Var.set(3, Long.valueOf((kc.c() / 1000) + 300));
        li1Var.set(4, 60);
        nk2VarC.set(30, li1Var);
        if (z19) {
            kz1 kz1Var = new kz1();
            kz1Var.set(1, Double.valueOf(0.8d));
            kz1Var.set(0, 1);
            nk2VarC.set(31, kz1Var);
        }
        lk2Var.f404136f = new g(nk2VarC.toByteArray());
        LinkedList linkedList = new LinkedList();
        kr2 kr2VarD = d();
        kr2VarD.f403377i = "FinderLiveEntrance";
        linkedList.add(kr2VarD);
        kr2 kr2VarE = e();
        kr2VarE.f403378m = "FinderLiveEntrance";
        kr2VarE.f403377i = "NearbyLiveTab";
        linkedList.add(kr2VarE);
        long j17 = nk2VarC.getLong(3);
        kr2 kr2Var = new kr2();
        kr2Var.f403376h = 1;
        kr2Var.f403379n = 1;
        kr2Var.f403380o = new g(new nr2().toByteArray());
        kr2Var.f403383r = f220473a.h();
        kr2Var.f403372d = 15;
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = new FinderTipsShowEntranceExtInfo();
        finderTipsShowEntranceExtInfo.set(2, 2);
        finderTipsShowEntranceExtInfo.set(5, "testreport");
        finderTipsShowEntranceExtInfo.set(0, Long.valueOf(j17));
        kr2Var.f403380o = new g(finderTipsShowEntranceExtInfo.toByteArray());
        kr2Var.f403377i = "FinderLiveEntrance";
        linkedList.add(kr2Var);
        lk2Var.f404137g = linkedList;
    }

    public final nk2 c() {
        nk2 nk2Var = new nk2();
        nk2Var.set(12, Integer.valueOf(h()));
        a aVar = f220474b;
        if (aVar == null) {
            o.o("currentRedDotData");
            throw null;
        }
        nk2Var.set(3, Long.valueOf(aVar.f220461a));
        nk2Var.set(9, 12);
        a aVar2 = f220474b;
        if (aVar2 == null) {
            o.o("currentRedDotData");
            throw null;
        }
        nk2Var.set(8, aVar2.f220464d);
        a aVar3 = f220474b;
        if (aVar3 == null) {
            o.o("currentRedDotData");
            throw null;
        }
        nk2Var.set(14, aVar3.f220465e);
        a aVar4 = f220474b;
        if (aVar4 == null) {
            o.o("currentRedDotData");
            throw null;
        }
        nk2Var.set(15, aVar4.f220466f);
        a aVar5 = f220474b;
        if (aVar5 != null) {
            nk2Var.set(16, aVar5.f220467g);
            return nk2Var;
        }
        o.o("currentRedDotData");
        throw null;
    }

    public final kr2 d() {
        kr2 kr2Var = new kr2();
        kr2Var.f403376h = 1;
        a aVar = f220474b;
        if (aVar == null) {
            o.o("currentRedDotData");
            throw null;
        }
        kr2Var.f403375g = aVar.f220462b;
        kr2Var.f403374f = "\u76f4\u64ad\u4e2d";
        kr2Var.f403379n = 1;
        kr2Var.f403372d = 16;
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = new FinderTipsShowEntranceExtInfo();
        a aVar2 = f220474b;
        if (aVar2 == null) {
            o.o("currentRedDotData");
            throw null;
        }
        finderTipsShowEntranceExtInfo.set(0, Long.valueOf(aVar2.f220461a));
        finderTipsShowEntranceExtInfo.set(2, 12);
        kr2Var.f403380o = new g(finderTipsShowEntranceExtInfo.toByteArray());
        return kr2Var;
    }

    public final kr2 e() {
        kr2 kr2Var = new kr2();
        kr2Var.f403376h = 1;
        kr2Var.f403379n = 2;
        kr2Var.f403380o = new g(new nr2().toByteArray());
        kr2Var.f403383r = f220473a.h();
        kr2Var.f403372d = 15;
        return kr2Var;
    }

    public final void f(b redDotType, boolean z16, boolean z17, boolean z18) {
        o.g(redDotType, "redDotType");
        if (f220474b == null) {
            return;
        }
        lk2 lk2Var = new lk2();
        lk2Var.f404134d = 400000;
        lk2Var.f404139i = 0;
        lk2Var.f404135e = 16;
        lk2Var.f404138h = "test";
        jq2 jq2Var = new jq2();
        LinkedList linkedList = new LinkedList();
        mq2 mq2Var = new mq2();
        mq2Var.set(0, lk2Var);
        linkedList.add(mq2Var);
        jq2Var.set(0, linkedList);
        int iOrdinal = redDotType.ordinal();
        if (iOrdinal == 0) {
            b(lk2Var, true, z16, z17, z18);
        } else if (iOrdinal == 1) {
            b(lk2Var, false, z16, z17, z18);
        } else if (iOrdinal == 2) {
            a(lk2Var, true);
        } else if (iOrdinal == 3) {
            a(lk2Var, false);
        }
        ((f2) ((w6) ((f5) n0.c(f5.class))).ke()).Z0(jq2Var, "nearbyRedDotGenerateTest");
        ((rh2.g) ((f) n0.c(f.class))).getClass();
        e.f319600u = 1;
    }

    public final int h() {
        try {
            a aVar = f220474b;
            if (aVar != null) {
                return Integer.parseInt(aVar.f220463c);
            }
            o.o("currentRedDotData");
            throw null;
        } catch (NumberFormatException unused) {
            StringBuilder sb6 = new StringBuilder("saveCurrentTestRedDot NumberFormatException jumpTabId: ");
            a aVar2 = f220474b;
            if (aVar2 == null) {
                o.o("currentRedDotData");
                throw null;
            }
            sb6.append(aVar2.f220463c);
            m2.j("NearbyRedDotGenerate", sb6.toString(), null);
            return 0;
        }
    }
}
