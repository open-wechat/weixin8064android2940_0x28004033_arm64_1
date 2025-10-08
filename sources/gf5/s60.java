package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f244180d;

    /* renamed from: f */
    public x5 f244182f;

    /* renamed from: e */
    public final LinkedList f244181e = new LinkedList();

    /* renamed from: g */
    public final boolean[] f244183g = new boolean[4];

    static {
        new s60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public s60 parseFrom(byte[] bArr) {
        return (s60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s60)) {
            return false;
        }
        s60 s60Var = (s60) fVar;
        return oy0.f.a(this.f244180d, s60Var.f244180d) && oy0.f.a(this.f244181e, s60Var.f244181e) && oy0.f.a(this.f244182f, s60Var.f244182f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244181e;
        boolean[] zArr = this.f244183g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244180d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            x5 x5Var = this.f244182f;
            if (x5Var != null && zArr[3]) {
                aVar.i(3, x5Var.computeSize());
                this.f244182f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f244180d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            x5 x5Var2 = this.f244182f;
            return (x5Var2 == null || !zArr[3]) ? iG : iG + gl5.a.i(3, x5Var2.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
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
            this.f244180d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                r60 r60Var = new r60();
                if (bArr != null && bArr.length > 0) {
                    r60Var.parseFrom(bArr);
                }
                linkedList.add(r60Var);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            x5 x5Var3 = new x5();
            if (bArr2 != null && bArr2.length > 0) {
                x5Var3.parseFrom(bArr2);
            }
            this.f244182f = x5Var3;
        }
        zArr[3] = true;
        return 0;
    }
}
