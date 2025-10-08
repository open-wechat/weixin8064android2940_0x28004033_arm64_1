package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class x83 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f414092d;

    /* renamed from: e, reason: collision with root package name */
    public String f414093e;

    /* renamed from: f, reason: collision with root package name */
    public fl5.c f414094f;

    /* renamed from: g, reason: collision with root package name */
    public String f414095g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x83)) {
            return false;
        }
        x83 x83Var = (x83) fVar;
        return oy0.f.a(this.BaseResponse, x83Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f414092d), Integer.valueOf(x83Var.f414092d)) && oy0.f.a(this.f414093e, x83Var.f414093e) && oy0.f.a(this.f414094f, x83Var.f414094f) && oy0.f.a(this.f414095g, x83Var.f414095g);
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
            aVar.e(2, this.f414092d);
            String str = this.f414093e;
            if (str != null) {
                aVar.j(3, str);
            }
            fl5.c cVar = this.f414094f;
            if (cVar != null) {
                aVar.i(4, cVar.computeSize());
                this.f414094f.writeFields(aVar);
            }
            String str2 = this.f414095g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414092d);
            String str3 = this.f414093e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            fl5.c cVar2 = this.f414094f;
            if (cVar2 != null) {
                i17 += gl5.a.i(4, cVar2.computeSize());
            }
            String str4 = this.f414095g;
            return str4 != null ? i17 + gl5.a.j(5, str4) : i17;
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
        x83 x83Var = (x83) objArr[1];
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
                x83Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            x83Var.f414092d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            x83Var.f414093e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            x83Var.f414095g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            fl5.c cVar3 = new fl5.c();
            if (bArr2 != null && bArr2.length > 0) {
                cVar3.parseFrom(bArr2);
            }
            x83Var.f414094f = cVar3;
        }
        return 0;
    }
}
