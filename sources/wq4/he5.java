package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class he5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public fe5 f400750d;

    /* renamed from: e */
    public String f400751e;

    /* renamed from: f */
    public me5 f400752f;

    /* renamed from: g */
    public String f400753g;

    /* renamed from: h */
    public String f400754h;

    /* renamed from: i */
    public int f400755i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof he5)) {
            return false;
        }
        he5 he5Var = (he5) fVar;
        return oy0.f.a(this.f400750d, he5Var.f400750d) && oy0.f.a(this.f400751e, he5Var.f400751e) && oy0.f.a(this.f400752f, he5Var.f400752f) && oy0.f.a(this.f400753g, he5Var.f400753g) && oy0.f.a(this.f400754h, he5Var.f400754h) && oy0.f.a(Integer.valueOf(this.f400755i), Integer.valueOf(he5Var.f400755i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fe5 fe5Var = this.f400750d;
            if (fe5Var != null) {
                aVar.i(1, fe5Var.computeSize());
                this.f400750d.writeFields(aVar);
            }
            String str = this.f400751e;
            if (str != null) {
                aVar.j(2, str);
            }
            me5 me5Var = this.f400752f;
            if (me5Var != null) {
                aVar.i(3, me5Var.computeSize());
                this.f400752f.writeFields(aVar);
            }
            String str2 = this.f400753g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f400754h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f400755i);
            return 0;
        }
        if (i16 == 1) {
            fe5 fe5Var2 = this.f400750d;
            int i17 = fe5Var2 != null ? 0 + gl5.a.i(1, fe5Var2.computeSize()) : 0;
            String str4 = this.f400751e;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            me5 me5Var2 = this.f400752f;
            if (me5Var2 != null) {
                i17 += gl5.a.i(3, me5Var2.computeSize());
            }
            String str5 = this.f400753g;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f400754h;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            return i17 + gl5.a.e(6, this.f400755i);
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
        he5 he5Var = (he5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    fe5 fe5Var3 = new fe5();
                    if (bArr != null && bArr.length > 0) {
                        fe5Var3.parseFrom(bArr);
                    }
                    he5Var.f400750d = fe5Var3;
                }
                return 0;
            case 2:
                he5Var.f400751e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    me5 me5Var3 = new me5();
                    if (bArr2 != null && bArr2.length > 0) {
                        me5Var3.parseFrom(bArr2);
                    }
                    he5Var.f400752f = me5Var3;
                }
                return 0;
            case 4:
                he5Var.f400753g = aVar3.k(iIntValue);
                return 0;
            case 5:
                he5Var.f400754h = aVar3.k(iIntValue);
                return 0;
            case 6:
                he5Var.f400755i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            fe5 fe5Var = this.f400750d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "item", fe5Var, false);
            eVar.d(jSONObject, "event_id", this.f400751e, false);
            eVar.d(jSONObject, "event_time", this.f400752f, false);
            eVar.d(jSONObject, "data_json", this.f400753g, false);
            eVar.d(jSONObject, "local_item_request_id", this.f400754h, false);
            eVar.d(jSONObject, "item_retry_cnt", Integer.valueOf(this.f400755i), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
