package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hl extends yf5 {

    /* renamed from: d */
    public int f400861d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f400862e;

    /* renamed from: f */
    public f65 f400863f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hl)) {
            return false;
        }
        hl hlVar = (hl) fVar;
        return oy0.f.a(this.BaseResponse, hlVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400861d), Integer.valueOf(hlVar.f400861d)) && oy0.f.a(this.f400862e, hlVar.f400862e) && oy0.f.a(this.f400863f, hlVar.f400863f);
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
            aVar.e(2, this.f400861d);
            com.tencent.mm.protobuf.g gVar = this.f400862e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            f65 f65Var = this.f400863f;
            if (f65Var != null) {
                aVar.i(4, f65Var.computeSize());
                this.f400863f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400861d);
            com.tencent.mm.protobuf.g gVar2 = this.f400862e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            f65 f65Var2 = this.f400863f;
            return f65Var2 != null ? i17 + gl5.a.i(4, f65Var2.computeSize()) : i17;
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
        hl hlVar = (hl) objArr[1];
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
                hlVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            hlVar.f400861d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hlVar.f400862e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            f65 f65Var3 = new f65();
            if (bArr2 != null && bArr2.length > 0) {
                f65Var3.parseFrom(bArr2);
            }
            hlVar.f400863f = f65Var3;
        }
        return 0;
    }
}
