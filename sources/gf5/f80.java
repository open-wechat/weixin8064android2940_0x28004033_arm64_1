package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239878d;

    /* renamed from: f, reason: collision with root package name */
    public int f239880f;

    /* renamed from: g, reason: collision with root package name */
    public String f239881g;

    /* renamed from: h, reason: collision with root package name */
    public String f239882h;

    /* renamed from: i, reason: collision with root package name */
    public int f239883i;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239879e = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f239884m = new boolean[7];

    static {
        new f80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f80 parseFrom(byte[] bArr) {
        return (f80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f80)) {
            return false;
        }
        f80 f80Var = (f80) fVar;
        return oy0.f.a(this.f239878d, f80Var.f239878d) && oy0.f.a(this.f239879e, f80Var.f239879e) && oy0.f.a(Integer.valueOf(this.f239880f), Integer.valueOf(f80Var.f239880f)) && oy0.f.a(this.f239881g, f80Var.f239881g) && oy0.f.a(this.f239882h, f80Var.f239882h) && oy0.f.a(Integer.valueOf(this.f239883i), Integer.valueOf(f80Var.f239883i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239879e;
        int iJ = 0;
        boolean[] zArr = this.f239884m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239878d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.e(3, this.f239880f);
            }
            String str2 = this.f239881g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f239882h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239883i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f239878d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f239880f);
            }
            String str5 = this.f239881g;
            if (str5 != null && zArr[4]) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f239882h;
            if (str6 != null && zArr[5]) {
                iG += gl5.a.j(5, str6);
            }
            return zArr[6] ? iG + gl5.a.e(6, this.f239883i) : iG;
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
                this.f239878d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c90 c90Var = new c90();
                    if (bArr != null && bArr.length > 0) {
                        c90Var.parseFrom(bArr);
                    }
                    linkedList.add(c90Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f239880f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239881g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239882h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239883i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
