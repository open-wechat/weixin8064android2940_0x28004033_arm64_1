package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class t45 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410477d;

    /* renamed from: e, reason: collision with root package name */
    public String f410478e;

    /* renamed from: f, reason: collision with root package name */
    public int f410479f;

    /* renamed from: g, reason: collision with root package name */
    public int f410480g;

    /* renamed from: h, reason: collision with root package name */
    public String f410481h;

    /* renamed from: i, reason: collision with root package name */
    public int f410482i;

    /* renamed from: m, reason: collision with root package name */
    public int f410483m;

    /* renamed from: n, reason: collision with root package name */
    public String f410484n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t45)) {
            return false;
        }
        t45 t45Var = (t45) fVar;
        return oy0.f.a(this.BaseRequest, t45Var.BaseRequest) && oy0.f.a(this.f410477d, t45Var.f410477d) && oy0.f.a(this.f410478e, t45Var.f410478e) && oy0.f.a(Integer.valueOf(this.f410479f), Integer.valueOf(t45Var.f410479f)) && oy0.f.a(Integer.valueOf(this.f410480g), Integer.valueOf(t45Var.f410480g)) && oy0.f.a(this.f410481h, t45Var.f410481h) && oy0.f.a(Integer.valueOf(this.f410482i), Integer.valueOf(t45Var.f410482i)) && oy0.f.a(Integer.valueOf(this.f410483m), Integer.valueOf(t45Var.f410483m)) && oy0.f.a(this.f410484n, t45Var.f410484n);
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
            String str = this.f410477d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410478e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f410479f);
            aVar.e(5, this.f410480g);
            String str3 = this.f410481h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f410482i);
            aVar.e(8, this.f410483m);
            String str4 = this.f410484n;
            if (str4 != null) {
                aVar.j(100, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f410477d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f410478e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f410479f) + gl5.a.e(5, this.f410480g);
            String str7 = this.f410481h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iE2 = iE + gl5.a.e(7, this.f410482i) + gl5.a.e(8, this.f410483m);
            String str8 = this.f410484n;
            return str8 != null ? iE2 + gl5.a.j(100, str8) : iE2;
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
        t45 t45Var = (t45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            t45Var.f410484n = aVar3.k(iIntValue);
            return 0;
        }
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
                    t45Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                t45Var.f410477d = aVar3.k(iIntValue);
                return 0;
            case 3:
                t45Var.f410478e = aVar3.k(iIntValue);
                return 0;
            case 4:
                t45Var.f410479f = aVar3.g(iIntValue);
                return 0;
            case 5:
                t45Var.f410480g = aVar3.g(iIntValue);
                return 0;
            case 6:
                t45Var.f410481h = aVar3.k(iIntValue);
                return 0;
            case 7:
                t45Var.f410482i = aVar3.g(iIntValue);
                return 0;
            case 8:
                t45Var.f410483m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
