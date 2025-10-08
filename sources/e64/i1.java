package e64;

import java.util.LinkedList;
import org.json.JSONObject;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class i1 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f219163d;

    /* renamed from: e, reason: collision with root package name */
    public int f219164e;

    /* renamed from: f, reason: collision with root package name */
    public int f219165f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) fVar;
        return oy0.f.a(this.BaseResponse, i1Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f219163d), Integer.valueOf(i1Var.f219163d)) && oy0.f.a(Integer.valueOf(this.f219164e), Integer.valueOf(i1Var.f219164e)) && oy0.f.a(Integer.valueOf(this.f219165f), Integer.valueOf(i1Var.f219165f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f219163d);
            aVar.e(3, this.f219164e);
            aVar.e(4, this.f219165f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f219163d) + gl5.a.e(3, this.f219164e) + gl5.a.e(4, this.f219165f);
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
        i1 i1Var = (i1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                i1Var.f219163d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                i1Var.f219164e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            i1Var.f219165f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            i1Var.BaseResponse = kdVar3;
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
            eVar.d(jSONObject, "liked_count", Integer.valueOf(this.f219163d), false);
            eVar.d(jSONObject, "live_member_count", Integer.valueOf(this.f219164e), false);
            eVar.d(jSONObject, "referenced_count", Integer.valueOf(this.f219165f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
