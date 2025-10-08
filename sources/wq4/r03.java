package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class r03 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f408609d;

    /* renamed from: e, reason: collision with root package name */
    public String f408610e;

    /* renamed from: f, reason: collision with root package name */
    public no3 f408611f;

    /* renamed from: g, reason: collision with root package name */
    public oo3 f408612g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r03)) {
            return false;
        }
        r03 r03Var = (r03) fVar;
        return oy0.f.a(this.BaseResponse, r03Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408609d), Integer.valueOf(r03Var.f408609d)) && oy0.f.a(this.f408610e, r03Var.f408610e) && oy0.f.a(this.f408611f, r03Var.f408611f) && oy0.f.a(this.f408612g, r03Var.f408612g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f408609d);
            String str = this.f408610e;
            if (str != null) {
                aVar.j(3, str);
            }
            no3 no3Var = this.f408611f;
            if (no3Var != null) {
                aVar.i(4, no3Var.computeSize());
                this.f408611f.writeFields(aVar);
            }
            oo3 oo3Var = this.f408612g;
            if (oo3Var != null) {
                aVar.i(5, oo3Var.computeSize());
                this.f408612g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408609d);
            String str2 = this.f408610e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            no3 no3Var2 = this.f408611f;
            if (no3Var2 != null) {
                i17 += gl5.a.i(4, no3Var2.computeSize());
            }
            oo3 oo3Var2 = this.f408612g;
            return oo3Var2 != null ? i17 + gl5.a.i(5, oo3Var2.computeSize()) : i17;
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
        r03 r03Var = (r03) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                r03Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            r03Var.f408609d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            r03Var.f408610e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                no3 no3Var3 = new no3();
                if (bArr2 != null && bArr2.length > 0) {
                    no3Var3.parseFrom(bArr2);
                }
                r03Var.f408611f = no3Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            oo3 oo3Var3 = new oo3();
            if (bArr3 != null && bArr3.length > 0) {
                oo3Var3.parseFrom(bArr3);
            }
            r03Var.f408612g = oo3Var3;
        }
        return 0;
    }
}
