package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class dp3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f397476d;

    /* renamed from: e */
    public final LinkedList f397477e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dp3)) {
            return false;
        }
        dp3 dp3Var = (dp3) fVar;
        return oy0.f.a(Integer.valueOf(this.f397476d), Integer.valueOf(dp3Var.f397476d)) && oy0.f.a(this.f397477e, dp3Var.f397477e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397477e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397476d);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f397476d) + 0 + gl5.a.g(2, 8, linkedList);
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
        dp3 dp3Var = (dp3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dp3Var.f397476d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            q30 q30Var = new q30();
            if (bArr2 != null && bArr2.length > 0) {
                q30Var.parseFrom(bArr2);
            }
            dp3Var.f397477e.add(q30Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f397476d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Count", numValueOf, false);
            eVar.d(jSONObject, "ImgInfo", this.f397477e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
