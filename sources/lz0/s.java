package lz0;

/* loaded from: classes4.dex */
public class s implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ w f301458a;

    public s(w wVar) {
        this.f301458a = wVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        p pVar = this.f301458a.f301462a;
        long jLongValue = ((Long) cVar.a(0)).longValue();
        String str = (String) cVar.a(1);
        String str2 = (String) cVar.a(2);
        pVar.getClass();
        e65.b bVarB = e65.u.b();
        String strB = pVar.f430116o.b("bill_no");
        int iA = pVar.f430116o.a("enter_scene", 0);
        String strB2 = pVar.f430116o.b("chatroom");
        bVarB.b();
        new jz0.a(strB, jLongValue, iA, strB2, str, str2).j().i(new n(pVar, bVarB));
        return null;
    }
}
