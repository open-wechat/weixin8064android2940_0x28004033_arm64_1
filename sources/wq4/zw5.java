package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zw5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public fx4 f416444d;

    /* renamed from: e */
    public int f416445e;

    /* renamed from: f */
    public int f416446f;

    /* renamed from: g */
    public int f416447g;

    /* renamed from: h */
    public int f416448h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zw5)) {
            return false;
        }
        zw5 zw5Var = (zw5) fVar;
        return oy0.f.a(this.f416444d, zw5Var.f416444d) && oy0.f.a(Integer.valueOf(this.f416445e), Integer.valueOf(zw5Var.f416445e)) && oy0.f.a(Integer.valueOf(this.f416446f), Integer.valueOf(zw5Var.f416446f)) && oy0.f.a(Integer.valueOf(this.f416447g), Integer.valueOf(zw5Var.f416447g)) && oy0.f.a(Integer.valueOf(this.f416448h), Integer.valueOf(zw5Var.f416448h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fx4 fx4Var = this.f416444d;
            if (fx4Var != null) {
                aVar.i(1, fx4Var.computeSize());
                this.f416444d.writeFields(aVar);
            }
            aVar.e(2, this.f416445e);
            aVar.e(3, this.f416446f);
            aVar.e(4, this.f416447g);
            aVar.e(5, this.f416448h);
            return 0;
        }
        if (i16 == 1) {
            fx4 fx4Var2 = this.f416444d;
            return (fx4Var2 != null ? 0 + gl5.a.i(1, fx4Var2.computeSize()) : 0) + gl5.a.e(2, this.f416445e) + gl5.a.e(3, this.f416446f) + gl5.a.e(4, this.f416447g) + gl5.a.e(5, this.f416448h);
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
        zw5 zw5Var = (zw5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                fx4 fx4Var3 = new fx4();
                if (bArr != null && bArr.length > 0) {
                    fx4Var3.parseFrom(bArr);
                }
                zw5Var.f416444d = fx4Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            zw5Var.f416445e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zw5Var.f416446f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            zw5Var.f416447g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        zw5Var.f416448h = aVar3.g(iIntValue);
        return 0;
    }
}
