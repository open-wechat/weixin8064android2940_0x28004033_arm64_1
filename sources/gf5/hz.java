package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class hz extends df5 {

    /* renamed from: e, reason: collision with root package name */
    public int f240817e;

    /* renamed from: f, reason: collision with root package name */
    public d10 f240818f;

    /* renamed from: g, reason: collision with root package name */
    public int f240819g;

    /* renamed from: h, reason: collision with root package name */
    public String f240820h;

    /* renamed from: i, reason: collision with root package name */
    public int f240821i;

    /* renamed from: m, reason: collision with root package name */
    public fz f240822m;

    /* renamed from: n, reason: collision with root package name */
    public a20 f240823n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f240824o;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f240816d = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f240825p = new boolean[11];

    static {
        new hz();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hz)) {
            return false;
        }
        hz hzVar = (hz) fVar;
        return oy0.f.a(this.BaseRequest, hzVar.BaseRequest) && oy0.f.a(this.f240816d, hzVar.f240816d) && oy0.f.a(Integer.valueOf(this.f240817e), Integer.valueOf(hzVar.f240817e)) && oy0.f.a(this.f240818f, hzVar.f240818f) && oy0.f.a(Integer.valueOf(this.f240819g), Integer.valueOf(hzVar.f240819g)) && oy0.f.a(this.f240820h, hzVar.f240820h) && oy0.f.a(Integer.valueOf(this.f240821i), Integer.valueOf(hzVar.f240821i)) && oy0.f.a(this.f240822m, hzVar.f240822m) && oy0.f.a(this.f240823n, hzVar.f240823n) && oy0.f.a(Boolean.valueOf(this.f240824o), Boolean.valueOf(hzVar.f240824o));
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f240825p[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240816d;
        int i17 = 0;
        boolean[] zArr = this.f240825p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            if (zArr[3]) {
                aVar.e(3, this.f240817e);
            }
            d10 d10Var = this.f240818f;
            if (d10Var != null && zArr[4]) {
                aVar.i(4, d10Var.computeSize());
                this.f240818f.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240819g);
            }
            String str = this.f240820h;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240821i);
            }
            fz fzVar = this.f240822m;
            if (fzVar != null && zArr[8]) {
                aVar.i(8, fzVar.computeSize());
                this.f240822m.writeFields(aVar);
            }
            a20 a20Var = this.f240823n;
            if (a20Var != null && zArr[9]) {
                aVar.i(9, a20Var.computeSize());
                this.f240823n.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.a(10, this.f240824o);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 1, linkedList);
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f240817e);
            }
            d10 d10Var2 = this.f240818f;
            if (d10Var2 != null && zArr[4]) {
                iG += gl5.a.i(4, d10Var2.computeSize());
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f240819g);
            }
            String str2 = this.f240820h;
            if (str2 != null && zArr[6]) {
                iG += gl5.a.j(6, str2);
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f240821i);
            }
            fz fzVar2 = this.f240822m;
            if (fzVar2 != null && zArr[8]) {
                iG += gl5.a.i(8, fzVar2.computeSize());
            }
            a20 a20Var2 = this.f240823n;
            if (a20Var2 != null && zArr[9]) {
                iG += gl5.a.i(9, a20Var2.computeSize());
            }
            return zArr[10] ? iG + gl5.a.a(10, this.f240824o) : iG;
        }
        if (i16 == 2) {
            linkedList.clear();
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
                linkedList.add(aVar3.k(iIntValue));
                zArr[2] = true;
                return 0;
            case 3:
                this.f240817e = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    d10 d10Var3 = new d10();
                    if (bArr2 != null && bArr2.length > 0) {
                        d10Var3.parseFrom(bArr2);
                    }
                    this.f240818f = d10Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f240819g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240820h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240821i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    fz fzVar3 = new fz();
                    if (bArr3 != null && bArr3.length > 0) {
                        fzVar3.parseFrom(bArr3);
                    }
                    this.f240822m = fzVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    a20 a20Var3 = new a20();
                    if (bArr4 != null && bArr4.length > 0) {
                        a20Var3.parseFrom(bArr4);
                    }
                    this.f240823n = a20Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f240824o = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (hz) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f240825p[1] = true;
        return this;
    }
}
