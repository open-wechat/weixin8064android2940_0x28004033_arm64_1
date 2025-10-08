package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class lx3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f404492d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404493e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lx3)) {
            return false;
        }
        lx3 lx3Var = (lx3) fVar;
        return oy0.f.a(Long.valueOf(this.f404492d), Long.valueOf(lx3Var.f404492d)) && oy0.f.a(this.f404493e, lx3Var.f404493e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404493e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f404492d);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f404492d) + 0 + gl5.a.g(2, 8, linkedList);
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
        lx3 lx3Var = (lx3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lx3Var.f404492d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            yl ylVar = new yl();
            if (bArr2 != null && bArr2.length > 0) {
                ylVar.parseFrom(bArr2);
            }
            lx3Var.f404493e.add(ylVar);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f404492d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "live_id", lValueOf, false);
            eVar.d(jSONObject, "boxContextList", this.f404493e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
