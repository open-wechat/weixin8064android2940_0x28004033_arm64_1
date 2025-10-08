package me4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public u0 f304476d;

    /* renamed from: e, reason: collision with root package name */
    public int f304477e;

    /* renamed from: f, reason: collision with root package name */
    public String f304478f;

    /* renamed from: g, reason: collision with root package name */
    public String f304479g;

    /* renamed from: h, reason: collision with root package name */
    public String f304480h;

    /* renamed from: i, reason: collision with root package name */
    public String f304481i;

    /* renamed from: m, reason: collision with root package name */
    public String f304482m;

    /* renamed from: n, reason: collision with root package name */
    public String f304483n;

    /* renamed from: o, reason: collision with root package name */
    public String f304484o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f304476d, bVar.f304476d) && oy0.f.a(Integer.valueOf(this.f304477e), Integer.valueOf(bVar.f304477e)) && oy0.f.a(this.f304478f, bVar.f304478f) && oy0.f.a(this.f304479g, bVar.f304479g) && oy0.f.a(this.f304480h, bVar.f304480h) && oy0.f.a(this.f304481i, bVar.f304481i) && oy0.f.a(this.f304482m, bVar.f304482m) && oy0.f.a(this.f304483n, bVar.f304483n) && oy0.f.a(this.f304484o, bVar.f304484o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u0 u0Var = this.f304476d;
            if (u0Var != null) {
                aVar.i(1, u0Var.computeSize());
                this.f304476d.writeFields(aVar);
            }
            aVar.e(2, this.f304477e);
            String str = this.f304478f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f304479g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f304480h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f304481i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f304482m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f304483n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f304484o;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            u0 u0Var2 = this.f304476d;
            int i17 = (u0Var2 != null ? 0 + gl5.a.i(1, u0Var2.computeSize()) : 0) + gl5.a.e(2, this.f304477e);
            String str8 = this.f304478f;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f304479g;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f304480h;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f304481i;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            String str12 = this.f304482m;
            if (str12 != null) {
                i17 += gl5.a.j(7, str12);
            }
            String str13 = this.f304483n;
            if (str13 != null) {
                i17 += gl5.a.j(8, str13);
            }
            String str14 = this.f304484o;
            return str14 != null ? i17 + gl5.a.j(9, str14) : i17;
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    u0 u0Var3 = new u0();
                    if (bArr != null && bArr.length > 0) {
                        u0Var3.parseFrom(bArr);
                    }
                    bVar.f304476d = u0Var3;
                }
                return 0;
            case 2:
                bVar.f304477e = aVar3.g(iIntValue);
                return 0;
            case 3:
                bVar.f304478f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bVar.f304479g = aVar3.k(iIntValue);
                return 0;
            case 5:
                bVar.f304480h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bVar.f304481i = aVar3.k(iIntValue);
                return 0;
            case 7:
                bVar.f304482m = aVar3.k(iIntValue);
                return 0;
            case 8:
                bVar.f304483n = aVar3.k(iIntValue);
                return 0;
            case 9:
                bVar.f304484o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
