package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class cm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public kg1 f396552d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f396553e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cm)) {
            return false;
        }
        cm cmVar = (cm) fVar;
        return oy0.f.a(this.f396552d, cmVar.f396552d) && oy0.f.a(Boolean.valueOf(this.f396553e), Boolean.valueOf(cmVar.f396553e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kg1 kg1Var = this.f396552d;
            if (kg1Var != null) {
                aVar.i(1, kg1Var.computeSize());
                this.f396552d.writeFields(aVar);
            }
            aVar.a(2, this.f396553e);
            return 0;
        }
        if (i16 == 1) {
            kg1 kg1Var2 = this.f396552d;
            return (kg1Var2 != null ? 0 + gl5.a.i(1, kg1Var2.computeSize()) : 0) + gl5.a.a(2, this.f396553e);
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
        cm cmVar = (cm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            cmVar.f396553e = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            kg1 kg1Var3 = new kg1();
            if (bArr != null && bArr.length > 0) {
                kg1Var3.parseFrom(bArr);
            }
            cmVar.f396552d = kg1Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kg1 kg1Var = this.f396552d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "box_id", kg1Var, false);
            eVar.d(jSONObject, "has_unread_msg", Boolean.valueOf(this.f396553e), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
