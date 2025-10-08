package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240393d;

    /* renamed from: e, reason: collision with root package name */
    public int f240394e;

    /* renamed from: f, reason: collision with root package name */
    public int f240395f;

    /* renamed from: g, reason: collision with root package name */
    public String f240396g;

    /* renamed from: h, reason: collision with root package name */
    public int f240397h;

    /* renamed from: i, reason: collision with root package name */
    public String f240398i;

    /* renamed from: m, reason: collision with root package name */
    public String f240399m;

    /* renamed from: n, reason: collision with root package name */
    public sl f240400n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240401o;

    /* renamed from: p, reason: collision with root package name */
    public int f240402p;

    /* renamed from: q, reason: collision with root package name */
    public ql f240403q;

    /* renamed from: r, reason: collision with root package name */
    public v8 f240404r;

    /* renamed from: s, reason: collision with root package name */
    public String f240405s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f240406t = new boolean[14];

    static {
        new gn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gn parseFrom(byte[] bArr) {
        return (gn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gn)) {
            return false;
        }
        gn gnVar = (gn) fVar;
        return oy0.f.a(this.f240393d, gnVar.f240393d) && oy0.f.a(Integer.valueOf(this.f240394e), Integer.valueOf(gnVar.f240394e)) && oy0.f.a(Integer.valueOf(this.f240395f), Integer.valueOf(gnVar.f240395f)) && oy0.f.a(this.f240396g, gnVar.f240396g) && oy0.f.a(Integer.valueOf(this.f240397h), Integer.valueOf(gnVar.f240397h)) && oy0.f.a(this.f240398i, gnVar.f240398i) && oy0.f.a(this.f240399m, gnVar.f240399m) && oy0.f.a(this.f240400n, gnVar.f240400n) && oy0.f.a(this.f240401o, gnVar.f240401o) && oy0.f.a(Integer.valueOf(this.f240402p), Integer.valueOf(gnVar.f240402p)) && oy0.f.a(this.f240403q, gnVar.f240403q) && oy0.f.a(this.f240404r, gnVar.f240404r) && oy0.f.a(this.f240405s, gnVar.f240405s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240406t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240393d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240394e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240395f);
            }
            String str2 = this.f240396g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240397h);
            }
            String str3 = this.f240398i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f240399m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            sl slVar = this.f240400n;
            if (slVar != null && zArr[8]) {
                aVar.i(8, slVar.computeSize());
                this.f240400n.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f240401o;
            if (gVar != null && zArr[9]) {
                aVar.b(9, gVar);
            }
            if (zArr[10]) {
                aVar.e(10, this.f240402p);
            }
            ql qlVar = this.f240403q;
            if (qlVar != null && zArr[11]) {
                aVar.i(11, qlVar.computeSize());
                this.f240403q.writeFields(aVar);
            }
            v8 v8Var = this.f240404r;
            if (v8Var != null && zArr[12]) {
                aVar.i(12, v8Var.computeSize());
                this.f240404r.writeFields(aVar);
            }
            String str5 = this.f240405s;
            if (str5 == null || !zArr[13]) {
                return 0;
            }
            aVar.j(13, str5);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f240393d;
            int iJ = (str6 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str6);
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f240394e);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f240395f);
            }
            String str7 = this.f240396g;
            if (str7 != null && zArr[4]) {
                iJ += gl5.a.j(4, str7);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f240397h);
            }
            String str8 = this.f240398i;
            if (str8 != null && zArr[6]) {
                iJ += gl5.a.j(6, str8);
            }
            String str9 = this.f240399m;
            if (str9 != null && zArr[7]) {
                iJ += gl5.a.j(7, str9);
            }
            sl slVar2 = this.f240400n;
            if (slVar2 != null && zArr[8]) {
                iJ += gl5.a.i(8, slVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240401o;
            if (gVar2 != null && zArr[9]) {
                iJ += gl5.a.b(9, gVar2);
            }
            if (zArr[10]) {
                iJ += gl5.a.e(10, this.f240402p);
            }
            ql qlVar2 = this.f240403q;
            if (qlVar2 != null && zArr[11]) {
                iJ += gl5.a.i(11, qlVar2.computeSize());
            }
            v8 v8Var2 = this.f240404r;
            if (v8Var2 != null && zArr[12]) {
                iJ += gl5.a.i(12, v8Var2.computeSize());
            }
            String str10 = this.f240405s;
            return (str10 == null || !zArr[13]) ? iJ : iJ + gl5.a.j(13, str10);
        }
        if (i16 == 2) {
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
                this.f240393d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240394e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240395f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240396g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240397h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240398i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240399m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sl slVar3 = new sl();
                    if (bArr != null && bArr.length > 0) {
                        slVar3.parseFrom(bArr);
                    }
                    this.f240400n = slVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f240401o = aVar3.d(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240402p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ql qlVar3 = new ql();
                    if (bArr2 != null && bArr2.length > 0) {
                        qlVar3.parseFrom(bArr2);
                    }
                    this.f240403q = qlVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    v8 v8Var3 = new v8();
                    if (bArr3 != null && bArr3.length > 0) {
                        v8Var3.parseFrom(bArr3);
                    }
                    this.f240404r = v8Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f240405s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
