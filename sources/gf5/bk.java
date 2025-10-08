package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238625d;

    /* renamed from: e, reason: collision with root package name */
    public int f238626e;

    /* renamed from: f, reason: collision with root package name */
    public long f238627f;

    /* renamed from: g, reason: collision with root package name */
    public String f238628g;

    /* renamed from: h, reason: collision with root package name */
    public long f238629h;

    /* renamed from: i, reason: collision with root package name */
    public int f238630i;

    /* renamed from: m, reason: collision with root package name */
    public int f238631m;

    /* renamed from: n, reason: collision with root package name */
    public wj f238632n;

    /* renamed from: o, reason: collision with root package name */
    public f9 f238633o;

    /* renamed from: p, reason: collision with root package name */
    public float f238634p;

    /* renamed from: q, reason: collision with root package name */
    public String f238635q;

    /* renamed from: s, reason: collision with root package name */
    public int f238637s;

    /* renamed from: t, reason: collision with root package name */
    public int f238638t;

    /* renamed from: u, reason: collision with root package name */
    public ck f238639u;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f238636r = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f238640v = new boolean[16];

    static {
        new bk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bk parseFrom(byte[] bArr) {
        return (bk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bk)) {
            return false;
        }
        bk bkVar = (bk) fVar;
        return oy0.f.a(Long.valueOf(this.f238625d), Long.valueOf(bkVar.f238625d)) && oy0.f.a(Integer.valueOf(this.f238626e), Integer.valueOf(bkVar.f238626e)) && oy0.f.a(Long.valueOf(this.f238627f), Long.valueOf(bkVar.f238627f)) && oy0.f.a(this.f238628g, bkVar.f238628g) && oy0.f.a(Long.valueOf(this.f238629h), Long.valueOf(bkVar.f238629h)) && oy0.f.a(Integer.valueOf(this.f238630i), Integer.valueOf(bkVar.f238630i)) && oy0.f.a(Integer.valueOf(this.f238631m), Integer.valueOf(bkVar.f238631m)) && oy0.f.a(this.f238632n, bkVar.f238632n) && oy0.f.a(this.f238633o, bkVar.f238633o) && oy0.f.a(Float.valueOf(this.f238634p), Float.valueOf(bkVar.f238634p)) && oy0.f.a(this.f238635q, bkVar.f238635q) && oy0.f.a(this.f238636r, bkVar.f238636r) && oy0.f.a(Integer.valueOf(this.f238637s), Integer.valueOf(bkVar.f238637s)) && oy0.f.a(Integer.valueOf(this.f238638t), Integer.valueOf(bkVar.f238638t)) && oy0.f.a(this.f238639u, bkVar.f238639u);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238636r;
        boolean[] zArr = this.f238640v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238625d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f238626e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f238627f);
            }
            String str = this.f238628g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.h(5, this.f238629h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f238630i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f238631m);
            }
            wj wjVar = this.f238632n;
            if (wjVar != null && zArr[8]) {
                aVar.i(8, wjVar.computeSize());
                this.f238632n.writeFields(aVar);
            }
            f9 f9Var = this.f238633o;
            if (f9Var != null && zArr[9]) {
                aVar.i(9, f9Var.computeSize());
                this.f238633o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.d(10, this.f238634p);
            }
            String str2 = this.f238635q;
            if (str2 != null && zArr[11]) {
                aVar.j(11, str2);
            }
            aVar.g(12, 2, linkedList);
            if (zArr[13]) {
                aVar.e(13, this.f238637s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f238638t);
            }
            ck ckVar = this.f238639u;
            if (ckVar != null && zArr[15]) {
                aVar.i(15, ckVar.computeSize());
                this.f238639u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f238625d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f238626e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f238627f);
            }
            String str3 = this.f238628g;
            if (str3 != null && zArr[4]) {
                iH += gl5.a.j(4, str3);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f238629h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f238630i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f238631m);
            }
            wj wjVar2 = this.f238632n;
            if (wjVar2 != null && zArr[8]) {
                iH += gl5.a.i(8, wjVar2.computeSize());
            }
            f9 f9Var2 = this.f238633o;
            if (f9Var2 != null && zArr[9]) {
                iH += gl5.a.i(9, f9Var2.computeSize());
            }
            if (zArr[10]) {
                iH += gl5.a.d(10, this.f238634p);
            }
            String str4 = this.f238635q;
            if (str4 != null && zArr[11]) {
                iH += gl5.a.j(11, str4);
            }
            int iG = iH + gl5.a.g(12, 2, linkedList);
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f238637s);
            }
            if (zArr[14]) {
                iG += gl5.a.e(14, this.f238638t);
            }
            ck ckVar2 = this.f238639u;
            return (ckVar2 == null || !zArr[15]) ? iG : iG + gl5.a.i(15, ckVar2.computeSize());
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
                this.f238625d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238626e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238627f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238628g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238629h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238630i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238631m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wj wjVar3 = new wj();
                    if (bArr != null && bArr.length > 0) {
                        wjVar3.parseFrom(bArr);
                    }
                    this.f238632n = wjVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    f9 f9Var3 = new f9();
                    if (bArr2 != null && bArr2.length > 0) {
                        f9Var3.parseFrom(bArr2);
                    }
                    this.f238633o = f9Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f238634p = aVar3.f(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238635q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[12] = true;
                return 0;
            case 13:
                this.f238637s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238638t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ck ckVar3 = new ck();
                    if (bArr3 != null && bArr3.length > 0) {
                        ckVar3.parseFrom(bArr3);
                    }
                    this.f238639u = ckVar3;
                }
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }
}
