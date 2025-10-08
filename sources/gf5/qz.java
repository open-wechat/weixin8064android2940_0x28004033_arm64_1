package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class qz extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f243822d;

    /* renamed from: e, reason: collision with root package name */
    public String f243823e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f243824f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f243825g;

    /* renamed from: h, reason: collision with root package name */
    public int f243826h;

    /* renamed from: i, reason: collision with root package name */
    public kw f243827i;

    /* renamed from: m, reason: collision with root package name */
    public String f243828m;

    /* renamed from: n, reason: collision with root package name */
    public long f243829n;

    /* renamed from: o, reason: collision with root package name */
    public String f243830o;

    /* renamed from: p, reason: collision with root package name */
    public int f243831p;

    /* renamed from: q, reason: collision with root package name */
    public int f243832q;

    /* renamed from: r, reason: collision with root package name */
    public j20 f243833r;

    /* renamed from: s, reason: collision with root package name */
    public String f243834s;

    /* renamed from: t, reason: collision with root package name */
    public z20 f243835t;

    /* renamed from: u, reason: collision with root package name */
    public n00 f243836u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f243837v = new boolean[17];

    static {
        new qz();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qz)) {
            return false;
        }
        qz qzVar = (qz) fVar;
        return oy0.f.a(this.BaseRequest, qzVar.BaseRequest) && oy0.f.a(this.f243822d, qzVar.f243822d) && oy0.f.a(this.f243823e, qzVar.f243823e) && oy0.f.a(Boolean.valueOf(this.f243824f), Boolean.valueOf(qzVar.f243824f)) && oy0.f.a(Boolean.valueOf(this.f243825g), Boolean.valueOf(qzVar.f243825g)) && oy0.f.a(Integer.valueOf(this.f243826h), Integer.valueOf(qzVar.f243826h)) && oy0.f.a(this.f243827i, qzVar.f243827i) && oy0.f.a(this.f243828m, qzVar.f243828m) && oy0.f.a(Long.valueOf(this.f243829n), Long.valueOf(qzVar.f243829n)) && oy0.f.a(this.f243830o, qzVar.f243830o) && oy0.f.a(Integer.valueOf(this.f243831p), Integer.valueOf(qzVar.f243831p)) && oy0.f.a(Integer.valueOf(this.f243832q), Integer.valueOf(qzVar.f243832q)) && oy0.f.a(this.f243833r, qzVar.f243833r) && oy0.f.a(this.f243834s, qzVar.f243834s) && oy0.f.a(this.f243835t, qzVar.f243835t) && oy0.f.a(this.f243836u, qzVar.f243836u);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f243837v[1] ? this.BaseRequest : new wq4.jd();
    }

    public String getListenId() {
        return this.f243837v[2] ? this.f243822d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f243837v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f243822d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243823e;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[3]) {
                aVar.a(3, this.f243824f);
            }
            if (zArr[5]) {
                aVar.a(5, this.f243825g);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243826h);
            }
            kw kwVar = this.f243827i;
            if (kwVar != null && zArr[7]) {
                aVar.i(7, kwVar.computeSize());
                this.f243827i.writeFields(aVar);
            }
            String str3 = this.f243828m;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            if (zArr[9]) {
                aVar.h(9, this.f243829n);
            }
            String str4 = this.f243830o;
            if (str4 != null && zArr[10]) {
                aVar.j(10, str4);
            }
            if (zArr[11]) {
                aVar.e(11, this.f243831p);
            }
            if (zArr[12]) {
                aVar.e(12, this.f243832q);
            }
            j20 j20Var = this.f243833r;
            if (j20Var != null && zArr[13]) {
                aVar.i(13, j20Var.computeSize());
                this.f243833r.writeFields(aVar);
            }
            String str5 = this.f243834s;
            if (str5 != null && zArr[14]) {
                aVar.j(14, str5);
            }
            z20 z20Var = this.f243835t;
            if (z20Var != null && zArr[15]) {
                aVar.i(15, z20Var.computeSize());
                this.f243835t.writeFields(aVar);
            }
            n00 n00Var = this.f243836u;
            if (n00Var != null && zArr[16]) {
                aVar.i(16, n00Var.computeSize());
                this.f243836u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, jdVar2.computeSize()) + 0;
            }
            String str6 = this.f243822d;
            if (str6 != null && zArr[2]) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f243823e;
            if (str7 != null && zArr[4]) {
                i17 += gl5.a.j(4, str7);
            }
            if (zArr[3]) {
                i17 += gl5.a.a(3, this.f243824f);
            }
            if (zArr[5]) {
                i17 += gl5.a.a(5, this.f243825g);
            }
            if (zArr[6]) {
                i17 += gl5.a.e(6, this.f243826h);
            }
            kw kwVar2 = this.f243827i;
            if (kwVar2 != null && zArr[7]) {
                i17 += gl5.a.i(7, kwVar2.computeSize());
            }
            String str8 = this.f243828m;
            if (str8 != null && zArr[8]) {
                i17 += gl5.a.j(8, str8);
            }
            if (zArr[9]) {
                i17 += gl5.a.h(9, this.f243829n);
            }
            String str9 = this.f243830o;
            if (str9 != null && zArr[10]) {
                i17 += gl5.a.j(10, str9);
            }
            if (zArr[11]) {
                i17 += gl5.a.e(11, this.f243831p);
            }
            if (zArr[12]) {
                i17 += gl5.a.e(12, this.f243832q);
            }
            j20 j20Var2 = this.f243833r;
            if (j20Var2 != null && zArr[13]) {
                i17 += gl5.a.i(13, j20Var2.computeSize());
            }
            String str10 = this.f243834s;
            if (str10 != null && zArr[14]) {
                i17 += gl5.a.j(14, str10);
            }
            z20 z20Var2 = this.f243835t;
            if (z20Var2 != null && zArr[15]) {
                i17 += gl5.a.i(15, z20Var2.computeSize());
            }
            n00 n00Var2 = this.f243836u;
            return (n00Var2 == null || !zArr[16]) ? i17 : i17 + gl5.a.i(16, n00Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f243822d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243824f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243823e = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243825g = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243826h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kw kwVar3 = new kw();
                    if (bArr2 != null && bArr2.length > 0) {
                        kwVar3.parseFrom(bArr2);
                    }
                    this.f243827i = kwVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f243828m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243829n = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243830o = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f243831p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243832q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    j20 j20Var3 = new j20();
                    if (bArr3 != null && bArr3.length > 0) {
                        j20Var3.parseFrom(bArr3);
                    }
                    this.f243833r = j20Var3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                this.f243834s = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    z20 z20Var3 = new z20();
                    if (bArr4 != null && bArr4.length > 0) {
                        z20Var3.parseFrom(bArr4);
                    }
                    this.f243835t = z20Var3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    n00 n00Var3 = new n00();
                    if (bArr5 != null && bArr5.length > 0) {
                        n00Var3.parseFrom(bArr5);
                    }
                    this.f243836u = n00Var3;
                }
                zArr[16] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (qz) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f243837v[1] = true;
        return this;
    }
}
