package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class g1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f219102d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f219103e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f219104f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) fVar;
        return oy0.f.a(this.BaseResponse, g1Var.BaseResponse) && oy0.f.a(this.f219102d, g1Var.f219102d) && oy0.f.a(this.f219103e, g1Var.f219103e) && oy0.f.a(Boolean.valueOf(this.f219104f), Boolean.valueOf(g1Var.f219104f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219102d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f219103e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.a(4, this.f219104f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f219103e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.a(4, this.f219104f);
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
        g1 g1Var = (g1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                g1Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                g1Var.f219103e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            g1Var.f219104f = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            n1 n1Var = new n1();
            if (bArr3 != null && bArr3.length > 0) {
                n1Var.parseFrom(bArr3);
            }
            g1Var.f219102d.add(n1Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "histories", this.f219102d, false);
            eVar.d(jSONObject, "context", this.f219103e, false);
            eVar.d(jSONObject, "continue_flag", Boolean.valueOf(this.f219104f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
