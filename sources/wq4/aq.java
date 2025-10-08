package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class aq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394993d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f394994e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aq)) {
            return false;
        }
        aq aqVar = (aq) fVar;
        return oy0.f.a(Integer.valueOf(this.f394993d), Integer.valueOf(aqVar.f394993d)) && oy0.f.a(this.f394994e, aqVar.f394994e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394993d);
            aVar.k(2, 2, this.f394994e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f394993d) + 0 + gl5.a.k(2, 2, this.f394994e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394994e.clear();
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
        aq aqVar = (aq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aqVar.f394993d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        byte[] bArr2 = aVar3.d(iIntValue).f181696a;
        jl5.a aVar4 = new jl5.a(bArr2, 0, bArr2.length);
        LinkedList linkedList = new LinkedList();
        while (aVar4.f280927c < aVar4.f280926b) {
            linkedList.add(Integer.valueOf(aVar4.f()));
        }
        aqVar.f394994e = linkedList;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f394993d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "PortCount", numValueOf, false);
            eVar.d(jSONObject, "PortList", this.f394994e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
