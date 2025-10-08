package e64;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f219301d;

    /* renamed from: e */
    public String f219302e;

    /* renamed from: f */
    public final LinkedList f219303f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f219304g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) fVar;
        return oy0.f.a(Long.valueOf(this.f219301d), Long.valueOf(p1Var.f219301d)) && oy0.f.a(this.f219302e, p1Var.f219302e) && oy0.f.a(this.f219303f, p1Var.f219303f) && oy0.f.a(this.f219304g, p1Var.f219304g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219304g;
        LinkedList linkedList2 = this.f219303f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f219301d);
            String str = this.f219302e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f219301d) + 0;
            String str2 = this.f219302e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            return iH + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        p1 p1Var = (p1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            p1Var.f219301d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            p1Var.f219302e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                q1 q1Var = new q1();
                if (bArr2 != null && bArr2.length > 0) {
                    q1Var.parseFrom(bArr2);
                }
                p1Var.f219303f.add(q1Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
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
            p1Var.f219304g.add(o1Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f219301d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "key", lValueOf, false);
            eVar.d(jSONObject, "configId", this.f219302e, false);
            eVar.d(jSONObject, "iconGroups", this.f219303f, false);
            eVar.d(jSONObject, "icons", this.f219304g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
