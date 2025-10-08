package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240916d;

    /* renamed from: e, reason: collision with root package name */
    public int f240917e;

    /* renamed from: f, reason: collision with root package name */
    public String f240918f;

    /* renamed from: g, reason: collision with root package name */
    public long f240919g;

    /* renamed from: h, reason: collision with root package name */
    public String f240920h;

    /* renamed from: n, reason: collision with root package name */
    public String f240923n;

    /* renamed from: o, reason: collision with root package name */
    public String f240924o;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f240921i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f240922m = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f240925p = new boolean[10];

    static {
        new i80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i80 parseFrom(byte[] bArr) {
        return (i80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i80)) {
            return false;
        }
        i80 i80Var = (i80) fVar;
        return oy0.f.a(this.f240916d, i80Var.f240916d) && oy0.f.a(Integer.valueOf(this.f240917e), Integer.valueOf(i80Var.f240917e)) && oy0.f.a(this.f240918f, i80Var.f240918f) && oy0.f.a(Long.valueOf(this.f240919g), Long.valueOf(i80Var.f240919g)) && oy0.f.a(this.f240920h, i80Var.f240920h) && oy0.f.a(this.f240921i, i80Var.f240921i) && oy0.f.a(this.f240922m, i80Var.f240922m) && oy0.f.a(this.f240923n, i80Var.f240923n) && oy0.f.a(this.f240924o, i80Var.f240924o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240922m;
        LinkedList linkedList2 = this.f240921i;
        int iJ = 0;
        boolean[] zArr = this.f240925p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240916d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240917e);
            }
            String str2 = this.f240918f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.h(4, this.f240919g);
            }
            String str3 = this.f240920h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            aVar.g(6, 8, linkedList2);
            aVar.g(7, 8, linkedList);
            String str4 = this.f240923n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            String str5 = this.f240924o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f240916d;
            if (str6 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str6);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f240917e);
            }
            String str7 = this.f240918f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            if (zArr[4]) {
                iJ += gl5.a.h(4, this.f240919g);
            }
            String str8 = this.f240920h;
            if (str8 != null && zArr[5]) {
                iJ += gl5.a.j(5, str8);
            }
            int iG = iJ + gl5.a.g(6, 8, linkedList2) + gl5.a.g(7, 8, linkedList);
            String str9 = this.f240923n;
            if (str9 != null && zArr[8]) {
                iG += gl5.a.j(8, str9);
            }
            String str10 = this.f240924o;
            return (str10 == null || !zArr[9]) ? iG : iG + gl5.a.j(9, str10);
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
            case 1:
                this.f240916d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240917e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240918f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240919g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240920h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t90 t90Var = new t90();
                    if (bArr != null && bArr.length > 0) {
                        t90Var.parseFrom(bArr);
                    }
                    linkedList2.add(t90Var);
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    t90 t90Var2 = new t90();
                    if (bArr2 != null && bArr2.length > 0) {
                        t90Var2.parseFrom(bArr2);
                    }
                    linkedList.add(t90Var2);
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f240923n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240924o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
