package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class r10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f408637d;

    /* renamed from: e */
    public nh5 f408638e;

    /* renamed from: f */
    public int f408639f;

    /* renamed from: g */
    public nh5 f408640g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r10)) {
            return false;
        }
        r10 r10Var = (r10) fVar;
        return oy0.f.a(Integer.valueOf(this.f408637d), Integer.valueOf(r10Var.f408637d)) && oy0.f.a(this.f408638e, r10Var.f408638e) && oy0.f.a(Integer.valueOf(this.f408639f), Integer.valueOf(r10Var.f408639f)) && oy0.f.a(this.f408640g, r10Var.f408640g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408637d);
            nh5 nh5Var = this.f408638e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f408638e.writeFields(aVar);
            }
            aVar.e(3, this.f408639f);
            nh5 nh5Var2 = this.f408640g;
            if (nh5Var2 != null) {
                aVar.i(4, nh5Var2.computeSize());
                this.f408640g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408637d) + 0;
            nh5 nh5Var3 = this.f408638e;
            if (nh5Var3 != null) {
                iE += gl5.a.i(2, nh5Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(3, this.f408639f);
            nh5 nh5Var4 = this.f408640g;
            return nh5Var4 != null ? iE2 + gl5.a.i(4, nh5Var4.computeSize()) : iE2;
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
        r10 r10Var = (r10) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r10Var.f408637d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                nh5 nh5Var5 = new nh5();
                if (bArr != null && bArr.length > 0) {
                    nh5Var5.b(bArr);
                }
                r10Var.f408638e = nh5Var5;
            }
            return 0;
        }
        if (iIntValue == 3) {
            r10Var.f408639f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            nh5 nh5Var6 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var6.b(bArr2);
            }
            r10Var.f408640g = nh5Var6;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f408637d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "OperationType", numValueOf, false);
            eVar.d(jSONObject, "OperationInfo", this.f408638e, false);
            eVar.d(jSONObject, "OperationContentLength", Integer.valueOf(this.f408639f), false);
            eVar.d(jSONObject, "ExtOperationInfo", this.f408640g, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
