package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sc extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f409780d;

    /* renamed from: e */
    public String f409781e;

    /* renamed from: f */
    public String f409782f;

    /* renamed from: g */
    public int f409783g;

    /* renamed from: h */
    public int f409784h;

    /* renamed from: i */
    public final LinkedList f409785i = new LinkedList();

    /* renamed from: m */
    public String f409786m;

    /* renamed from: n */
    public String f409787n;

    /* renamed from: o */
    public String f409788o;

    /* renamed from: p */
    public String f409789p;

    /* renamed from: q */
    public String f409790q;

    /* renamed from: r */
    public long f409791r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sc)) {
            return false;
        }
        sc scVar = (sc) fVar;
        return oy0.f.a(this.f409780d, scVar.f409780d) && oy0.f.a(this.f409781e, scVar.f409781e) && oy0.f.a(this.f409782f, scVar.f409782f) && oy0.f.a(Integer.valueOf(this.f409783g), Integer.valueOf(scVar.f409783g)) && oy0.f.a(Integer.valueOf(this.f409784h), Integer.valueOf(scVar.f409784h)) && oy0.f.a(this.f409785i, scVar.f409785i) && oy0.f.a(this.f409786m, scVar.f409786m) && oy0.f.a(this.f409787n, scVar.f409787n) && oy0.f.a(this.f409788o, scVar.f409788o) && oy0.f.a(this.f409789p, scVar.f409789p) && oy0.f.a(this.f409790q, scVar.f409790q) && oy0.f.a(Long.valueOf(this.f409791r), Long.valueOf(scVar.f409791r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409785i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409780d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409781e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409782f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f409783g);
            aVar.e(5, this.f409784h);
            aVar.g(6, 8, linkedList);
            String str4 = this.f409786m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f409787n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f409788o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f409789p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f409790q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            aVar.h(12, this.f409791r);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f409780d;
            int iJ = str9 != null ? 0 + gl5.a.j(1, str9) : 0;
            String str10 = this.f409781e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f409782f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            int iE = iJ + gl5.a.e(4, this.f409783g) + gl5.a.e(5, this.f409784h) + gl5.a.g(6, 8, linkedList);
            String str12 = this.f409786m;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            String str13 = this.f409787n;
            if (str13 != null) {
                iE += gl5.a.j(8, str13);
            }
            String str14 = this.f409788o;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            String str15 = this.f409789p;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            String str16 = this.f409790q;
            if (str16 != null) {
                iE += gl5.a.j(11, str16);
            }
            return iE + gl5.a.h(12, this.f409791r);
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
        sc scVar = (sc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                scVar.f409780d = aVar3.k(iIntValue);
                return 0;
            case 2:
                scVar.f409781e = aVar3.k(iIntValue);
                return 0;
            case 3:
                scVar.f409782f = aVar3.k(iIntValue);
                return 0;
            case 4:
                scVar.f409783g = aVar3.g(iIntValue);
                return 0;
            case 5:
                scVar.f409784h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    eh0 eh0Var = new eh0();
                    if (bArr2 != null && bArr2.length > 0) {
                        eh0Var.parseFrom(bArr2);
                    }
                    scVar.f409785i.add(eh0Var);
                }
                return 0;
            case 7:
                scVar.f409786m = aVar3.k(iIntValue);
                return 0;
            case 8:
                scVar.f409787n = aVar3.k(iIntValue);
                return 0;
            case 9:
                scVar.f409788o = aVar3.k(iIntValue);
                return 0;
            case 10:
                scVar.f409789p = aVar3.k(iIntValue);
                return 0;
            case 11:
                scVar.f409790q = aVar3.k(iIntValue);
                return 0;
            case 12:
                scVar.f409791r = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
