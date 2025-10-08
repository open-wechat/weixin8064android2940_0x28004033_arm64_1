package lz0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class v implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ w f301461a;

    public v(w wVar) {
        this.f301461a = wVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        p pVar = this.f301461a.f301462a;
        String strB = pVar.f430116o.b("bill_no");
        String strB2 = pVar.f430116o.b("chatroom");
        int iA = pVar.f430116o.a("enter_scene", 0);
        m2.j("MicroMsg.PaylistAAInteractor", "urgeAAPay", null);
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new jz0.b(strB, strB2, iA).j().i(new o(pVar, bVarB));
        return null;
    }
}
