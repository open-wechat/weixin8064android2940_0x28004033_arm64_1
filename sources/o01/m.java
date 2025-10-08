package o01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import java.util.LinkedList;
import wq4.og3;
import wq4.pg3;

/* loaded from: classes13.dex */
public class m extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f315827d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f315828e;

    public m() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new og3();
        lVar.f66575b = new pg3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/autofill/getinfo";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f315828e = oVarA;
        og3 og3Var = (og3) oVarA.f66620a.f66594a;
        og3Var.f406541g = 2;
        LinkedList linkedList = new LinkedList();
        linkedList.add("invoice_info.title");
        linkedList.add("invoice_info.tax_number");
        linkedList.add("invoice_info.bank_number");
        linkedList.add("invoice_info.bank_name");
        linkedList.add("invoice_info.type");
        linkedList.add("invoice_info.email");
        linkedList.add("invoice_info.company_address");
        linkedList.add("invoice_info.company_address_detail");
        linkedList.add("invoice_info.company_address_postcode");
        linkedList.add("invoice_info.phone");
        og3Var.f406540f = linkedList;
        og3Var.f406539e = false;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f315827d = u0Var;
        return dispatch(sVar, this.f315828e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0122  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r17, int r18, int r19, java.lang.String r20, com.tencent.mm.network.v0 r21, byte[] r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o01.m.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
