package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public q1 f219324d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f219325e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) fVar;
        return oy0.f.a(this.f219324d, r1Var.f219324d) && oy0.f.a(this.f219325e, r1Var.f219325e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219325e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q1 q1Var = this.f219324d;
            if (q1Var != null) {
                aVar.i(1, q1Var.computeSize());
                this.f219324d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            q1 q1Var2 = this.f219324d;
            return (q1Var2 != null ? 0 + gl5.a.i(1, q1Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        r1 r1Var = (r1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                q1 q1Var3 = new q1();
                if (bArr2 != null && bArr2.length > 0) {
                    q1Var3.parseFrom(bArr2);
                }
                r1Var.f219324d = q1Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            o1 o1Var = new o1();
            if (bArr3 != null && bArr3.length > 0) {
                o1Var.parseFrom(bArr3);
            }
            r1Var.f219325e.add(o1Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            q1 q1Var = this.f219324d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "iconGroup", q1Var, false);
            eVar.d(jSONObject, "icons", this.f219325e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
