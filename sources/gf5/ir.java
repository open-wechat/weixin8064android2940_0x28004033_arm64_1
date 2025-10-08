package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ir extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241088d;

    /* renamed from: e, reason: collision with root package name */
    public String f241089e;

    /* renamed from: g, reason: collision with root package name */
    public String f241091g;

    /* renamed from: i, reason: collision with root package name */
    public String f241093i;

    /* renamed from: p, reason: collision with root package name */
    public int f241097p;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f241090f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f241092h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f241094m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f241095n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f241096o = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f241098q = new boolean[11];

    static {
        new ir();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ir parseFrom(byte[] bArr) {
        return (ir) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ir)) {
            return false;
        }
        ir irVar = (ir) fVar;
        return oy0.f.a(this.f241088d, irVar.f241088d) && oy0.f.a(this.f241089e, irVar.f241089e) && oy0.f.a(this.f241090f, irVar.f241090f) && oy0.f.a(this.f241091g, irVar.f241091g) && oy0.f.a(this.f241092h, irVar.f241092h) && oy0.f.a(this.f241093i, irVar.f241093i) && oy0.f.a(this.f241094m, irVar.f241094m) && oy0.f.a(this.f241095n, irVar.f241095n) && oy0.f.a(this.f241096o, irVar.f241096o) && oy0.f.a(Integer.valueOf(this.f241097p), Integer.valueOf(irVar.f241097p));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ir();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241096o;
        LinkedList linkedList2 = this.f241095n;
        LinkedList linkedList3 = this.f241094m;
        LinkedList linkedList4 = this.f241092h;
        LinkedList linkedList5 = this.f241090f;
        int iJ = 0;
        boolean[] zArr = this.f241098q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241088d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241089e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList5);
            String str3 = this.f241091g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            aVar.g(5, 1, linkedList4);
            String str4 = this.f241093i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            aVar.g(7, 1, linkedList3);
            aVar.g(8, 1, linkedList2);
            aVar.g(9, 1, linkedList);
            if (zArr[10]) {
                aVar.e(10, this.f241097p);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f241088d;
            if (str5 != null && zArr[1]) {
                iJ = gl5.a.j(1, str5) + 0;
            }
            String str6 = this.f241089e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            int iG = iJ + gl5.a.g(3, 1, linkedList5);
            String str7 = this.f241091g;
            if (str7 != null && zArr[4]) {
                iG += gl5.a.j(4, str7);
            }
            int iG2 = iG + gl5.a.g(5, 1, linkedList4);
            String str8 = this.f241093i;
            if (str8 != null && zArr[6]) {
                iG2 += gl5.a.j(6, str8);
            }
            int iG3 = iG2 + gl5.a.g(7, 1, linkedList3) + gl5.a.g(8, 1, linkedList2) + gl5.a.g(9, 1, linkedList);
            return zArr[10] ? iG3 + gl5.a.e(10, this.f241097p) : iG3;
        }
        if (i16 == 2) {
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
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
                this.f241088d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241089e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                linkedList5.add(aVar3.k(iIntValue));
                zArr[3] = true;
                return 0;
            case 4:
                this.f241091g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                linkedList4.add(aVar3.k(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                this.f241093i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                linkedList3.add(aVar3.k(iIntValue));
                zArr[7] = true;
                return 0;
            case 8:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[8] = true;
                return 0;
            case 9:
                linkedList.add(aVar3.k(iIntValue));
                zArr[9] = true;
                return 0;
            case 10:
                this.f241097p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }
}
