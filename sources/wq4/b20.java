package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class b20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f395256d;

    /* renamed from: e */
    public nh5 f395257e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b20)) {
            return false;
        }
        b20 b20Var = (b20) fVar;
        return oy0.f.a(Integer.valueOf(this.f395256d), Integer.valueOf(b20Var.f395256d)) && oy0.f.a(this.f395257e, b20Var.f395257e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395256d);
            nh5 nh5Var = this.f395257e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f395257e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395256d) + 0;
            nh5 nh5Var2 = this.f395257e;
            return nh5Var2 != null ? iE + gl5.a.i(2, nh5Var2.computeSize()) : iE;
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
        b20 b20Var = (b20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b20Var.f395256d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            b20Var.f395257e = nh5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f395256d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "CmdId", numValueOf, false);
            eVar.d(jSONObject, "CmdBuf", this.f395257e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
