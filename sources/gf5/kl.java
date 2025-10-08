package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kl extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241694d;

    /* renamed from: e, reason: collision with root package name */
    public String f241695e;

    /* renamed from: f, reason: collision with root package name */
    public double f241696f;

    /* renamed from: g, reason: collision with root package name */
    public int f241697g;

    /* renamed from: m, reason: collision with root package name */
    public double f241700m;

    /* renamed from: p, reason: collision with root package name */
    public int f241703p;

    /* renamed from: q, reason: collision with root package name */
    public int f241704q;

    /* renamed from: r, reason: collision with root package name */
    public int f241705r;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f241698h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f241699i = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f241701n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f241702o = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final boolean[] f241706s = new boolean[14];

    static {
        new kl();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kl parseFrom(byte[] bArr) {
        return (kl) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kl)) {
            return false;
        }
        kl klVar = (kl) fVar;
        return oy0.f.a(this.f241694d, klVar.f241694d) && oy0.f.a(this.f241695e, klVar.f241695e) && oy0.f.a(Double.valueOf(this.f241696f), Double.valueOf(klVar.f241696f)) && oy0.f.a(Integer.valueOf(this.f241697g), Integer.valueOf(klVar.f241697g)) && oy0.f.a(this.f241698h, klVar.f241698h) && oy0.f.a(this.f241699i, klVar.f241699i) && oy0.f.a(Double.valueOf(this.f241700m), Double.valueOf(klVar.f241700m)) && oy0.f.a(this.f241701n, klVar.f241701n) && oy0.f.a(this.f241702o, klVar.f241702o) && oy0.f.a(Integer.valueOf(this.f241703p), Integer.valueOf(klVar.f241703p)) && oy0.f.a(Integer.valueOf(this.f241704q), Integer.valueOf(klVar.f241704q)) && oy0.f.a(Integer.valueOf(this.f241705r), Integer.valueOf(klVar.f241705r));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kl();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241702o;
        LinkedList linkedList2 = this.f241701n;
        LinkedList linkedList3 = this.f241699i;
        LinkedList linkedList4 = this.f241698h;
        int iE = 0;
        boolean[] zArr = this.f241706s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241694d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241695e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[4]) {
                aVar.c(4, this.f241696f);
            }
            if (zArr[5]) {
                aVar.e(5, this.f241697g);
            }
            aVar.g(6, 1, linkedList4);
            aVar.g(7, 8, linkedList3);
            if (zArr[8]) {
                aVar.c(8, this.f241700m);
            }
            aVar.g(9, 8, linkedList2);
            aVar.g(10, 8, linkedList);
            if (zArr[11]) {
                aVar.e(11, this.f241703p);
            }
            if (zArr[12]) {
                aVar.e(12, this.f241704q);
            }
            if (zArr[13]) {
                aVar.e(13, this.f241705r);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f241694d;
            if (str3 != null && zArr[1]) {
                iE = gl5.a.j(1, str3) + 0;
            }
            String str4 = this.f241695e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            if (zArr[4]) {
                iE += gl5.a.c(4, this.f241696f);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f241697g);
            }
            int iG = iE + gl5.a.g(6, 1, linkedList4) + gl5.a.g(7, 8, linkedList3);
            if (zArr[8]) {
                iG += gl5.a.c(8, this.f241700m);
            }
            int iG2 = iG + gl5.a.g(9, 8, linkedList2) + gl5.a.g(10, 8, linkedList);
            if (zArr[11]) {
                iG2 += gl5.a.e(11, this.f241703p);
            }
            if (zArr[12]) {
                iG2 += gl5.a.e(12, this.f241704q);
            }
            return zArr[13] ? iG2 + gl5.a.e(13, this.f241705r) : iG2;
        }
        if (i16 == 2) {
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
                this.f241694d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241695e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
            default:
                return -1;
            case 4:
                this.f241696f = aVar3.e(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241697g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                linkedList4.add(aVar3.k(iIntValue));
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    p50 p50Var = new p50();
                    if (bArr != null && bArr.length > 0) {
                        p50Var.parseFrom(bArr);
                    }
                    linkedList3.add(p50Var);
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f241700m = aVar3.e(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    zs zsVar = new zs();
                    if (bArr2 != null && bArr2.length > 0) {
                        zsVar.parseFrom(bArr2);
                    }
                    linkedList2.add(zsVar);
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    r50 r50Var = new r50();
                    if (bArr3 != null && bArr3.length > 0) {
                        r50Var.parseFrom(bArr3);
                    }
                    linkedList.add(r50Var);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f241703p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241704q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f241705r = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
        }
    }
}
