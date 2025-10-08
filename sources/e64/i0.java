package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f219160d;

    /* renamed from: e */
    public String f219161e;

    /* renamed from: f */
    public final LinkedList f219162f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(Integer.valueOf(this.f219160d), Integer.valueOf(i0Var.f219160d)) && oy0.f.a(this.f219161e, i0Var.f219161e) && oy0.f.a(this.f219162f, i0Var.f219162f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219162f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219160d);
            String str = this.f219161e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219160d) + 0;
            String str2 = this.f219161e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 8, linkedList);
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            i0Var.f219160d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            i0Var.f219161e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            j0 j0Var = new j0();
            if (bArr2 != null && bArr2.length > 0) {
                j0Var.parseFrom(bArr2);
            }
            i0Var.f219162f.add(j0Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219160d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "elementType", numValueOf, false);
            eVar.d(jSONObject, "elementKey", this.f219161e, false);
            eVar.d(jSONObject, "jumpInfos", this.f219162f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
