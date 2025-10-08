package lz0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class t implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ w f301459a;

    public t(w wVar) {
        this.f301459a = wVar;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        p pVar = this.f301459a.f301462a;
        String strB = pVar.f430116o.b("bill_no");
        int iA = pVar.f430116o.a("enter_scene", 0);
        String strB2 = pVar.f430116o.b("chatroom");
        String strB3 = pVar.f430116o.b("key_sign");
        int iA2 = pVar.f430116o.a("key_ver", 0);
        m2.j("MicroMsg.PaylistAAInteractor", "getPayListDetail, billNo: %s, scene: %s, chatRoom: %s", strB, Integer.valueOf(iA), strB2);
        e65.u.a(((e65.q) e65.u.i(strB, Integer.valueOf(iA), strB2, strB3, Integer.valueOf(iA2))).u(pVar.f301453q.f275163b));
        return null;
    }
}
