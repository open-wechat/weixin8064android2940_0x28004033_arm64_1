package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ob4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406419d;

    /* renamed from: e, reason: collision with root package name */
    public String f406420e;

    /* renamed from: f, reason: collision with root package name */
    public int f406421f;

    /* renamed from: g, reason: collision with root package name */
    public int f406422g;

    /* renamed from: h, reason: collision with root package name */
    public String f406423h;

    /* renamed from: i, reason: collision with root package name */
    public String f406424i;

    /* renamed from: m, reason: collision with root package name */
    public String f406425m;

    /* renamed from: n, reason: collision with root package name */
    public za4 f406426n;

    /* renamed from: o, reason: collision with root package name */
    public lb4 f406427o;

    /* renamed from: p, reason: collision with root package name */
    public nb4 f406428p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ob4)) {
            return false;
        }
        ob4 ob4Var = (ob4) fVar;
        return oy0.f.a(this.f406419d, ob4Var.f406419d) && oy0.f.a(this.f406420e, ob4Var.f406420e) && oy0.f.a(Integer.valueOf(this.f406421f), Integer.valueOf(ob4Var.f406421f)) && oy0.f.a(Integer.valueOf(this.f406422g), Integer.valueOf(ob4Var.f406422g)) && oy0.f.a(this.f406423h, ob4Var.f406423h) && oy0.f.a(this.f406424i, ob4Var.f406424i) && oy0.f.a(this.f406425m, ob4Var.f406425m) && oy0.f.a(this.f406426n, ob4Var.f406426n) && oy0.f.a(this.f406427o, ob4Var.f406427o) && oy0.f.a(this.f406428p, ob4Var.f406428p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406419d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406420e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f406421f);
            aVar.e(4, this.f406422g);
            String str3 = this.f406423h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f406424i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f406425m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            za4 za4Var = this.f406426n;
            if (za4Var != null) {
                aVar.i(8, za4Var.computeSize());
                this.f406426n.writeFields(aVar);
            }
            lb4 lb4Var = this.f406427o;
            if (lb4Var != null) {
                aVar.i(9, lb4Var.computeSize());
                this.f406427o.writeFields(aVar);
            }
            nb4 nb4Var = this.f406428p;
            if (nb4Var != null) {
                aVar.i(10, nb4Var.computeSize());
                this.f406428p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f406419d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f406420e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            int iE = iJ + gl5.a.e(3, this.f406421f) + gl5.a.e(4, this.f406422g);
            String str8 = this.f406423h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f406424i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f406425m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            za4 za4Var2 = this.f406426n;
            if (za4Var2 != null) {
                iE += gl5.a.i(8, za4Var2.computeSize());
            }
            lb4 lb4Var2 = this.f406427o;
            if (lb4Var2 != null) {
                iE += gl5.a.i(9, lb4Var2.computeSize());
            }
            nb4 nb4Var2 = this.f406428p;
            return nb4Var2 != null ? iE + gl5.a.i(10, nb4Var2.computeSize()) : iE;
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
        ob4 ob4Var = (ob4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ob4Var.f406419d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ob4Var.f406420e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ob4Var.f406421f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ob4Var.f406422g = aVar3.g(iIntValue);
                return 0;
            case 5:
                ob4Var.f406423h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ob4Var.f406424i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ob4Var.f406425m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    za4 za4Var3 = new za4();
                    if (bArr != null && bArr.length > 0) {
                        za4Var3.parseFrom(bArr);
                    }
                    ob4Var.f406426n = za4Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    lb4 lb4Var3 = new lb4();
                    if (bArr2 != null && bArr2.length > 0) {
                        lb4Var3.parseFrom(bArr2);
                    }
                    ob4Var.f406427o = lb4Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    nb4 nb4Var3 = new nb4();
                    if (bArr3 != null && bArr3.length > 0) {
                        nb4Var3.parseFrom(bArr3);
                    }
                    ob4Var.f406428p = nb4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
