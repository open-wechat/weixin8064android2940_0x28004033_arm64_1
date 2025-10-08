package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class fk6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399138d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f399139e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fk6)) {
            return false;
        }
        fk6 fk6Var = (fk6) fVar;
        return oy0.f.a(Integer.valueOf(this.f399138d), Integer.valueOf(fk6Var.f399138d)) && oy0.f.a(this.f399139e, fk6Var.f399139e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399138d);
            aVar.g(2, 8, this.f399139e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f399138d) + 0 + gl5.a.g(2, 8, this.f399139e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f399139e.clear();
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
        fk6 fk6Var = (fk6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            fk6Var.f399138d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ek6 ek6Var = new ek6();
            if (bArr2 != null && bArr2.length > 0) {
                ek6Var.parseFrom(bArr2);
            }
            fk6Var.f399139e.add(ek6Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f399138d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Count", numValueOf, false);
            eVar.d(jSONObject, "List", this.f399139e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
