package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ej0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398226d;

    /* renamed from: e, reason: collision with root package name */
    public String f398227e;

    /* renamed from: f, reason: collision with root package name */
    public int f398228f;

    /* renamed from: g, reason: collision with root package name */
    public int f398229g;

    /* renamed from: h, reason: collision with root package name */
    public String f398230h;

    /* renamed from: i, reason: collision with root package name */
    public String f398231i;

    /* renamed from: m, reason: collision with root package name */
    public String f398232m;

    /* renamed from: n, reason: collision with root package name */
    public String f398233n;

    /* renamed from: o, reason: collision with root package name */
    public String f398234o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ej0)) {
            return false;
        }
        ej0 ej0Var = (ej0) fVar;
        return oy0.f.a(this.BaseRequest, ej0Var.BaseRequest) && oy0.f.a(this.f398226d, ej0Var.f398226d) && oy0.f.a(this.f398227e, ej0Var.f398227e) && oy0.f.a(Integer.valueOf(this.f398228f), Integer.valueOf(ej0Var.f398228f)) && oy0.f.a(Integer.valueOf(this.f398229g), Integer.valueOf(ej0Var.f398229g)) && oy0.f.a(this.f398230h, ej0Var.f398230h) && oy0.f.a(this.f398231i, ej0Var.f398231i) && oy0.f.a(this.f398232m, ej0Var.f398232m) && oy0.f.a(this.f398233n, ej0Var.f398233n) && oy0.f.a(this.f398234o, ej0Var.f398234o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f398226d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398227e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f398228f);
            aVar.e(5, this.f398229g);
            String str3 = this.f398230h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f398231i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f398232m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f398233n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f398234o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str8 = this.f398226d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f398227e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iE = i17 + gl5.a.e(4, this.f398228f) + gl5.a.e(5, this.f398229g);
            String str10 = this.f398230h;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f398231i;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f398232m;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f398233n;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f398234o;
            return str14 != null ? iE + gl5.a.j(10, str14) : iE;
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
        ej0 ej0Var = (ej0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    ej0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ej0Var.f398226d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ej0Var.f398227e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ej0Var.f398228f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ej0Var.f398229g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ej0Var.f398230h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ej0Var.f398231i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ej0Var.f398232m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ej0Var.f398233n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ej0Var.f398234o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
