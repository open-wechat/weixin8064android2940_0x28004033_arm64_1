package o01;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import nt0.n8;
import wq4.ai5;
import wq4.bi5;
import wq4.hk3;

/* loaded from: classes13.dex */
public class r extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f315840d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f315841e;

    /* renamed from: f, reason: collision with root package name */
    public bi5 f315842f;

    public r(ry2.b bVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ai5();
        lVar.f66575b = new bi5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/autofill/saveinfo";
        lVar.f66577d = x31.d.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f315841e = oVarA;
        ai5 ai5Var = (ai5) oVarA.f66620a.f66594a;
        ai5Var.f394826f = 2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append("{\"user_uin\":" + n8.b().D() + " ,\"user_data_list\": [");
        if (bVar.f350664e.equals("0")) {
            sb6.append("{\"group_key\": \"invoice_info\",\"group_info\": {\"group_id\": " + bVar.f350663d + ",\"field_list\": [{\"key\": \"type\",\"value\": \"" + bVar.f350664e + "\"},{\"key\": \"title\",\"value\": \"" + bVar.f350665f + "\"},{\"key\": \"tax_number\",\"value\": \"" + bVar.f350667h + "\"},{\"key\": \"bank_number\",\"value\": \"" + bVar.f350668i + "\"},{\"key\": \"phone\",\"value\": \"" + bVar.f350671o + "\"},{\"key\": \"company_address_detail\",\"value\": \"" + bVar.f350674r + "\"},{\"key\": \"bank_name\",\"value\": \"" + bVar.f350669m + "\"}]}}");
        } else {
            sb6.append("{\"group_key\": \"invoice_info\",\"group_info\": {\"group_id\": " + bVar.f350663d + ",\"field_list\": [{\"key\": \"type\",\"value\": \"" + bVar.f350664e + "\"},{\"key\": \"title\",\"value\": \"" + bVar.f350666g + "\"},{\"key\": \"phone\",\"value\": \"" + bVar.f350672p + "\"},{\"key\": \"email\",\"value\": \"" + bVar.f350673q + "\"}]}}");
        }
        sb6.append("]}");
        ai5Var.f394825e = sb6.toString();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f315840d = u0Var;
        return dispatch(sVar, this.f315841e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return x31.d.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        LinkedList linkedList;
        if (i17 == 0 && i18 == 0) {
            bi5 bi5Var = (bi5) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            this.f315842f = bi5Var;
            if (bi5Var != null && (linkedList = bi5Var.f395583d) != null && linkedList.size() > 0 && this.f315842f.f395583d.get(0) != null) {
                m2.j("MicroMsg.NetSceneSaveUserAutoFillInfo", "resp groupId is.." + ((hk3) this.f315842f.f395583d.get(0)).f400854e, null);
            }
        }
        this.f315840d.onSceneEnd(i17, i18, str, this);
    }
}
