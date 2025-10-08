package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f240926d;

    /* renamed from: e, reason: collision with root package name */
    public int f240927e;

    /* renamed from: f, reason: collision with root package name */
    public a40 f240928f;

    /* renamed from: g, reason: collision with root package name */
    public sv f240929g;

    /* renamed from: h, reason: collision with root package name */
    public int f240930h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f240931i;

    /* renamed from: n, reason: collision with root package name */
    public int f240933n;

    /* renamed from: o, reason: collision with root package name */
    public String f240934o;

    /* renamed from: p, reason: collision with root package name */
    public String f240935p;

    /* renamed from: q, reason: collision with root package name */
    public wv f240936q;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f240932m = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f240937r = new boolean[14];

    static {
        new i9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i9 parseFrom(byte[] bArr) {
        return (i9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i9)) {
            return false;
        }
        i9 i9Var = (i9) fVar;
        return oy0.f.a(Long.valueOf(this.f240926d), Long.valueOf(i9Var.f240926d)) && oy0.f.a(Integer.valueOf(this.f240927e), Integer.valueOf(i9Var.f240927e)) && oy0.f.a(this.f240928f, i9Var.f240928f) && oy0.f.a(this.f240929g, i9Var.f240929g) && oy0.f.a(Integer.valueOf(this.f240930h), Integer.valueOf(i9Var.f240930h)) && oy0.f.a(Boolean.valueOf(this.f240931i), Boolean.valueOf(i9Var.f240931i)) && oy0.f.a(this.f240932m, i9Var.f240932m) && oy0.f.a(Integer.valueOf(this.f240933n), Integer.valueOf(i9Var.f240933n)) && oy0.f.a(this.f240934o, i9Var.f240934o) && oy0.f.a(this.f240935p, i9Var.f240935p) && oy0.f.a(this.f240936q, i9Var.f240936q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240932m;
        boolean[] zArr = this.f240937r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240926d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240927e);
            }
            a40 a40Var = this.f240928f;
            if (a40Var != null && zArr[4]) {
                aVar.i(4, a40Var.computeSize());
                this.f240928f.writeFields(aVar);
            }
            sv svVar = this.f240929g;
            if (svVar != null && zArr[5]) {
                aVar.i(5, svVar.computeSize());
                this.f240929g.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240930h);
            }
            if (zArr[7]) {
                aVar.a(7, this.f240931i);
            }
            aVar.g(8, 8, linkedList);
            if (zArr[9]) {
                aVar.e(9, this.f240933n);
            }
            String str = this.f240934o;
            if (str != null && zArr[10]) {
                aVar.j(10, str);
            }
            String str2 = this.f240935p;
            if (str2 != null && zArr[11]) {
                aVar.j(11, str2);
            }
            wv wvVar = this.f240936q;
            if (wvVar != null && zArr[13]) {
                aVar.i(13, wvVar.computeSize());
                this.f240936q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f240926d) : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f240927e);
            }
            a40 a40Var2 = this.f240928f;
            if (a40Var2 != null && zArr[4]) {
                iH += gl5.a.i(4, a40Var2.computeSize());
            }
            sv svVar2 = this.f240929g;
            if (svVar2 != null && zArr[5]) {
                iH += gl5.a.i(5, svVar2.computeSize());
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f240930h);
            }
            if (zArr[7]) {
                iH += gl5.a.a(7, this.f240931i);
            }
            int iG = iH + gl5.a.g(8, 8, linkedList);
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f240933n);
            }
            String str3 = this.f240934o;
            if (str3 != null && zArr[10]) {
                iG += gl5.a.j(10, str3);
            }
            String str4 = this.f240935p;
            if (str4 != null && zArr[11]) {
                iG += gl5.a.j(11, str4);
            }
            wv wvVar2 = this.f240936q;
            return (wvVar2 == null || !zArr[13]) ? iG : iG + gl5.a.i(13, wvVar2.computeSize());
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
                this.f240926d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240927e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
            case 12:
            default:
                return -1;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    a40 a40Var3 = new a40();
                    if (bArr != null && bArr.length > 0) {
                        a40Var3.parseFrom(bArr);
                    }
                    this.f240928f = a40Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sv svVar3 = new sv();
                    if (bArr2 != null && bArr2.length > 0) {
                        svVar3.parseFrom(bArr2);
                    }
                    this.f240929g = svVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f240930h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240931i = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ng ngVar = new ng();
                    if (bArr3 != null && bArr3.length > 0) {
                        ngVar.parseFrom(bArr3);
                    }
                    linkedList.add(ngVar);
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f240933n = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240934o = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240935p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    wv wvVar3 = new wv();
                    if (bArr4 != null && bArr4.length > 0) {
                        wvVar3.parseFrom(bArr4);
                    }
                    this.f240936q = wvVar3;
                }
                zArr[13] = true;
                return 0;
        }
    }
}
