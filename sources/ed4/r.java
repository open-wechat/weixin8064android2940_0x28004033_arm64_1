package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.g1;
import com.tencent.mm.plugin.voip.model.h3;
import com.tencent.mm.plugin.voip.model.j3;
import com.tencent.mm.plugin.voip.model.l1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import rg0.j1;
import wq4.ac5;
import wq4.aq6;
import wq4.bc5;
import wq4.gq6;
import wq4.lo6;

/* loaded from: classes13.dex */
public class r implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f220558d;

    public r(s sVar) {
        this.f220558d = sVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        byte[] byteArray;
        StringBuilder sb6 = new StringBuilder("Redirect response:");
        sb6.append(i16);
        sb6.append(" errCode:");
        sb6.append(i17);
        sb6.append(" status:");
        s sVar = this.f220558d;
        sb6.append(sVar.f220548g.f166454a);
        nd4.d0.c("MicroMsg.Voip.Redirect", sb6.toString());
        if (i16 != 0 || i17 != 0) {
            nd4.d0.b("MicroMsg.Voip.Redirect", " redirect response with error code:" + i17 + "error type" + i16);
            return;
        }
        g1 g1Var = sVar.f220548g;
        l1 l1Var = g1Var.f166478x.Q1;
        l1Var.getClass();
        l1Var.g((int) (System.currentTimeMillis() - l1Var.Q));
        gq6 gq6Var = (gq6) sVar.N();
        nd4.d0.c("MicroMsg.Voip.Redirect", "room " + gq6Var.f400181d + " member " + gq6Var.f400187m + " key " + gq6Var.f400186i + " relay addr cnt " + gq6Var.f400182e + " RedirectThreshold " + gq6Var.f400190p + " RedirectDecision " + gq6Var.f400191q);
        lo6 lo6Var = new lo6();
        lo6 lo6Var2 = new lo6();
        lo6 lo6Var3 = new lo6();
        lo6Var.f404292d = gq6Var.f400182e;
        LinkedList linkedList = gq6Var.f400183f;
        lo6Var.f404293e = linkedList;
        lo6Var2.f404292d = gq6Var.f400184g;
        lo6Var2.f404293e = gq6Var.f400185h;
        lo6Var3.f404292d = gq6Var.f400188n;
        LinkedList linkedList2 = gq6Var.f400189o;
        lo6Var3.f404293e = linkedList2;
        boolean z16 = gq6Var.f400191q == 2;
        j3 j3Var = g1Var.B;
        aq6 aq6Var = gq6Var.f400192r;
        j3Var.getClass();
        j1.e().j(new h3(j3Var, aq6Var, z16));
        aq6 aq6Var2 = gq6Var.f400192r;
        if ((aq6Var2 == null || aq6Var2.f395019m == 0) && gq6Var.f400182e > 0) {
            nd4.d0.c("MicroMsg.Voip.Redirect", "use old method to add redirect conn");
            bc5 bc5Var = new bc5();
            ac5 ac5Var = new ac5();
            ac5Var.f394633d = 0;
            ac5Var.f394634e = "";
            ac5Var.f394635f = "";
            ac5Var.f394636g = nd4.d0.e(a3.f181960a);
            ac5Var.f394637h = 4;
            ac5Var.f394638i = 2;
            ac5Var.f394639m = new lo6();
            lo6 lo6Var4 = new lo6();
            ac5Var.f394640n = lo6Var4;
            lo6 lo6Var5 = ac5Var.f394639m;
            lo6Var5.f404292d = gq6Var.f400182e;
            lo6Var5.f404293e = linkedList;
            lo6Var4.f404292d = gq6Var.f400188n;
            lo6Var4.f404293e = linkedList2;
            bc5Var.f395452e.add(ac5Var);
            bc5Var.f395451d = 1;
            try {
                byteArray = bc5Var.toByteArray();
            } catch (Exception unused) {
                m2.e("MicroMsg.Voip.Redirect", "conn info to byte array fail..", null);
                byteArray = null;
            }
            int iAddNewRelayConns = g1Var.f166478x.AddNewRelayConns(byteArray, byteArray.length, 1, z16);
            if (iAddNewRelayConns != 0) {
                nd4.d0.b("MicroMsg.Voip.Redirect", "redirect relay conns fail ret:" + iAddNewRelayConns);
            }
        }
    }
}
