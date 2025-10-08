package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ee extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239644d;

    /* renamed from: e, reason: collision with root package name */
    public String f239645e;

    /* renamed from: f, reason: collision with root package name */
    public String f239646f;

    /* renamed from: g, reason: collision with root package name */
    public String f239647g;

    /* renamed from: i, reason: collision with root package name */
    public int f239649i;

    /* renamed from: m, reason: collision with root package name */
    public ae f239650m;

    /* renamed from: n, reason: collision with root package name */
    public String f239651n;

    /* renamed from: o, reason: collision with root package name */
    public String f239652o;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f239648h = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f239653p = new boolean[10];

    static {
        new ee();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ee parseFrom(byte[] bArr) {
        return (ee) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ee)) {
            return false;
        }
        ee eeVar = (ee) fVar;
        return oy0.f.a(this.f239644d, eeVar.f239644d) && oy0.f.a(this.f239645e, eeVar.f239645e) && oy0.f.a(this.f239646f, eeVar.f239646f) && oy0.f.a(this.f239647g, eeVar.f239647g) && oy0.f.a(this.f239648h, eeVar.f239648h) && oy0.f.a(Integer.valueOf(this.f239649i), Integer.valueOf(eeVar.f239649i)) && oy0.f.a(this.f239650m, eeVar.f239650m) && oy0.f.a(this.f239651n, eeVar.f239651n) && oy0.f.a(this.f239652o, eeVar.f239652o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ee();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239648h;
        int iJ = 0;
        boolean[] zArr = this.f239653p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239644d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239645e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f239646f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f239647g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            aVar.g(5, 8, linkedList);
            if (zArr[6]) {
                aVar.e(6, this.f239649i);
            }
            ae aeVar = this.f239650m;
            if (aeVar != null && zArr[7]) {
                aVar.i(7, aeVar.computeSize());
                this.f239650m.writeFields(aVar);
            }
            String str5 = this.f239651n;
            if (str5 != null && zArr[8]) {
                aVar.j(8, str5);
            }
            String str6 = this.f239652o;
            if (str6 != null && zArr[9]) {
                aVar.j(9, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f239644d;
            if (str7 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f239645e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f239646f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f239647g;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            int iG = iJ + gl5.a.g(5, 8, linkedList);
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f239649i);
            }
            ae aeVar2 = this.f239650m;
            if (aeVar2 != null && zArr[7]) {
                iG += gl5.a.i(7, aeVar2.computeSize());
            }
            String str11 = this.f239651n;
            if (str11 != null && zArr[8]) {
                iG += gl5.a.j(8, str11);
            }
            String str12 = this.f239652o;
            return (str12 == null || !zArr[9]) ? iG : iG + gl5.a.j(9, str12);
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
                this.f239644d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239645e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239646f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239647g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    de deVar = new de();
                    if (bArr != null && bArr.length > 0) {
                        deVar.parseFrom(bArr);
                    }
                    linkedList.add(deVar);
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f239649i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ae aeVar3 = new ae();
                    if (bArr2 != null && bArr2.length > 0) {
                        aeVar3.parseFrom(bArr2);
                    }
                    this.f239650m = aeVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f239651n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f239652o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
