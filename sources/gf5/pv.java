package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243474d;

    /* renamed from: e, reason: collision with root package name */
    public int f243475e;

    /* renamed from: g, reason: collision with root package name */
    public String f243477g;

    /* renamed from: h, reason: collision with root package name */
    public int f243478h;

    /* renamed from: i, reason: collision with root package name */
    public String f243479i;

    /* renamed from: m, reason: collision with root package name */
    public String f243480m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f243482o;

    /* renamed from: q, reason: collision with root package name */
    public String f243484q;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f243476f = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f243481n = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f243483p = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f243485r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f243486s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f243487t = new boolean[14];

    static {
        new pv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pv parseFrom(byte[] bArr) {
        return (pv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pv)) {
            return false;
        }
        pv pvVar = (pv) fVar;
        return oy0.f.a(Integer.valueOf(this.f243474d), Integer.valueOf(pvVar.f243474d)) && oy0.f.a(Integer.valueOf(this.f243475e), Integer.valueOf(pvVar.f243475e)) && oy0.f.a(this.f243476f, pvVar.f243476f) && oy0.f.a(this.f243477g, pvVar.f243477g) && oy0.f.a(Integer.valueOf(this.f243478h), Integer.valueOf(pvVar.f243478h)) && oy0.f.a(this.f243479i, pvVar.f243479i) && oy0.f.a(this.f243480m, pvVar.f243480m) && oy0.f.a(this.f243481n, pvVar.f243481n) && oy0.f.a(Boolean.valueOf(this.f243482o), Boolean.valueOf(pvVar.f243482o)) && oy0.f.a(this.f243483p, pvVar.f243483p) && oy0.f.a(this.f243484q, pvVar.f243484q) && oy0.f.a(this.f243485r, pvVar.f243485r) && oy0.f.a(this.f243486s, pvVar.f243486s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243486s;
        LinkedList linkedList2 = this.f243485r;
        LinkedList linkedList3 = this.f243483p;
        LinkedList linkedList4 = this.f243481n;
        LinkedList linkedList5 = this.f243476f;
        boolean[] zArr = this.f243487t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243474d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243475e);
            }
            aVar.g(3, 8, linkedList5);
            String str = this.f243477g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243478h);
            }
            String str2 = this.f243479i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            String str3 = this.f243480m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            aVar.g(8, 8, linkedList4);
            if (zArr[9]) {
                aVar.a(9, this.f243482o);
            }
            aVar.g(10, 8, linkedList3);
            String str4 = this.f243484q;
            if (str4 != null && zArr[11]) {
                aVar.j(11, str4);
            }
            aVar.g(12, 8, linkedList2);
            aVar.g(13, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f243474d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243475e);
            }
            int iG = iE + gl5.a.g(3, 8, linkedList5);
            String str5 = this.f243477g;
            if (str5 != null && zArr[4]) {
                iG += gl5.a.j(4, str5);
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f243478h);
            }
            String str6 = this.f243479i;
            if (str6 != null && zArr[6]) {
                iG += gl5.a.j(6, str6);
            }
            String str7 = this.f243480m;
            if (str7 != null && zArr[7]) {
                iG += gl5.a.j(7, str7);
            }
            int iG2 = iG + gl5.a.g(8, 8, linkedList4);
            if (zArr[9]) {
                iG2 += gl5.a.a(9, this.f243482o);
            }
            int iG3 = iG2 + gl5.a.g(10, 8, linkedList3);
            String str8 = this.f243484q;
            if (str8 != null && zArr[11]) {
                iG3 += gl5.a.j(11, str8);
            }
            return iG3 + gl5.a.g(12, 8, linkedList2) + gl5.a.g(13, 8, linkedList);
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
                this.f243474d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243475e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ov ovVar = new ov();
                    if (bArr != null && bArr.length > 0) {
                        ovVar.parseFrom(bArr);
                    }
                    linkedList5.add(ovVar);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f243477g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243478h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243479i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243480m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    yh yhVar = new yh();
                    if (bArr2 != null && bArr2.length > 0) {
                        yhVar.parseFrom(bArr2);
                    }
                    linkedList4.add(yhVar);
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f243482o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    yh yhVar2 = new yh();
                    if (bArr3 != null && bArr3.length > 0) {
                        yhVar2.parseFrom(bArr3);
                    }
                    linkedList3.add(yhVar2);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f243484q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    xh xhVar = new xh();
                    if (bArr4 != null && bArr4.length > 0) {
                        xhVar.parseFrom(bArr4);
                    }
                    linkedList2.add(xhVar);
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    xh xhVar2 = new xh();
                    if (bArr5 != null && bArr5.length > 0) {
                        xhVar2.parseFrom(bArr5);
                    }
                    linkedList.add(xhVar2);
                }
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
