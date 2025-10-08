package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pe6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407316d;

    /* renamed from: e, reason: collision with root package name */
    public String f407317e;

    /* renamed from: f, reason: collision with root package name */
    public String f407318f;

    /* renamed from: g, reason: collision with root package name */
    public String f407319g;

    /* renamed from: h, reason: collision with root package name */
    public pw3 f407320h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f407321i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f407322m;

    /* renamed from: n, reason: collision with root package name */
    public int f407323n;

    /* renamed from: o, reason: collision with root package name */
    public oe6 f407324o;

    /* renamed from: p, reason: collision with root package name */
    public oe6 f407325p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pe6)) {
            return false;
        }
        pe6 pe6Var = (pe6) fVar;
        return oy0.f.a(this.f407316d, pe6Var.f407316d) && oy0.f.a(this.f407317e, pe6Var.f407317e) && oy0.f.a(this.f407318f, pe6Var.f407318f) && oy0.f.a(this.f407319g, pe6Var.f407319g) && oy0.f.a(this.f407320h, pe6Var.f407320h) && oy0.f.a(this.f407321i, pe6Var.f407321i) && oy0.f.a(Integer.valueOf(this.f407322m), Integer.valueOf(pe6Var.f407322m)) && oy0.f.a(Integer.valueOf(this.f407323n), Integer.valueOf(pe6Var.f407323n)) && oy0.f.a(this.f407324o, pe6Var.f407324o) && oy0.f.a(this.f407325p, pe6Var.f407325p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407321i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407316d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407317e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407318f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407319g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            pw3 pw3Var = this.f407320h;
            if (pw3Var != null) {
                aVar.i(5, pw3Var.computeSize());
                this.f407320h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f407322m);
            aVar.e(8, this.f407323n);
            oe6 oe6Var = this.f407324o;
            if (oe6Var != null) {
                aVar.i(9, oe6Var.computeSize());
                this.f407324o.writeFields(aVar);
            }
            oe6 oe6Var2 = this.f407325p;
            if (oe6Var2 != null) {
                aVar.i(10, oe6Var2.computeSize());
                this.f407325p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f407316d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f407317e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f407318f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f407319g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            pw3 pw3Var2 = this.f407320h;
            if (pw3Var2 != null) {
                iJ += gl5.a.i(5, pw3Var2.computeSize());
            }
            int iG = iJ + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f407322m) + gl5.a.e(8, this.f407323n);
            oe6 oe6Var3 = this.f407324o;
            if (oe6Var3 != null) {
                iG += gl5.a.i(9, oe6Var3.computeSize());
            }
            oe6 oe6Var4 = this.f407325p;
            return oe6Var4 != null ? iG + gl5.a.i(10, oe6Var4.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        pe6 pe6Var = (pe6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pe6Var.f407316d = aVar3.k(iIntValue);
                return 0;
            case 2:
                pe6Var.f407317e = aVar3.k(iIntValue);
                return 0;
            case 3:
                pe6Var.f407318f = aVar3.k(iIntValue);
                return 0;
            case 4:
                pe6Var.f407319g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    pw3 pw3Var3 = new pw3();
                    if (bArr2 != null && bArr2.length > 0) {
                        pw3Var3.parseFrom(bArr2);
                    }
                    pe6Var.f407320h = pw3Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ne6 ne6Var = new ne6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ne6Var.parseFrom(bArr3);
                    }
                    pe6Var.f407321i.add(ne6Var);
                }
                return 0;
            case 7:
                pe6Var.f407322m = aVar3.g(iIntValue);
                return 0;
            case 8:
                pe6Var.f407323n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    oe6 oe6Var5 = new oe6();
                    if (bArr4 != null && bArr4.length > 0) {
                        oe6Var5.parseFrom(bArr4);
                    }
                    pe6Var.f407324o = oe6Var5;
                }
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    oe6 oe6Var6 = new oe6();
                    if (bArr5 != null && bArr5.length > 0) {
                        oe6Var6.parseFrom(bArr5);
                    }
                    pe6Var.f407325p = oe6Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
