package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class w14 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f413068d;

    /* renamed from: e */
    public String f413069e;

    /* renamed from: f */
    public final LinkedList f413070f = new LinkedList();

    /* renamed from: g */
    public long f413071g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w14)) {
            return false;
        }
        w14 w14Var = (w14) fVar;
        return oy0.f.a(Integer.valueOf(this.f413068d), Integer.valueOf(w14Var.f413068d)) && oy0.f.a(this.f413069e, w14Var.f413069e) && oy0.f.a(this.f413070f, w14Var.f413070f) && oy0.f.a(Long.valueOf(this.f413071g), Long.valueOf(w14Var.f413071g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413070f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413068d);
            String str = this.f413069e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            aVar.h(4, this.f413071g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413068d) + 0;
            String str2 = this.f413069e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 8, linkedList) + gl5.a.h(4, this.f413071g);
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
        w14 w14Var = (w14) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w14Var.f413068d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            w14Var.f413069e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            w14Var.f413071g = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            he5 he5Var = new he5();
            if (bArr2 != null && bArr2.length > 0) {
                he5Var.parseFrom(bArr2);
            }
            w14Var.f413070f.add(he5Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f413068d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "businessId", numValueOf, false);
            eVar.d(jSONObject, "collectKey", this.f413069e, false);
            eVar.d(jSONObject, "itemDataList", this.f413070f, false);
            eVar.d(jSONObject, "collectStartTimeMs", Long.valueOf(this.f413071g), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
