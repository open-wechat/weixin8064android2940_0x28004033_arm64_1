package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kd extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f403044d;

    /* renamed from: e */
    public oh5 f403045e;

    static {
        new kd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public kd parseFrom(byte[] bArr) {
        return (kd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kd)) {
            return false;
        }
        kd kdVar = (kd) fVar;
        return oy0.f.a(Integer.valueOf(this.f403044d), Integer.valueOf(kdVar.f403044d)) && oy0.f.a(this.f403045e, kdVar.f403045e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403044d);
            oh5 oh5Var = this.f403045e;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f403045e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403044d) + 0;
            oh5 oh5Var2 = this.f403045e;
            return oh5Var2 != null ? iE + gl5.a.i(2, oh5Var2.computeSize()) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f403044d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var3 = new oh5();
            if (bArr != null && bArr.length > 0) {
                oh5Var3.b(bArr);
            }
            this.f403045e = oh5Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f403044d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Ret", numValueOf, false);
            eVar.d(jSONObject, "ErrMsg", this.f403045e, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
