package e64;

import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import gl.d4;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.df5;
import wq4.jd;

/* loaded from: classes8.dex */
public class z1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f219411d;

    /* renamed from: e, reason: collision with root package name */
    public String f219412e;

    /* renamed from: f, reason: collision with root package name */
    public String f219413f;

    /* renamed from: g, reason: collision with root package name */
    public int f219414g;

    /* renamed from: h, reason: collision with root package name */
    public int f219415h;

    /* renamed from: i, reason: collision with root package name */
    public String f219416i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) fVar;
        return oy0.f.a(this.BaseRequest, z1Var.BaseRequest) && oy0.f.a(this.f219411d, z1Var.f219411d) && oy0.f.a(this.f219412e, z1Var.f219412e) && oy0.f.a(this.f219413f, z1Var.f219413f) && oy0.f.a(Integer.valueOf(this.f219414g), Integer.valueOf(z1Var.f219414g)) && oy0.f.a(Integer.valueOf(this.f219415h), Integer.valueOf(z1Var.f219415h)) && oy0.f.a(this.f219416i, z1Var.f219416i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f219411d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f219412e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f219413f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f219414g);
            aVar.e(6, this.f219415h);
            String str4 = this.f219416i;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f219411d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f219412e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f219413f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iE = i17 + gl5.a.e(5, this.f219414g) + gl5.a.e(6, this.f219415h);
            String str8 = this.f219416i;
            return str8 != null ? iE + gl5.a.j(8, str8) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        z1 z1Var = (z1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    z1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                z1Var.f219411d = aVar3.k(iIntValue);
                return 0;
            case 3:
                z1Var.f219412e = aVar3.k(iIntValue);
                return 0;
            case 4:
                z1Var.f219413f = aVar3.k(iIntValue);
                return 0;
            case 5:
                z1Var.f219414g = aVar3.g(iIntValue);
                return 0;
            case 6:
                z1Var.f219415h = aVar3.g(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                z1Var.f219416i = aVar3.k(iIntValue);
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jd jdVar = this.BaseRequest;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseRequest", jdVar, false);
            eVar.d(jSONObject, "topic_id", this.f219411d, false);
            eVar.d(jSONObject, "text_status_id", this.f219412e, false);
            eVar.d(jSONObject, d4.COL_USERNAME, this.f219413f, false);
            eVar.d(jSONObject, "delete_flag", Integer.valueOf(this.f219414g), false);
            eVar.d(jSONObject, "type", Integer.valueOf(this.f219415h), false);
            eVar.d(jSONObject, ClientInfoTable.Columns.CLIENTID, this.f219416i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
