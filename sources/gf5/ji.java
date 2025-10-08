package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ji extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241319d;

    /* renamed from: e, reason: collision with root package name */
    public long f241320e;

    /* renamed from: f, reason: collision with root package name */
    public int f241321f;

    /* renamed from: g, reason: collision with root package name */
    public int f241322g;

    /* renamed from: h, reason: collision with root package name */
    public ki f241323h;

    /* renamed from: i, reason: collision with root package name */
    public li f241324i;

    /* renamed from: n, reason: collision with root package name */
    public String f241326n;

    /* renamed from: o, reason: collision with root package name */
    public String f241327o;

    /* renamed from: p, reason: collision with root package name */
    public String f241328p;

    /* renamed from: q, reason: collision with root package name */
    public long f241329q;

    /* renamed from: r, reason: collision with root package name */
    public int f241330r;

    /* renamed from: s, reason: collision with root package name */
    public long f241331s;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f241325m = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f241332t = new boolean[18];

    static {
        new ji();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ji parseFrom(byte[] bArr) {
        return (ji) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ji)) {
            return false;
        }
        ji jiVar = (ji) fVar;
        return oy0.f.a(Integer.valueOf(this.f241319d), Integer.valueOf(jiVar.f241319d)) && oy0.f.a(Long.valueOf(this.f241320e), Long.valueOf(jiVar.f241320e)) && oy0.f.a(Integer.valueOf(this.f241321f), Integer.valueOf(jiVar.f241321f)) && oy0.f.a(Integer.valueOf(this.f241322g), Integer.valueOf(jiVar.f241322g)) && oy0.f.a(this.f241323h, jiVar.f241323h) && oy0.f.a(this.f241324i, jiVar.f241324i) && oy0.f.a(this.f241325m, jiVar.f241325m) && oy0.f.a(this.f241326n, jiVar.f241326n) && oy0.f.a(this.f241327o, jiVar.f241327o) && oy0.f.a(this.f241328p, jiVar.f241328p) && oy0.f.a(Long.valueOf(this.f241329q), Long.valueOf(jiVar.f241329q)) && oy0.f.a(Integer.valueOf(this.f241330r), Integer.valueOf(jiVar.f241330r)) && oy0.f.a(Long.valueOf(this.f241331s), Long.valueOf(jiVar.f241331s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ji();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241325m;
        boolean[] zArr = this.f241332t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241319d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241320e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241321f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241322g);
            }
            ki kiVar = this.f241323h;
            if (kiVar != null && zArr[6]) {
                aVar.i(6, kiVar.computeSize());
                this.f241323h.writeFields(aVar);
            }
            li liVar = this.f241324i;
            if (liVar != null && zArr[7]) {
                aVar.i(7, liVar.computeSize());
                this.f241324i.writeFields(aVar);
            }
            aVar.g(8, 8, linkedList);
            String str = this.f241326n;
            if (str != null && zArr[10]) {
                aVar.j(10, str);
            }
            String str2 = this.f241327o;
            if (str2 != null && zArr[11]) {
                aVar.j(11, str2);
            }
            String str3 = this.f241328p;
            if (str3 != null && zArr[12]) {
                aVar.j(12, str3);
            }
            if (zArr[15]) {
                aVar.h(15, this.f241329q);
            }
            if (zArr[16]) {
                aVar.e(16, this.f241330r);
            }
            if (!zArr[17]) {
                return 0;
            }
            aVar.h(17, this.f241331s);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f241319d) + 0 : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f241320e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f241321f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f241322g);
            }
            ki kiVar2 = this.f241323h;
            if (kiVar2 != null && zArr[6]) {
                iE += gl5.a.i(6, kiVar2.computeSize());
            }
            li liVar2 = this.f241324i;
            if (liVar2 != null && zArr[7]) {
                iE += gl5.a.i(7, liVar2.computeSize());
            }
            int iG = iE + gl5.a.g(8, 8, linkedList);
            String str4 = this.f241326n;
            if (str4 != null && zArr[10]) {
                iG += gl5.a.j(10, str4);
            }
            String str5 = this.f241327o;
            if (str5 != null && zArr[11]) {
                iG += gl5.a.j(11, str5);
            }
            String str6 = this.f241328p;
            if (str6 != null && zArr[12]) {
                iG += gl5.a.j(12, str6);
            }
            if (zArr[15]) {
                iG += gl5.a.h(15, this.f241329q);
            }
            if (zArr[16]) {
                iG += gl5.a.e(16, this.f241330r);
            }
            return zArr[17] ? iG + gl5.a.h(17, this.f241331s) : iG;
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
                this.f241319d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241320e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241321f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241322g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
            case 9:
            case 13:
            case 14:
            default:
                return -1;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ki kiVar3 = new ki();
                    if (bArr != null && bArr.length > 0) {
                        kiVar3.parseFrom(bArr);
                    }
                    this.f241323h = kiVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    li liVar3 = new li();
                    if (bArr2 != null && bArr2.length > 0) {
                        liVar3.parseFrom(bArr2);
                    }
                    this.f241324i = liVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    xv xvVar = new xv();
                    if (bArr3 != null && bArr3.length > 0) {
                        xvVar.parseFrom(bArr3);
                    }
                    linkedList.add(xvVar);
                }
                zArr[8] = true;
                return 0;
            case 10:
                this.f241326n = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241327o = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241328p = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 15:
                this.f241329q = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f241330r = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f241331s = aVar3.i(iIntValue);
                zArr[17] = true;
                return 0;
        }
    }
}
