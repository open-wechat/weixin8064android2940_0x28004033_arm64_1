package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class u96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f411435d;

    /* renamed from: e */
    public hq2 f411436e;

    /* renamed from: f */
    public kr2 f411437f;

    /* renamed from: g */
    public lk2 f411438g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u96)) {
            return false;
        }
        u96 u96Var = (u96) fVar;
        return oy0.f.a(Integer.valueOf(this.f411435d), Integer.valueOf(u96Var.f411435d)) && oy0.f.a(this.f411436e, u96Var.f411436e) && oy0.f.a(this.f411437f, u96Var.f411437f) && oy0.f.a(this.f411438g, u96Var.f411438g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411435d);
            hq2 hq2Var = this.f411436e;
            if (hq2Var != null) {
                aVar.i(2, hq2Var.computeSize());
                this.f411436e.writeFields(aVar);
            }
            kr2 kr2Var = this.f411437f;
            if (kr2Var != null) {
                aVar.i(3, kr2Var.computeSize());
                this.f411437f.writeFields(aVar);
            }
            lk2 lk2Var = this.f411438g;
            if (lk2Var != null) {
                aVar.i(4, lk2Var.computeSize());
                this.f411438g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411435d) + 0;
            hq2 hq2Var2 = this.f411436e;
            if (hq2Var2 != null) {
                iE += gl5.a.i(2, hq2Var2.computeSize());
            }
            kr2 kr2Var2 = this.f411437f;
            if (kr2Var2 != null) {
                iE += gl5.a.i(3, kr2Var2.computeSize());
            }
            lk2 lk2Var2 = this.f411438g;
            return lk2Var2 != null ? iE + gl5.a.i(4, lk2Var2.computeSize()) : iE;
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
        u96 u96Var = (u96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u96Var.f411435d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                hq2 hq2Var3 = new hq2();
                if (bArr != null && bArr.length > 0) {
                    hq2Var3.parseFrom(bArr);
                }
                u96Var.f411436e = hq2Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                kr2 kr2Var3 = new kr2();
                if (bArr2 != null && bArr2.length > 0) {
                    kr2Var3.parseFrom(bArr2);
                }
                u96Var.f411437f = kr2Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            lk2 lk2Var3 = new lk2();
            if (bArr3 != null && bArr3.length > 0) {
                lk2Var3.parseFrom(bArr3);
            }
            u96Var.f411438g = lk2Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f411435d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "category", numValueOf, false);
            eVar.d(jSONObject, "tipsShowInfo", this.f411436e, false);
            eVar.d(jSONObject, "showInfo", this.f411437f, false);
            eVar.d(jSONObject, "ctrlInfo", this.f411438g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
