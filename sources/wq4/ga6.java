package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class ga6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public u96 f399750d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof ga6) && oy0.f.a(this.f399750d, ((ga6) fVar).f399750d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u96 u96Var = this.f399750d;
            if (u96Var != null) {
                aVar.i(1, u96Var.computeSize());
                this.f399750d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            u96 u96Var2 = this.f399750d;
            if (u96Var2 != null) {
                return 0 + gl5.a.i(1, u96Var2.computeSize());
            }
            return 0;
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
        ga6 ga6Var = (ga6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            u96 u96Var3 = new u96();
            if (bArr != null && bArr.length > 0) {
                u96Var3.parseFrom(bArr);
            }
            ga6Var.f399750d = u96Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "contentRedDotModel", this.f399750d, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
