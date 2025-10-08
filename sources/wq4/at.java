package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class at extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f395097d;

    /* renamed from: e */
    public long f395098e;

    /* renamed from: f */
    public final LinkedList f395099f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof at)) {
            return false;
        }
        at atVar = (at) fVar;
        return oy0.f.a(Long.valueOf(this.f395097d), Long.valueOf(atVar.f395097d)) && oy0.f.a(Long.valueOf(this.f395098e), Long.valueOf(atVar.f395098e)) && oy0.f.a(this.f395099f, atVar.f395099f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395099f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f395097d);
            aVar.h(2, this.f395098e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f395097d) + 0 + gl5.a.h(2, this.f395098e) + gl5.a.g(3, 8, linkedList);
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
        at atVar = (at) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            atVar.f395097d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            atVar.f395098e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            wq3 wq3Var = new wq3();
            if (bArr2 != null && bArr2.length > 0) {
                wq3Var.parseFrom(bArr2);
            }
            atVar.f395099f.add(wq3Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long lValueOf = Long.valueOf(this.f395097d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "item_confs_version", lValueOf, false);
            eVar.d(jSONObject, "last_get_time", Long.valueOf(this.f395098e), false);
            eVar.d(jSONObject, "item_confs", this.f395099f, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
