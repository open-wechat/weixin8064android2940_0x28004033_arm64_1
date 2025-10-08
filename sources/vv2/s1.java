package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386755d;

    /* renamed from: e */
    public String f386756e;

    /* renamed from: f */
    public final LinkedList f386757f = new LinkedList();

    /* renamed from: g */
    public String f386758g;

    /* renamed from: h */
    public String f386759h;

    /* renamed from: i */
    public String f386760i;

    /* renamed from: m */
    public String f386761m;

    /* renamed from: n */
    public String f386762n;

    /* renamed from: o */
    public h f386763o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) fVar;
        return oy0.f.a(this.f386755d, s1Var.f386755d) && oy0.f.a(this.f386756e, s1Var.f386756e) && oy0.f.a(this.f386757f, s1Var.f386757f) && oy0.f.a(this.f386758g, s1Var.f386758g) && oy0.f.a(this.f386759h, s1Var.f386759h) && oy0.f.a(this.f386760i, s1Var.f386760i) && oy0.f.a(this.f386761m, s1Var.f386761m) && oy0.f.a(this.f386762n, s1Var.f386762n) && oy0.f.a(this.f386763o, s1Var.f386763o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386757f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386755d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386756e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList);
            String str3 = this.f386758g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f386759h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f386760i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f386761m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f386762n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            h hVar = this.f386763o;
            if (hVar != null) {
                aVar.i(10, hVar.computeSize());
                this.f386763o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f386755d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f386756e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iG = iJ + gl5.a.g(3, 1, linkedList);
            String str10 = this.f386758g;
            if (str10 != null) {
                iG += gl5.a.j(4, str10);
            }
            String str11 = this.f386759h;
            if (str11 != null) {
                iG += gl5.a.j(5, str11);
            }
            String str12 = this.f386760i;
            if (str12 != null) {
                iG += gl5.a.j(6, str12);
            }
            String str13 = this.f386761m;
            if (str13 != null) {
                iG += gl5.a.j(8, str13);
            }
            String str14 = this.f386762n;
            if (str14 != null) {
                iG += gl5.a.j(9, str14);
            }
            h hVar2 = this.f386763o;
            return hVar2 != null ? iG + gl5.a.i(10, hVar2.computeSize()) : iG;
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
        s1 s1Var = (s1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                s1Var.f386755d = aVar3.k(iIntValue);
                return 0;
            case 2:
                s1Var.f386756e = aVar3.k(iIntValue);
                return 0;
            case 3:
                s1Var.f386757f.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                s1Var.f386758g = aVar3.k(iIntValue);
                return 0;
            case 5:
                s1Var.f386759h = aVar3.k(iIntValue);
                return 0;
            case 6:
                s1Var.f386760i = aVar3.k(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                s1Var.f386761m = aVar3.k(iIntValue);
                return 0;
            case 9:
                s1Var.f386762n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    h hVar3 = new h();
                    if (bArr2 != null && bArr2.length > 0) {
                        hVar3.parseFrom(bArr2);
                    }
                    s1Var.f386763o = hVar3;
                }
                return 0;
        }
    }
}
