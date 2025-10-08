package lz0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class q implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ w f301456a;

    public q(w wVar) {
        this.f301456a = wVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        p pVar = this.f301456a.f301462a;
        long jLongValue = ((Long) cVar.a(0)).longValue();
        String str = (String) cVar.a(1);
        String str2 = (String) cVar.a(2);
        String strB = pVar.f430116o.b("bill_no");
        String strB2 = pVar.f430116o.b("chatroom");
        int i16 = pVar.f430116o.a("enter_scene", 0) != 1 ? 2 : 1;
        m2.j("MicroMsg.PaylistAAInteractor", "aaPay, payAmount: %s, billNo: %s, chatroom: %s\uff0cdesc:%s", Long.valueOf(jLongValue), strB, strB2, str);
        Long lValueOf = Long.valueOf(jLongValue);
        Integer numValueOf = Integer.valueOf(i16);
        e65.q qVar = new e65.q();
        qVar.y(strB, lValueOf, numValueOf, strB2, str, str2);
        qVar.u(pVar.f301454r.f275180b);
        e65.u.a(qVar);
        return null;
    }
}
