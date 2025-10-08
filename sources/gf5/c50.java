package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes4.dex */
public class c50 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f238801d;

    /* renamed from: e, reason: collision with root package name */
    public String f238802e;

    /* renamed from: f, reason: collision with root package name */
    public u4 f238803f;

    /* renamed from: g, reason: collision with root package name */
    public String f238804g;

    /* renamed from: h, reason: collision with root package name */
    public b50 f238805h;

    /* renamed from: i, reason: collision with root package name */
    public String f238806i;

    /* renamed from: m, reason: collision with root package name */
    public int f238807m;

    /* renamed from: n, reason: collision with root package name */
    public long f238808n;

    /* renamed from: o, reason: collision with root package name */
    public int f238809o;

    /* renamed from: p, reason: collision with root package name */
    public int f238810p;

    /* renamed from: q, reason: collision with root package name */
    public long f238811q;

    /* renamed from: r, reason: collision with root package name */
    public int f238812r;

    /* renamed from: s, reason: collision with root package name */
    public int f238813s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f238814t = new boolean[15];

    static {
        new c50();
    }

    public c50 b(int i16) {
        this.f238807m = i16;
        this.f238814t[8] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c50)) {
            return false;
        }
        c50 c50Var = (c50) fVar;
        return oy0.f.a(this.BaseRequest, c50Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f238801d), Long.valueOf(c50Var.f238801d)) && oy0.f.a(this.f238802e, c50Var.f238802e) && oy0.f.a(this.f238803f, c50Var.f238803f) && oy0.f.a(this.f238804g, c50Var.f238804g) && oy0.f.a(this.f238805h, c50Var.f238805h) && oy0.f.a(this.f238806i, c50Var.f238806i) && oy0.f.a(Integer.valueOf(this.f238807m), Integer.valueOf(c50Var.f238807m)) && oy0.f.a(Long.valueOf(this.f238808n), Long.valueOf(c50Var.f238808n)) && oy0.f.a(Integer.valueOf(this.f238809o), Integer.valueOf(c50Var.f238809o)) && oy0.f.a(Integer.valueOf(this.f238810p), Integer.valueOf(c50Var.f238810p)) && oy0.f.a(Long.valueOf(this.f238811q), Long.valueOf(c50Var.f238811q)) && oy0.f.a(Integer.valueOf(this.f238812r), Integer.valueOf(c50Var.f238812r)) && oy0.f.a(Integer.valueOf(this.f238813s), Integer.valueOf(c50Var.f238813s));
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f238814t[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238814t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238801d);
            }
            String str = this.f238802e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            u4 u4Var = this.f238803f;
            if (u4Var != null && zArr[4]) {
                aVar.i(4, u4Var.computeSize());
                this.f238803f.writeFields(aVar);
            }
            String str2 = this.f238804g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            b50 b50Var = this.f238805h;
            if (b50Var != null && zArr[6]) {
                aVar.i(6, b50Var.computeSize());
                this.f238805h.writeFields(aVar);
            }
            String str3 = this.f238806i;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            if (zArr[8]) {
                aVar.e(8, this.f238807m);
            }
            if (zArr[9]) {
                aVar.h(9, this.f238808n);
            }
            if (zArr[10]) {
                aVar.e(10, this.f238809o);
            }
            if (zArr[11]) {
                aVar.e(11, this.f238810p);
            }
            if (zArr[12]) {
                aVar.h(12, this.f238811q);
            }
            if (zArr[13]) {
                aVar.e(13, this.f238812r);
            }
            if (!zArr[14]) {
                return 0;
            }
            aVar.e(14, this.f238813s);
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 == null || !zArr[1]) ? 0 : gl5.a.i(1, jdVar2.computeSize()) + 0;
            if (zArr[2]) {
                i17 += gl5.a.h(2, this.f238801d);
            }
            String str4 = this.f238802e;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            u4 u4Var2 = this.f238803f;
            if (u4Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, u4Var2.computeSize());
            }
            String str5 = this.f238804g;
            if (str5 != null && zArr[5]) {
                i17 += gl5.a.j(5, str5);
            }
            b50 b50Var2 = this.f238805h;
            if (b50Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, b50Var2.computeSize());
            }
            String str6 = this.f238806i;
            if (str6 != null && zArr[7]) {
                i17 += gl5.a.j(7, str6);
            }
            if (zArr[8]) {
                i17 += gl5.a.e(8, this.f238807m);
            }
            if (zArr[9]) {
                i17 += gl5.a.h(9, this.f238808n);
            }
            if (zArr[10]) {
                i17 += gl5.a.e(10, this.f238809o);
            }
            if (zArr[11]) {
                i17 += gl5.a.e(11, this.f238810p);
            }
            if (zArr[12]) {
                i17 += gl5.a.h(12, this.f238811q);
            }
            if (zArr[13]) {
                i17 += gl5.a.e(13, this.f238812r);
            }
            return zArr[14] ? i17 + gl5.a.e(14, this.f238813s) : i17;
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
                this.f238801d = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238802e = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    u4 u4Var3 = new u4();
                    if (bArr2 != null && bArr2.length > 0) {
                        u4Var3.parseFrom(bArr2);
                    }
                    this.f238803f = u4Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f238804g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    b50 b50Var3 = new b50();
                    if (bArr3 != null && bArr3.length > 0) {
                        b50Var3.parseFrom(bArr3);
                    }
                    this.f238805h = b50Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f238806i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238807m = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238808n = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238809o = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238810p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238811q = aVar3.i(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238812r = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f238813s = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (c50) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f238814t[1] = true;
        return this;
    }
}
