package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.c51;
import wq4.d51;
import wq4.hm2;
import wq4.is0;
import wq4.kd;
import wq4.oh5;
import wq4.pa6;
import wq4.rq0;
import wq4.ws3;

/* loaded from: classes2.dex */
public final class l1 extends qp2.o {

    /* renamed from: t */
    public final c51 f235541t;

    public l1(int i16, long j16, Long l16, String str, int i17, com.tencent.mm.protobuf.g gVar, al2 al2Var, String str2, int i18, ws3 ws3Var) {
        super(al2Var, null, 2, null);
        this.f235541t = new c51();
        E(this, "", i16, l16, j16, gVar, null, al2Var, str2, str, i17, !x8.K0(str) ? 4 : 0, null, 0, 0.0f, 0.0f, null, i18, ws3Var, 63488, null);
    }

    public static void E(l1 l1Var, String str, int i16, Long l16, long j16, com.tencent.mm.protobuf.g gVar, hm2 hm2Var, al2 al2Var, String str2, String str3, int i17, int i18, com.tencent.mm.protobuf.g gVar2, int i19, float f16, float f17, pa6 pa6Var, int i26, ws3 ws3Var, int i27, Object obj) {
        int i28;
        String str4 = (i27 & 128) != 0 ? null : str2;
        String str5 = (i27 & 256) != 0 ? "" : str3;
        int i29 = (i27 & 512) != 0 ? 0 : i17;
        int i36 = (i27 & 1024) != 0 ? 0 : i18;
        com.tencent.mm.protobuf.g gVar3 = (i27 & 2048) != 0 ? null : gVar2;
        int i37 = (i27 & 4096) != 0 ? 0 : i19;
        float f18 = (i27 & 8192) != 0 ? 0.0f : f16;
        float f19 = (i27 & 16384) == 0 ? f17 : 0.0f;
        pa6 pa6Var2 = (32768 & i27) != 0 ? null : pa6Var;
        int i38 = (65536 & i27) != 0 ? 0 : i26;
        ws3 ws3Var2 = (i27 & 131072) != 0 ? null : ws3Var;
        l1Var.getClass();
        i4 i4Var = i4.f235504a;
        rq0 rq0VarB = i4Var.b(817, al2Var);
        c51 c51Var = l1Var.f235541t;
        c51Var.set(1, rq0VarB);
        if (l16 != null) {
            l16.longValue();
            c51Var.set(7, Long.valueOf(l16.longValue()));
        }
        c51Var.set(3, Integer.valueOf(i16));
        c51Var.set(4, str);
        c51Var.set(2, gVar);
        c51Var.set(13, Long.valueOf(j16));
        c51Var.set(10, hm2Var);
        c51Var.set(15, str5);
        c51Var.set(16, Integer.valueOf(i29));
        c51Var.set(11, Integer.valueOf(i36));
        c51Var.set(14, gVar3);
        c51Var.set(8, Integer.valueOf(i37));
        c51Var.set(5, Float.valueOf(f18));
        c51Var.set(6, Float.valueOf(f19));
        c51Var.set(9, pa6Var2);
        c51Var.set(20, Integer.valueOf(i38));
        if (str4 != null) {
            byte[] bytes = str4.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            i28 = 0;
            c51Var.set(17, new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        } else {
            i28 = 0;
        }
        i4Var.h((rq0) c51Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : i28), Long.valueOf(c51Var.getLong(7)))), null);
        i4Var.j((rq0) c51Var.getCustom(1), ws3Var2);
        l1Var.D();
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        d51 resp = (d51) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        rq0 rq0Var = (rq0) this.f235541t.getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final void D() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        is0 is0VarM = i4.f235504a.m();
        c51 c51Var = this.f235541t;
        c51Var.set(12, is0VarM);
        lVar.f66574a = c51Var;
        d51 d51Var = new d51();
        d51Var.set(0, new kd());
        kd kdVar = (kd) d51Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = d51Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergettopiclist";
        lVar.f66577d = 817;
        k(lVar.a());
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        d51 resp = (d51) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetTopicFeed", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(sf2.q6 args, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(args, "args");
        c51 c51Var = new c51();
        this.f235541t = c51Var;
        i4 i4Var = i4.f235504a;
        c51Var.set(1, i4Var.b(817, al2Var));
        c51Var.set(2, args.f355543a);
        c51Var.set(3, Integer.valueOf(args.f355544b));
        c51Var.set(7, Long.valueOf(args.f355545c));
        c51Var.set(13, Long.valueOf(args.f355546d));
        c51Var.set(18, Integer.valueOf(args.f355547e));
        c51Var.set(14, args.f355548f);
        i4Var.h((rq0) c51Var.getCustom(1), ph5.b0.c(new oh5.l(Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0), Long.valueOf(c51Var.getLong(7)))), null);
        D();
    }
}
