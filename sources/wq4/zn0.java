package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zn0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f416236d;

    /* renamed from: e */
    public long f416237e;

    /* renamed from: f */
    public int f416238f;

    /* renamed from: g */
    public String f416239g;

    /* renamed from: h */
    public final LinkedList f416240h = new LinkedList();

    /* renamed from: i */
    public px2 f416241i;

    /* renamed from: m */
    public int f416242m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zn0)) {
            return false;
        }
        zn0 zn0Var = (zn0) fVar;
        return oy0.f.a(this.f416236d, zn0Var.f416236d) && oy0.f.a(Long.valueOf(this.f416237e), Long.valueOf(zn0Var.f416237e)) && oy0.f.a(Integer.valueOf(this.f416238f), Integer.valueOf(zn0Var.f416238f)) && oy0.f.a(this.f416239g, zn0Var.f416239g) && oy0.f.a(this.f416240h, zn0Var.f416240h) && oy0.f.a(this.f416241i, zn0Var.f416241i) && oy0.f.a(Integer.valueOf(this.f416242m), Integer.valueOf(zn0Var.f416242m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416240h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416236d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f416237e);
            aVar.e(3, this.f416238f);
            String str2 = this.f416239g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList);
            px2 px2Var = this.f416241i;
            if (px2Var != null) {
                aVar.i(6, px2Var.computeSize());
                this.f416241i.writeFields(aVar);
            }
            aVar.e(7, this.f416242m);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f416236d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f416237e) + gl5.a.e(3, this.f416238f);
            String str4 = this.f416239g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            int iG = iJ + gl5.a.g(5, 8, linkedList);
            px2 px2Var2 = this.f416241i;
            if (px2Var2 != null) {
                iG += gl5.a.i(6, px2Var2.computeSize());
            }
            return iG + gl5.a.e(7, this.f416242m);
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
        zn0 zn0Var = (zn0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zn0Var.f416236d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zn0Var.f416237e = aVar3.i(iIntValue);
                return 0;
            case 3:
                zn0Var.f416238f = aVar3.g(iIntValue);
                return 0;
            case 4:
                zn0Var.f416239g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    xn0 xn0Var = new xn0();
                    if (bArr2 != null && bArr2.length > 0) {
                        xn0Var.parseFrom(bArr2);
                    }
                    zn0Var.f416240h.add(xn0Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    px2 px2Var3 = new px2();
                    if (bArr3 != null && bArr3.length > 0) {
                        px2Var3.parseFrom(bArr3);
                    }
                    zn0Var.f416241i = px2Var3;
                }
                return 0;
            case 7:
                zn0Var.f416242m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
