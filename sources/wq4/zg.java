package wq4;

/* loaded from: classes3.dex */
public class zg extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f415997d;

    /* renamed from: e */
    public int f415998e;

    /* renamed from: f */
    public String f415999f;

    /* renamed from: g */
    public int f416000g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zg)) {
            return false;
        }
        zg zgVar = (zg) fVar;
        return oy0.f.a(Integer.valueOf(this.f415997d), Integer.valueOf(zgVar.f415997d)) && oy0.f.a(Integer.valueOf(this.f415998e), Integer.valueOf(zgVar.f415998e)) && oy0.f.a(this.f415999f, zgVar.f415999f) && oy0.f.a(Integer.valueOf(this.f416000g), Integer.valueOf(zgVar.f416000g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415997d);
            aVar.e(2, this.f415998e);
            String str = this.f415999f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f416000g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415997d) + 0 + gl5.a.e(2, this.f415998e);
            String str2 = this.f415999f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.e(4, this.f416000g);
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
        zg zgVar = (zg) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zgVar.f415997d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            zgVar.f415998e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zgVar.f415999f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        zgVar.f416000g = aVar3.g(iIntValue);
        return 0;
    }
}
