package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class s4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public rw3 f409577d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof s4) && oy0.f.a(this.f409577d, ((s4) fVar).f409577d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            rw3 rw3Var = this.f409577d;
            if (rw3Var != null) {
                aVar.i(1, rw3Var.computeSize());
                this.f409577d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            rw3 rw3Var2 = this.f409577d;
            if (rw3Var2 != null) {
                return 0 + gl5.a.i(1, rw3Var2.computeSize());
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
        s4 s4Var = (s4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            rw3 rw3Var3 = new rw3();
            if (bArr != null && bArr.length > 0) {
                rw3Var3.parseFrom(bArr);
            }
            s4Var.f409577d = rw3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "LinkedinContactItem", this.f409577d, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
