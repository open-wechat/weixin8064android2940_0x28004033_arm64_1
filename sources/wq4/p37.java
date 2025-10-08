package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class p37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f407032d;

    /* renamed from: e */
    public final LinkedList f407033e = new LinkedList();

    /* renamed from: f */
    public int f407034f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p37)) {
            return false;
        }
        p37 p37Var = (p37) fVar;
        return oy0.f.a(this.f407032d, p37Var.f407032d) && oy0.f.a(this.f407033e, p37Var.f407033e) && oy0.f.a(Integer.valueOf(this.f407034f), Integer.valueOf(p37Var.f407034f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407033e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407032d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f407034f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f407032d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f407034f);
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
        p37 p37Var = (p37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p37Var.f407032d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            p37Var.f407034f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            n37 n37Var = new n37();
            if (bArr2 != null && bArr2.length > 0) {
                n37Var.parseFrom(bArr2);
            }
            p37Var.f407033e.add(n37Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f407032d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, gl.d4.COL_USERNAME, str, false);
            eVar.d(jSONObject, "scope_item_list", this.f407033e, false);
            eVar.d(jSONObject, "update_time", Integer.valueOf(this.f407034f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
