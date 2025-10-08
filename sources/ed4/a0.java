package ed4;

import com.tencent.mapsdk.internal.km;
import com.tencent.mm.modelbase.u0;
import java.util.LinkedList;
import wq4.oh5;
import wq4.pq6;
import wq4.qq6;
import wq4.rq6;

/* loaded from: classes11.dex */
public class a0 extends e0 {
    public a0(int i16, long j16, String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qq6();
        lVar.f66575b = new rq6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipstatreport";
        lVar.f66577d = km.f31538e;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f220545d = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        qq6 qq6Var = (qq6) fVar;
        pq6 pq6Var = new pq6();
        oh5 oh5Var = new oh5();
        oh5Var.c(str2);
        pq6Var.f407577d = oh5Var;
        pq6 pq6Var2 = new pq6();
        oh5 oh5Var2 = new oh5();
        oh5Var2.c(str3);
        pq6Var2.f407577d = oh5Var2;
        pq6 pq6Var3 = new pq6();
        oh5 oh5Var3 = new oh5();
        oh5Var3.c(str4);
        pq6Var3.f407577d = oh5Var3;
        pq6 pq6Var4 = new pq6();
        oh5 oh5Var4 = new oh5();
        oh5Var4.c(str5);
        pq6Var4.f407577d = oh5Var4;
        pq6 pq6Var5 = new pq6();
        oh5 oh5Var5 = new oh5();
        oh5Var5.c(str6);
        pq6Var5.f407577d = oh5Var5;
        qq6Var.f408444d = pq6Var;
        qq6Var.f408446f = pq6Var2;
        qq6Var.f408445e = pq6Var3;
        qq6Var.f408447g = pq6Var4;
        qq6Var.f408449i = pq6Var5;
        nd4.d0.a("MicroMsg.NetSceneVoipStatReport", "natReportList length:" + strArr.length);
        LinkedList linkedList = new LinkedList();
        for (int i17 = 0; i17 < strArr.length; i17++) {
            oh5 oh5Var6 = new oh5();
            oh5Var6.f406577d = strArr[i17];
            oh5Var6.f406578e = true;
            linkedList.add(oh5Var6);
        }
        qq6Var.f408450m = linkedList.size();
        qq6Var.f408451n = linkedList;
        LinkedList linkedList2 = new LinkedList();
        for (String str7 : strArr2) {
            oh5 oh5Var7 = new oh5();
            oh5Var7.f406577d = str7;
            oh5Var7.f406578e = true;
            linkedList2.add(oh5Var7);
        }
        qq6Var.f408452o = linkedList2.size();
        qq6Var.f408453p = linkedList2;
        LinkedList linkedList3 = new LinkedList();
        for (String str8 : strArr3) {
            oh5 oh5Var8 = new oh5();
            oh5Var8.f406577d = str8;
            oh5Var8.f406578e = true;
            linkedList3.add(oh5Var8);
        }
        qq6Var.f408454q = linkedList3.size();
        qq6Var.f408455r = linkedList3;
        LinkedList linkedList4 = new LinkedList();
        for (String str9 : strArr4) {
            oh5 oh5Var9 = new oh5();
            oh5Var9.f406577d = str9;
            oh5Var9.f406578e = true;
            linkedList4.add(oh5Var9);
        }
        qq6Var.f408456s = linkedList4.size();
        qq6Var.f408457t = linkedList4;
    }

    @Override // ed4.e0
    public u0 M() {
        return new z(this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return km.f31538e;
    }
}
