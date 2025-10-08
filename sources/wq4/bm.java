package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class bm extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public kg1 f395701d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f395702e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bm)) {
            return false;
        }
        bm bmVar = (bm) fVar;
        return oy0.f.a(this.f395701d, bmVar.f395701d) && oy0.f.a(this.f395702e, bmVar.f395702e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kg1 kg1Var = this.f395701d;
            if (kg1Var != null) {
                aVar.i(1, kg1Var.computeSize());
                this.f395701d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f395702e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kg1 kg1Var2 = this.f395701d;
            int i17 = kg1Var2 != null ? 0 + gl5.a.i(1, kg1Var2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f395702e;
            return gVar2 != null ? i17 + gl5.a.b(2, gVar2) : i17;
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
        bm bmVar = (bm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            bmVar.f395702e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kg1 kg1Var3 = new kg1();
            if (bArr != null && bArr.length > 0) {
                kg1Var3.parseFrom(bArr);
            }
            bmVar.f395701d = kg1Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kg1 kg1Var = this.f395701d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "box_id", kg1Var, false);
            eVar.d(jSONObject, "last_buffer", this.f395702e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
