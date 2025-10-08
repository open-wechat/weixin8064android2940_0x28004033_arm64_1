package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class of extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243025d;

    /* renamed from: g, reason: collision with root package name */
    public String f243028g;

    /* renamed from: h, reason: collision with root package name */
    public int f243029h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f243030i;

    /* renamed from: m, reason: collision with root package name */
    public String f243031m;

    /* renamed from: n, reason: collision with root package name */
    public String f243032n;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243026e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f243027f = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f243033o = new boolean[9];

    static {
        new of();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public of parseFrom(byte[] bArr) {
        return (of) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof of)) {
            return false;
        }
        of ofVar = (of) fVar;
        return oy0.f.a(this.f243025d, ofVar.f243025d) && oy0.f.a(this.f243026e, ofVar.f243026e) && oy0.f.a(this.f243027f, ofVar.f243027f) && oy0.f.a(this.f243028g, ofVar.f243028g) && oy0.f.a(Integer.valueOf(this.f243029h), Integer.valueOf(ofVar.f243029h)) && oy0.f.a(Boolean.valueOf(this.f243030i), Boolean.valueOf(ofVar.f243030i)) && oy0.f.a(this.f243031m, ofVar.f243031m) && oy0.f.a(this.f243032n, ofVar.f243032n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new of();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243027f;
        LinkedList linkedList2 = this.f243026e;
        int iJ = 0;
        boolean[] zArr = this.f243033o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243025d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList2);
            aVar.g(3, 1, linkedList);
            String str2 = this.f243028g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243029h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f243030i);
            }
            String str3 = this.f243031m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f243032n;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f243025d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            int iG = iJ + gl5.a.g(2, 1, linkedList2) + gl5.a.g(3, 1, linkedList);
            String str6 = this.f243028g;
            if (str6 != null && zArr[4]) {
                iG += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f243029h);
            }
            if (zArr[6]) {
                iG += gl5.a.a(6, this.f243030i);
            }
            String str7 = this.f243031m;
            if (str7 != null && zArr[7]) {
                iG += gl5.a.j(7, str7);
            }
            String str8 = this.f243032n;
            return (str8 == null || !zArr[8]) ? iG : iG + gl5.a.j(8, str8);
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
                this.f243025d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[2] = true;
                return 0;
            case 3:
                linkedList.add(aVar3.k(iIntValue));
                zArr[3] = true;
                return 0;
            case 4:
                this.f243028g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243029h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243030i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243031m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243032n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
