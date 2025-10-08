package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class w13 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413059d;

    /* renamed from: e, reason: collision with root package name */
    public int f413060e;

    /* renamed from: f, reason: collision with root package name */
    public String f413061f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f413062g;

    /* renamed from: h, reason: collision with root package name */
    public int f413063h;

    /* renamed from: i, reason: collision with root package name */
    public String f413064i;

    /* renamed from: m, reason: collision with root package name */
    public String f413065m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413066n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413067o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w13)) {
            return false;
        }
        w13 w13Var = (w13) fVar;
        return oy0.f.a(this.BaseRequest, w13Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f413059d), Integer.valueOf(w13Var.f413059d)) && oy0.f.a(Integer.valueOf(this.f413060e), Integer.valueOf(w13Var.f413060e)) && oy0.f.a(this.f413061f, w13Var.f413061f) && oy0.f.a(this.f413062g, w13Var.f413062g) && oy0.f.a(Integer.valueOf(this.f413063h), Integer.valueOf(w13Var.f413063h)) && oy0.f.a(this.f413064i, w13Var.f413064i) && oy0.f.a(this.f413065m, w13Var.f413065m) && oy0.f.a(this.f413066n, w13Var.f413066n) && oy0.f.a(this.f413067o, w13Var.f413067o);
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
            aVar.e(2, this.f413059d);
            aVar.e(3, this.f413060e);
            String str = this.f413061f;
            if (str != null) {
                aVar.j(4, str);
            }
            nh5 nh5Var = this.f413062g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f413062g.writeFields(aVar);
            }
            aVar.e(6, this.f413063h);
            String str2 = this.f413064i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f413065m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f413066n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413067o;
            if (gVar2 != null) {
                aVar.b(10, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413059d) + gl5.a.e(3, this.f413060e);
            String str4 = this.f413061f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            nh5 nh5Var2 = this.f413062g;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(5, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f413063h);
            String str5 = this.f413064i;
            if (str5 != null) {
                iE += gl5.a.j(7, str5);
            }
            String str6 = this.f413065m;
            if (str6 != null) {
                iE += gl5.a.j(8, str6);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f413066n;
            if (gVar3 != null) {
                iE += gl5.a.b(9, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f413067o;
            return gVar4 != null ? iE + gl5.a.b(10, gVar4) : iE;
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
        w13 w13Var = (w13) objArr[1];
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
                    w13Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                w13Var.f413059d = aVar3.g(iIntValue);
                return 0;
            case 3:
                w13Var.f413060e = aVar3.g(iIntValue);
                return 0;
            case 4:
                w13Var.f413061f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    w13Var.f413062g = nh5Var3;
                }
                return 0;
            case 6:
                w13Var.f413063h = aVar3.g(iIntValue);
                return 0;
            case 7:
                w13Var.f413064i = aVar3.k(iIntValue);
                return 0;
            case 8:
                w13Var.f413065m = aVar3.k(iIntValue);
                return 0;
            case 9:
                w13Var.f413066n = aVar3.d(iIntValue);
                return 0;
            case 10:
                w13Var.f413067o = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
