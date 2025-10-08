package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes8.dex */
public class l1 extends df5 {

    /* renamed from: d */
    public int f241810d;

    /* renamed from: f */
    public String f241812f;

    /* renamed from: g */
    public String f241813g;

    /* renamed from: h */
    public int f241814h;

    /* renamed from: i */
    public long f241815i;

    /* renamed from: m */
    public String f241816m;

    /* renamed from: n */
    public String f241817n;

    /* renamed from: e */
    public LinkedList f241811e = new LinkedList();

    /* renamed from: o */
    public final boolean[] f241818o = new boolean[10];

    static {
        new l1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public l1 parseFrom(byte[] bArr) {
        return (l1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) fVar;
        return oy0.f.a(this.BaseRequest, l1Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f241810d), Integer.valueOf(l1Var.f241810d)) && oy0.f.a(this.f241811e, l1Var.f241811e) && oy0.f.a(this.f241812f, l1Var.f241812f) && oy0.f.a(this.f241813g, l1Var.f241813g) && oy0.f.a(Integer.valueOf(this.f241814h), Integer.valueOf(l1Var.f241814h)) && oy0.f.a(Long.valueOf(this.f241815i), Long.valueOf(l1Var.f241815i)) && oy0.f.a(this.f241816m, l1Var.f241816m) && oy0.f.a(this.f241817n, l1Var.f241817n);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f241818o[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f241818o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241810d);
            }
            aVar.g(3, 8, this.f241811e);
            String str = this.f241812f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f241813g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241814h);
            }
            if (zArr[7]) {
                aVar.h(7, this.f241815i);
            }
            String str3 = this.f241816m;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            String str4 = this.f241817n;
            if (str4 != null && zArr[9]) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241810d);
            }
            int iG = iE + gl5.a.g(3, 8, this.f241811e);
            String str5 = this.f241812f;
            if (str5 != null && zArr[4]) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f241813g;
            if (str6 != null && zArr[5]) {
                iG += gl5.a.j(5, str6);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f241814h);
            }
            if (zArr[7]) {
                iG += gl5.a.h(7, this.f241815i);
            }
            String str7 = this.f241816m;
            if (str7 != null && zArr[8]) {
                iG += gl5.a.j(8, str7);
            }
            String str8 = this.f241817n;
            return (str8 == null || !zArr[9]) ? iG : iG + gl5.a.j(9, str8);
        }
        if (i16 == 2) {
            this.f241811e.clear();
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f241810d = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    k3 k3Var = new k3();
                    if (bArr2 != null && bArr2.length > 0) {
                        k3Var.parseFrom(bArr2);
                    }
                    this.f241811e.add(k3Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f241812f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241813g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241814h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241815i = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241816m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241817n = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f241818o[1] = true;
        return this;
    }
}
