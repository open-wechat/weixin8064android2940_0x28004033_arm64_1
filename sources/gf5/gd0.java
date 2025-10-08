package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gd0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240315d;

    /* renamed from: e, reason: collision with root package name */
    public long f240316e;

    /* renamed from: f, reason: collision with root package name */
    public String f240317f;

    /* renamed from: g, reason: collision with root package name */
    public String f240318g;

    /* renamed from: h, reason: collision with root package name */
    public String f240319h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240320i;

    /* renamed from: n, reason: collision with root package name */
    public String f240322n;

    /* renamed from: o, reason: collision with root package name */
    public long f240323o;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f240321m = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f240324p = new boolean[10];

    static {
        new gd0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gd0 parseFrom(byte[] bArr) {
        return (gd0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gd0)) {
            return false;
        }
        gd0 gd0Var = (gd0) fVar;
        return oy0.f.a(this.f240315d, gd0Var.f240315d) && oy0.f.a(Long.valueOf(this.f240316e), Long.valueOf(gd0Var.f240316e)) && oy0.f.a(this.f240317f, gd0Var.f240317f) && oy0.f.a(this.f240318g, gd0Var.f240318g) && oy0.f.a(this.f240319h, gd0Var.f240319h) && oy0.f.a(this.f240320i, gd0Var.f240320i) && oy0.f.a(this.f240321m, gd0Var.f240321m) && oy0.f.a(this.f240322n, gd0Var.f240322n) && oy0.f.a(Long.valueOf(this.f240323o), Long.valueOf(gd0Var.f240323o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gd0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240321m;
        int iB = 0;
        boolean[] zArr = this.f240324p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240315d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f240316e);
            }
            String str2 = this.f240317f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f240318g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f240319h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f240320i;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            aVar.g(7, 8, linkedList);
            String str5 = this.f240322n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            if (zArr[9]) {
                aVar.h(9, this.f240323o);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f240315d;
            if (str6 != null && zArr[1]) {
                iB = 0 + gl5.a.j(1, str6);
            }
            if (zArr[2]) {
                iB += gl5.a.h(2, this.f240316e);
            }
            String str7 = this.f240317f;
            if (str7 != null && zArr[3]) {
                iB += gl5.a.j(3, str7);
            }
            String str8 = this.f240318g;
            if (str8 != null && zArr[4]) {
                iB += gl5.a.j(4, str8);
            }
            String str9 = this.f240319h;
            if (str9 != null && zArr[5]) {
                iB += gl5.a.j(5, str9);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240320i;
            if (gVar2 != null && zArr[6]) {
                iB += gl5.a.b(6, gVar2);
            }
            int iG = iB + gl5.a.g(7, 8, linkedList);
            String str10 = this.f240322n;
            if (str10 != null && zArr[8]) {
                iG += gl5.a.j(8, str10);
            }
            return zArr[9] ? iG + gl5.a.h(9, this.f240323o) : iG;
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
        switch (iIntValue) {
            case 1:
                this.f240315d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240316e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240317f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240318g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240319h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240320i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    hd0 hd0Var = new hd0();
                    if (bArr != null && bArr.length > 0) {
                        hd0Var.parseFrom(bArr);
                    }
                    linkedList.add(hd0Var);
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f240322n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240323o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
