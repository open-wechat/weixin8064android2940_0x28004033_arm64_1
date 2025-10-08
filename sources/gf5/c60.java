package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238820d;

    /* renamed from: e, reason: collision with root package name */
    public b60 f238821e;

    /* renamed from: f, reason: collision with root package name */
    public y50 f238822f;

    /* renamed from: g, reason: collision with root package name */
    public a60 f238823g;

    /* renamed from: h, reason: collision with root package name */
    public z50 f238824h;

    /* renamed from: i, reason: collision with root package name */
    public String f238825i;

    /* renamed from: m, reason: collision with root package name */
    public long f238826m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f238827n = new boolean[22];

    static {
        new c60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c60 parseFrom(byte[] bArr) {
        return (c60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) fVar;
        return oy0.f.a(Integer.valueOf(this.f238820d), Integer.valueOf(c60Var.f238820d)) && oy0.f.a(this.f238821e, c60Var.f238821e) && oy0.f.a(this.f238822f, c60Var.f238822f) && oy0.f.a(this.f238823g, c60Var.f238823g) && oy0.f.a(this.f238824h, c60Var.f238824h) && oy0.f.a(this.f238825i, c60Var.f238825i) && oy0.f.a(Long.valueOf(this.f238826m), Long.valueOf(c60Var.f238826m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238827n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238820d);
            }
            b60 b60Var = this.f238821e;
            if (b60Var != null && zArr[2]) {
                aVar.i(2, b60Var.computeSize());
                this.f238821e.writeFields(aVar);
            }
            y50 y50Var = this.f238822f;
            if (y50Var != null && zArr[3]) {
                aVar.i(3, y50Var.computeSize());
                this.f238822f.writeFields(aVar);
            }
            a60 a60Var = this.f238823g;
            if (a60Var != null && zArr[4]) {
                aVar.i(4, a60Var.computeSize());
                this.f238823g.writeFields(aVar);
            }
            z50 z50Var = this.f238824h;
            if (z50Var != null && zArr[5]) {
                aVar.i(5, z50Var.computeSize());
                this.f238824h.writeFields(aVar);
            }
            String str = this.f238825i;
            if (str != null && zArr[20]) {
                aVar.j(20, str);
            }
            if (zArr[21]) {
                aVar.h(21, this.f238826m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238820d) : 0;
            b60 b60Var2 = this.f238821e;
            if (b60Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, b60Var2.computeSize());
            }
            y50 y50Var2 = this.f238822f;
            if (y50Var2 != null && zArr[3]) {
                iE += gl5.a.i(3, y50Var2.computeSize());
            }
            a60 a60Var2 = this.f238823g;
            if (a60Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, a60Var2.computeSize());
            }
            z50 z50Var2 = this.f238824h;
            if (z50Var2 != null && zArr[5]) {
                iE += gl5.a.i(5, z50Var2.computeSize());
            }
            String str2 = this.f238825i;
            if (str2 != null && zArr[20]) {
                iE += gl5.a.j(20, str2);
            }
            return zArr[21] ? iE + gl5.a.h(21, this.f238826m) : iE;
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
        if (iIntValue == 1) {
            this.f238820d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                b60 b60Var3 = new b60();
                if (bArr != null && bArr.length > 0) {
                    b60Var3.parseFrom(bArr);
                }
                this.f238821e = b60Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                y50 y50Var3 = new y50();
                if (bArr2 != null && bArr2.length > 0) {
                    y50Var3.parseFrom(bArr2);
                }
                this.f238822f = y50Var3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                a60 a60Var3 = new a60();
                if (bArr3 != null && bArr3.length > 0) {
                    a60Var3.parseFrom(bArr3);
                }
                this.f238823g = a60Var3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue == 20) {
                this.f238825i = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            }
            if (iIntValue != 21) {
                return -1;
            }
            this.f238826m = aVar3.i(iIntValue);
            zArr[21] = true;
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
            z50 z50Var3 = new z50();
            if (bArr4 != null && bArr4.length > 0) {
                z50Var3.parseFrom(bArr4);
            }
            this.f238824h = z50Var3;
        }
        zArr[5] = true;
        return 0;
    }
}
