package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bz4 extends df5 {

    /* renamed from: d */
    public e66 f396001d;

    /* renamed from: e */
    public boolean f396002e;

    /* renamed from: f */
    public int f396003f;

    /* renamed from: g */
    public int f396004g;

    /* renamed from: h */
    public String f396005h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bz4)) {
            return false;
        }
        bz4 bz4Var = (bz4) fVar;
        return oy0.f.a(this.BaseRequest, bz4Var.BaseRequest) && oy0.f.a(this.f396001d, bz4Var.f396001d) && oy0.f.a(Boolean.valueOf(this.f396002e), Boolean.valueOf(bz4Var.f396002e)) && oy0.f.a(Integer.valueOf(this.f396003f), Integer.valueOf(bz4Var.f396003f)) && oy0.f.a(Integer.valueOf(this.f396004g), Integer.valueOf(bz4Var.f396004g)) && oy0.f.a(this.f396005h, bz4Var.f396005h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            e66 e66Var = this.f396001d;
            if (e66Var != null) {
                aVar.i(2, e66Var.computeSize());
                this.f396001d.writeFields(aVar);
            }
            aVar.a(3, this.f396002e);
            aVar.e(4, this.f396003f);
            aVar.e(5, this.f396004g);
            String str = this.f396005h;
            if (str != null) {
                aVar.j(6, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            e66 e66Var2 = this.f396001d;
            if (e66Var2 != null) {
                i17 += gl5.a.i(2, e66Var2.computeSize());
            }
            int iA = i17 + gl5.a.a(3, this.f396002e) + gl5.a.e(4, this.f396003f) + gl5.a.e(5, this.f396004g);
            String str2 = this.f396005h;
            return str2 != null ? iA + gl5.a.j(6, str2) : iA;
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
        bz4 bz4Var = (bz4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    bz4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    e66 e66Var3 = new e66();
                    if (bArr2 != null && bArr2.length > 0) {
                        e66Var3.parseFrom(bArr2);
                    }
                    bz4Var.f396001d = e66Var3;
                }
                return 0;
            case 3:
                bz4Var.f396002e = aVar3.c(iIntValue);
                return 0;
            case 4:
                bz4Var.f396003f = aVar3.g(iIntValue);
                return 0;
            case 5:
                bz4Var.f396004g = aVar3.g(iIntValue);
                return 0;
            case 6:
                bz4Var.f396005h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
