package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zs3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public z40 f416359d;

    /* renamed from: f, reason: collision with root package name */
    public String f416361f;

    /* renamed from: e, reason: collision with root package name */
    public int f416360e = 0;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f416362g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zs3)) {
            return false;
        }
        zs3 zs3Var = (zs3) fVar;
        return oy0.f.a(this.f416359d, zs3Var.f416359d) && oy0.f.a(Integer.valueOf(this.f416360e), Integer.valueOf(zs3Var.f416360e)) && oy0.f.a(this.f416361f, zs3Var.f416361f) && oy0.f.a(this.f416362g, zs3Var.f416362g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416362g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            z40 z40Var = this.f416359d;
            if (z40Var != null) {
                aVar.i(1, z40Var.computeSize());
                this.f416359d.writeFields(aVar);
            }
            aVar.e(2, this.f416360e);
            String str = this.f416361f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            z40 z40Var2 = this.f416359d;
            int i17 = (z40Var2 != null ? 0 + gl5.a.i(1, z40Var2.computeSize()) : 0) + gl5.a.e(2, this.f416360e);
            String str2 = this.f416361f;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        zs3 zs3Var = (zs3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                z40 z40Var3 = new z40();
                if (bArr2 != null && bArr2.length > 0) {
                    z40Var3.parseFrom(bArr2);
                }
                zs3Var.f416359d = z40Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            zs3Var.f416360e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zs3Var.f416361f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            vt3 vt3Var = new vt3();
            if (bArr3 != null && bArr3.length > 0) {
                vt3Var.parseFrom(bArr3);
            }
            zs3Var.f416362g.add(vt3Var);
        }
        return 0;
    }
}
