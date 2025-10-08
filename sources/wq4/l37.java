package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class l37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f403726d;

    /* renamed from: e */
    public String f403727e;

    /* renamed from: f */
    public String f403728f;

    /* renamed from: g */
    public final LinkedList f403729g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l37)) {
            return false;
        }
        l37 l37Var = (l37) fVar;
        return oy0.f.a(this.f403726d, l37Var.f403726d) && oy0.f.a(this.f403727e, l37Var.f403727e) && oy0.f.a(this.f403728f, l37Var.f403728f) && oy0.f.a(this.f403729g, l37Var.f403729g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403729g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403726d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403727e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f403728f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f403726d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f403727e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f403728f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        l37 l37Var = (l37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l37Var.f403726d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l37Var.f403727e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            l37Var.f403728f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            wi5 wi5Var = new wi5();
            if (bArr2 != null && bArr2.length > 0) {
                wi5Var.parseFrom(bArr2);
            }
            l37Var.f403729g.add(wi5Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f403726d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "appid", str, false);
            eVar.d(jSONObject, "nick_name", this.f403727e, false);
            eVar.d(jSONObject, "icon_url", this.f403728f, false);
            eVar.d(jSONObject, "scope_item_list", this.f403729g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
