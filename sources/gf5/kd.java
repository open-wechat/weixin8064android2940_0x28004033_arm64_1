package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241620d;

    /* renamed from: e, reason: collision with root package name */
    public String f241621e;

    /* renamed from: f, reason: collision with root package name */
    public String f241622f;

    /* renamed from: g, reason: collision with root package name */
    public String f241623g;

    /* renamed from: h, reason: collision with root package name */
    public String f241624h;

    /* renamed from: i, reason: collision with root package name */
    public String f241625i;

    /* renamed from: m, reason: collision with root package name */
    public String f241626m;

    /* renamed from: n, reason: collision with root package name */
    public u8 f241627n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f241628o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f241629p = new boolean[10];

    static {
        new kd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public kd parseFrom(byte[] bArr) {
        return (kd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kd)) {
            return false;
        }
        kd kdVar = (kd) fVar;
        return oy0.f.a(this.f241620d, kdVar.f241620d) && oy0.f.a(this.f241621e, kdVar.f241621e) && oy0.f.a(this.f241622f, kdVar.f241622f) && oy0.f.a(this.f241623g, kdVar.f241623g) && oy0.f.a(this.f241624h, kdVar.f241624h) && oy0.f.a(this.f241625i, kdVar.f241625i) && oy0.f.a(this.f241626m, kdVar.f241626m) && oy0.f.a(this.f241627n, kdVar.f241627n) && oy0.f.a(Boolean.valueOf(this.f241628o), Boolean.valueOf(kdVar.f241628o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f241629p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241620d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f241621e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f241622f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f241623g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f241624h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            String str6 = this.f241625i;
            if (str6 != null && zArr[6]) {
                aVar.j(6, str6);
            }
            String str7 = this.f241626m;
            if (str7 != null && zArr[7]) {
                aVar.j(7, str7);
            }
            u8 u8Var = this.f241627n;
            if (u8Var != null && zArr[8]) {
                aVar.i(8, u8Var.computeSize());
                this.f241627n.writeFields(aVar);
            }
            if (zArr[9]) {
                aVar.a(9, this.f241628o);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f241620d;
            if (str8 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str8);
            }
            String str9 = this.f241621e;
            if (str9 != null && zArr[2]) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f241622f;
            if (str10 != null && zArr[3]) {
                i17 += gl5.a.j(3, str10);
            }
            String str11 = this.f241623g;
            if (str11 != null && zArr[4]) {
                i17 += gl5.a.j(4, str11);
            }
            String str12 = this.f241624h;
            if (str12 != null && zArr[5]) {
                i17 += gl5.a.j(5, str12);
            }
            String str13 = this.f241625i;
            if (str13 != null && zArr[6]) {
                i17 += gl5.a.j(6, str13);
            }
            String str14 = this.f241626m;
            if (str14 != null && zArr[7]) {
                i17 += gl5.a.j(7, str14);
            }
            u8 u8Var2 = this.f241627n;
            if (u8Var2 != null && zArr[8]) {
                i17 += gl5.a.i(8, u8Var2.computeSize());
            }
            return zArr[9] ? i17 + gl5.a.a(9, this.f241628o) : i17;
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
                this.f241620d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241621e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241622f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241623g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241624h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241625i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241626m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    u8 u8Var3 = new u8();
                    if (bArr != null && bArr.length > 0) {
                        u8Var3.parseFrom(bArr);
                    }
                    this.f241627n = u8Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f241628o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
