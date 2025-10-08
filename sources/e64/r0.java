package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f219322d;

    /* renamed from: e, reason: collision with root package name */
    public w f219323e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) fVar;
        return oy0.f.a(Integer.valueOf(this.f219322d), Integer.valueOf(r0Var.f219322d)) && oy0.f.a(this.f219323e, r0Var.f219323e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f219322d);
            w wVar = this.f219323e;
            if (wVar != null) {
                aVar.i(2, wVar.computeSize());
                this.f219323e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f219322d) + 0;
            w wVar2 = this.f219323e;
            return wVar2 != null ? iE + gl5.a.i(2, wVar2.computeSize()) : iE;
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
        r0 r0Var = (r0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r0Var.f219322d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            w wVar3 = new w();
            if (bArr != null && bArr.length > 0) {
                wVar3.parseFrom(bArr);
            }
            r0Var.f219323e = wVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f219322d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "action", numValueOf, false);
            eVar.d(jSONObject, "resSetTextStatus", this.f219323e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
