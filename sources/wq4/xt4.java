package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class xt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414633d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f414634e;

    /* renamed from: f, reason: collision with root package name */
    public int f414635f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xt4)) {
            return false;
        }
        xt4 xt4Var = (xt4) fVar;
        return oy0.f.a(Integer.valueOf(this.f414633d), Integer.valueOf(xt4Var.f414633d)) && oy0.f.a(this.f414634e, xt4Var.f414634e) && oy0.f.a(Integer.valueOf(this.f414635f), Integer.valueOf(xt4Var.f414635f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414633d);
            nh5 nh5Var = this.f414634e;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f414634e.writeFields(aVar);
            }
            aVar.e(3, this.f414635f);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414633d) + 0;
            nh5 nh5Var2 = this.f414634e;
            if (nh5Var2 != null) {
                iE += gl5.a.i(2, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(3, this.f414635f);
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
        xt4 xt4Var = (xt4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xt4Var.f414633d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            xt4Var.f414635f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            nh5 nh5Var3 = new nh5();
            if (bArr != null && bArr.length > 0) {
                nh5Var3.b(bArr);
            }
            xt4Var.f414634e = nh5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f414633d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "PatternVersion", numValueOf, false);
            eVar.d(jSONObject, "Sign", this.f414634e, false);
            eVar.d(jSONObject, "LockStatus", Integer.valueOf(this.f414635f), false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
