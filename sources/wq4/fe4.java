package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class fe4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public fk6 f399007d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof fe4) && oy0.f.a(this.f399007d, ((fe4) fVar).f399007d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fk6 fk6Var = this.f399007d;
            if (fk6Var != null) {
                aVar.i(1, fk6Var.computeSize());
                this.f399007d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            fk6 fk6Var2 = this.f399007d;
            if (fk6Var2 != null) {
                return 0 + gl5.a.i(1, fk6Var2.computeSize());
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
        fe4 fe4Var = (fe4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            fk6 fk6Var3 = new fk6();
            if (bArr != null && bArr.length > 0) {
                fk6Var3.parseFrom(bArr);
            }
            fe4Var.f399007d = fk6Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "VerifyContentList", this.f399007d, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
