package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hx extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f240801d;

    /* renamed from: f */
    public boolean f240803f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f240804g;

    /* renamed from: h */
    public int f240805h;

    /* renamed from: i */
    public int f240806i;

    /* renamed from: m */
    public boolean f240807m;

    /* renamed from: e */
    public final LinkedList f240802e = new LinkedList();

    /* renamed from: n */
    public final boolean[] f240808n = new boolean[8];

    static {
        new hx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public hx parseFrom(byte[] bArr) {
        return (hx) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hx)) {
            return false;
        }
        hx hxVar = (hx) fVar;
        return oy0.f.a(this.f240801d, hxVar.f240801d) && oy0.f.a(this.f240802e, hxVar.f240802e) && oy0.f.a(Boolean.valueOf(this.f240803f), Boolean.valueOf(hxVar.f240803f)) && oy0.f.a(this.f240804g, hxVar.f240804g) && oy0.f.a(Integer.valueOf(this.f240805h), Integer.valueOf(hxVar.f240805h)) && oy0.f.a(Integer.valueOf(this.f240806i), Integer.valueOf(hxVar.f240806i)) && oy0.f.a(Boolean.valueOf(this.f240807m), Boolean.valueOf(hxVar.f240807m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240802e;
        int iJ = 0;
        boolean[] zArr = this.f240808n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240801d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.a(3, this.f240803f);
            }
            com.tencent.mm.protobuf.g gVar = this.f240804g;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240805h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240806i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f240807m);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240801d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            if (zArr[3]) {
                iG += gl5.a.a(3, this.f240803f);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240804g;
            if (gVar2 != null && zArr[4]) {
                iG += gl5.a.b(4, gVar2);
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f240805h);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f240806i);
            }
            return zArr[7] ? iG + gl5.a.a(7, this.f240807m) : iG;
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
                this.f240801d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jx jxVar = new jx();
                    if (bArr != null && bArr.length > 0) {
                        jxVar.parseFrom(bArr);
                    }
                    linkedList.add(jxVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f240803f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240804g = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240805h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240806i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240807m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
