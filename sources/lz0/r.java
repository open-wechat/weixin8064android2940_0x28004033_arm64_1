package lz0;

/* loaded from: classes4.dex */
public class r implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ w f301457a;

    public r(w wVar) {
        this.f301457a = wVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        p pVar = this.f301457a.f301462a;
        String strB = pVar.f430116o.b("bill_no");
        int iA = pVar.f430116o.a("enter_scene", 0);
        e65.u.a(((e65.q) e65.u.g(strB, Integer.valueOf(iA), pVar.f430116o.b("chatroom"))).u(pVar.f301455s.f275186b));
        return null;
    }
}
