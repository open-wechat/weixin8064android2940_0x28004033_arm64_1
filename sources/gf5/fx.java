package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class fx extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f240130d;

    /* renamed from: e, reason: collision with root package name */
    public String f240131e;

    /* renamed from: f, reason: collision with root package name */
    public int f240132f;

    /* renamed from: g, reason: collision with root package name */
    public int f240133g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240134h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f240135i;

    /* renamed from: m, reason: collision with root package name */
    public a20 f240136m;

    /* renamed from: n, reason: collision with root package name */
    public nw f240137n;

    /* renamed from: o, reason: collision with root package name */
    public n00 f240138o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f240139p = new boolean[12];

    static {
        new fx();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fx)) {
            return false;
        }
        fx fxVar = (fx) fVar;
        return oy0.f.a(this.BaseRequest, fxVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f240130d), Integer.valueOf(fxVar.f240130d)) && oy0.f.a(this.f240131e, fxVar.f240131e) && oy0.f.a(Integer.valueOf(this.f240132f), Integer.valueOf(fxVar.f240132f)) && oy0.f.a(Integer.valueOf(this.f240133g), Integer.valueOf(fxVar.f240133g)) && oy0.f.a(this.f240134h, fxVar.f240134h) && oy0.f.a(Boolean.valueOf(this.f240135i), Boolean.valueOf(fxVar.f240135i)) && oy0.f.a(this.f240136m, fxVar.f240136m) && oy0.f.a(this.f240137n, fxVar.f240137n) && oy0.f.a(this.f240138o, fxVar.f240138o);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f240139p[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fx();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f240139p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240130d);
            }
            String str = this.f240131e;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.e(5, this.f240132f);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240133g);
            }
            com.tencent.mm.protobuf.g gVar = this.f240134h;
            if (gVar != null && zArr[7]) {
                aVar.b(7, gVar);
            }
            if (zArr[8]) {
                aVar.a(8, this.f240135i);
            }
            a20 a20Var = this.f240136m;
            if (a20Var != null && zArr[9]) {
                aVar.i(9, a20Var.computeSize());
                this.f240136m.writeFields(aVar);
            }
            nw nwVar = this.f240137n;
            if (nwVar != null && zArr[10]) {
                aVar.i(10, nwVar.computeSize());
                this.f240137n.writeFields(aVar);
            }
            n00 n00Var = this.f240138o;
            if (n00Var != null && zArr[11]) {
                aVar.i(11, n00Var.computeSize());
                this.f240138o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[3]) {
                i17 += gl5.a.e(3, this.f240130d);
            }
            String str2 = this.f240131e;
            if (str2 != null && zArr[4]) {
                i17 += gl5.a.j(4, str2);
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f240132f);
            }
            if (zArr[6]) {
                i17 += gl5.a.e(6, this.f240133g);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240134h;
            if (gVar2 != null && zArr[7]) {
                i17 += gl5.a.b(7, gVar2);
            }
            if (zArr[8]) {
                i17 += gl5.a.a(8, this.f240135i);
            }
            a20 a20Var2 = this.f240136m;
            if (a20Var2 != null && zArr[9]) {
                i17 += gl5.a.i(9, a20Var2.computeSize());
            }
            nw nwVar2 = this.f240137n;
            if (nwVar2 != null && zArr[10]) {
                i17 += gl5.a.i(10, nwVar2.computeSize());
            }
            n00 n00Var2 = this.f240138o;
            return (n00Var2 == null || !zArr[11]) ? i17 : i17 + gl5.a.i(11, n00Var2.computeSize());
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
            default:
                return -1;
            case 3:
                this.f240130d = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240131e = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240132f = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240133g = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240134h = aVar3.d(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240135i = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    a20 a20Var3 = new a20();
                    if (bArr2 != null && bArr2.length > 0) {
                        a20Var3.parseFrom(bArr2);
                    }
                    this.f240136m = a20Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nw nwVar3 = new nw();
                    if (bArr3 != null && bArr3.length > 0) {
                        nwVar3.parseFrom(bArr3);
                    }
                    this.f240137n = nwVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    n00 n00Var3 = new n00();
                    if (bArr4 != null && bArr4.length > 0) {
                        n00Var3.parseFrom(bArr4);
                    }
                    this.f240138o = n00Var3;
                }
                zArr[11] = true;
                return 0;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (fx) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f240139p[1] = true;
        return this;
    }
}
