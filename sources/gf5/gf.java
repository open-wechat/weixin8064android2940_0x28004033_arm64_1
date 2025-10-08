package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gf extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public boolean f240334f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f240335g;

    /* renamed from: h, reason: collision with root package name */
    public int f240336h;

    /* renamed from: i, reason: collision with root package name */
    public int f240337i;

    /* renamed from: m, reason: collision with root package name */
    public int f240338m;

    /* renamed from: n, reason: collision with root package name */
    public String f240339n;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f240332d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f240333e = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f240340o = new boolean[13];

    static {
        new gf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gf parseFrom(byte[] bArr) {
        return (gf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gf)) {
            return false;
        }
        gf gfVar = (gf) fVar;
        return oy0.f.a(this.f240332d, gfVar.f240332d) && oy0.f.a(this.f240333e, gfVar.f240333e) && oy0.f.a(Boolean.valueOf(this.f240334f), Boolean.valueOf(gfVar.f240334f)) && oy0.f.a(Boolean.valueOf(this.f240335g), Boolean.valueOf(gfVar.f240335g)) && oy0.f.a(Integer.valueOf(this.f240336h), Integer.valueOf(gfVar.f240336h)) && oy0.f.a(Integer.valueOf(this.f240337i), Integer.valueOf(gfVar.f240337i)) && oy0.f.a(Integer.valueOf(this.f240338m), Integer.valueOf(gfVar.f240338m)) && oy0.f.a(this.f240339n, gfVar.f240339n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240333e;
        LinkedList linkedList2 = this.f240332d;
        boolean[] zArr = this.f240340o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(5, 8, linkedList2);
            aVar.g(6, 8, linkedList);
            if (zArr[7]) {
                aVar.a(7, this.f240334f);
            }
            if (zArr[8]) {
                aVar.a(8, this.f240335g);
            }
            if (zArr[9]) {
                aVar.e(9, this.f240336h);
            }
            if (zArr[10]) {
                aVar.e(10, this.f240337i);
            }
            if (zArr[11]) {
                aVar.e(11, this.f240338m);
            }
            String str = this.f240339n;
            if (str != null && zArr[12]) {
                aVar.j(12, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(5, 8, linkedList2) + 0 + gl5.a.g(6, 8, linkedList);
            if (zArr[7]) {
                iG += gl5.a.a(7, this.f240334f);
            }
            if (zArr[8]) {
                iG += gl5.a.a(8, this.f240335g);
            }
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f240336h);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f240337i);
            }
            if (zArr[11]) {
                iG += gl5.a.e(11, this.f240338m);
            }
            String str2 = this.f240339n;
            return (str2 == null || !zArr[12]) ? iG : iG + gl5.a.j(12, str2);
        }
        if (i16 == 2) {
            linkedList2.clear();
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
        switch (iIntValue) {
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    Cif cif = new Cif();
                    if (bArr != null && bArr.length > 0) {
                        cif.parseFrom(bArr);
                    }
                    linkedList2.add(cif);
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    jf jfVar = new jf();
                    if (bArr2 != null && bArr2.length > 0) {
                        jfVar.parseFrom(bArr2);
                    }
                    linkedList.add(jfVar);
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f240334f = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240335g = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240336h = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240337i = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240338m = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240339n = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}
