package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class zv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f416400d;

    /* renamed from: e, reason: collision with root package name */
    public String f416401e;

    /* renamed from: f, reason: collision with root package name */
    public String f416402f;

    /* renamed from: g, reason: collision with root package name */
    public String f416403g;

    /* renamed from: h, reason: collision with root package name */
    public ei6 f416404h;

    /* renamed from: i, reason: collision with root package name */
    public String f416405i;

    /* renamed from: m, reason: collision with root package name */
    public String f416406m;

    /* renamed from: n, reason: collision with root package name */
    public String f416407n;

    /* renamed from: o, reason: collision with root package name */
    public String f416408o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zv3)) {
            return false;
        }
        zv3 zv3Var = (zv3) fVar;
        return oy0.f.a(this.f416400d, zv3Var.f416400d) && oy0.f.a(this.f416401e, zv3Var.f416401e) && oy0.f.a(this.f416402f, zv3Var.f416402f) && oy0.f.a(this.f416403g, zv3Var.f416403g) && oy0.f.a(this.f416404h, zv3Var.f416404h) && oy0.f.a(this.f416405i, zv3Var.f416405i) && oy0.f.a(this.f416406m, zv3Var.f416406m) && oy0.f.a(this.f416407n, zv3Var.f416407n) && oy0.f.a(this.f416408o, zv3Var.f416408o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416400d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f416401e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f416402f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f416403g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            ei6 ei6Var = this.f416404h;
            if (ei6Var != null) {
                aVar.i(5, ei6Var.computeSize());
                this.f416404h.writeFields(aVar);
            }
            String str5 = this.f416405i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f416406m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f416407n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f416408o;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f416400d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f416401e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f416402f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f416403g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            ei6 ei6Var2 = this.f416404h;
            if (ei6Var2 != null) {
                iJ += gl5.a.i(5, ei6Var2.computeSize());
            }
            String str13 = this.f416405i;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            String str14 = this.f416406m;
            if (str14 != null) {
                iJ += gl5.a.j(7, str14);
            }
            String str15 = this.f416407n;
            if (str15 != null) {
                iJ += gl5.a.j(8, str15);
            }
            String str16 = this.f416408o;
            return str16 != null ? iJ + gl5.a.j(9, str16) : iJ;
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
        zv3 zv3Var = (zv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                zv3Var.f416400d = aVar3.k(iIntValue);
                return 0;
            case 2:
                zv3Var.f416401e = aVar3.k(iIntValue);
                return 0;
            case 3:
                zv3Var.f416402f = aVar3.k(iIntValue);
                return 0;
            case 4:
                zv3Var.f416403g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ei6 ei6Var3 = new ei6();
                    if (bArr != null && bArr.length > 0) {
                        ei6Var3.parseFrom(bArr);
                    }
                    zv3Var.f416404h = ei6Var3;
                }
                return 0;
            case 6:
                zv3Var.f416405i = aVar3.k(iIntValue);
                return 0;
            case 7:
                zv3Var.f416406m = aVar3.k(iIntValue);
                return 0;
            case 8:
                zv3Var.f416407n = aVar3.k(iIntValue);
                return 0;
            case 9:
                zv3Var.f416408o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
