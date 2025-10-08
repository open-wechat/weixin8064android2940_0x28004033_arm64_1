package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class co extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396602d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396603e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396604f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof co)) {
            return false;
        }
        co coVar = (co) fVar;
        return oy0.f.a(this.f396602d, coVar.f396602d) && oy0.f.a(this.f396603e, coVar.f396603e) && oy0.f.a(this.f396604f, coVar.f396604f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396604f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f396602d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f396603e;
            if (gVar2 != null) {
                aVar.b(2, gVar2);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar3 = this.f396602d;
            int iB = gVar3 != null ? 0 + gl5.a.b(1, gVar3) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f396603e;
            if (gVar4 != null) {
                iB += gl5.a.b(2, gVar4);
            }
            return iB + gl5.a.g(3, 8, linkedList);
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
        co coVar = (co) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            coVar.f396602d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            coVar.f396603e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            bo5 bo5Var = new bo5();
            if (bArr2 != null && bArr2.length > 0) {
                bo5Var.parseFrom(bArr2);
            }
            coVar.f396604f.add(bo5Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.tencent.mm.protobuf.g gVar = this.f396602d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Title", gVar, false);
            eVar.d(jSONObject, "ServiceUrl", this.f396603e, false);
            eVar.d(jSONObject, "ItemFieldList", this.f396604f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
