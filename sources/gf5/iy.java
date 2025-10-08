package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class iy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241125d;

    /* renamed from: e, reason: collision with root package name */
    public String f241126e;

    /* renamed from: f, reason: collision with root package name */
    public String f241127f;

    /* renamed from: g, reason: collision with root package name */
    public int f241128g;

    /* renamed from: h, reason: collision with root package name */
    public int f241129h;

    /* renamed from: i, reason: collision with root package name */
    public int f241130i;

    /* renamed from: n, reason: collision with root package name */
    public boolean f241132n;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f241131m = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f241133o = new boolean[9];

    static {
        new iy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public iy parseFrom(byte[] bArr) {
        return (iy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof iy)) {
            return false;
        }
        iy iyVar = (iy) fVar;
        return oy0.f.a(this.f241125d, iyVar.f241125d) && oy0.f.a(this.f241126e, iyVar.f241126e) && oy0.f.a(this.f241127f, iyVar.f241127f) && oy0.f.a(Integer.valueOf(this.f241128g), Integer.valueOf(iyVar.f241128g)) && oy0.f.a(Integer.valueOf(this.f241129h), Integer.valueOf(iyVar.f241129h)) && oy0.f.a(Integer.valueOf(this.f241130i), Integer.valueOf(iyVar.f241130i)) && oy0.f.a(this.f241131m, iyVar.f241131m) && oy0.f.a(Boolean.valueOf(this.f241132n), Boolean.valueOf(iyVar.f241132n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new iy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241131m;
        int iE = 0;
        boolean[] zArr = this.f241133o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241125d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241126e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f241127f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241128g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241129h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241130i);
            }
            aVar.g(7, 2, linkedList);
            if (zArr[8]) {
                aVar.a(8, this.f241132n);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f241125d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f241126e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f241127f;
            if (str6 != null && zArr[3]) {
                iE += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f241128g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f241129h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f241130i);
            }
            int iG = iE + gl5.a.g(7, 2, linkedList);
            return zArr[8] ? iG + gl5.a.a(8, this.f241132n) : iG;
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
                this.f241125d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241126e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241127f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241128g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241129h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241130i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[7] = true;
                return 0;
            case 8:
                this.f241132n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
