package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246487d;

    /* renamed from: e, reason: collision with root package name */
    public int f246488e;

    /* renamed from: f, reason: collision with root package name */
    public String f246489f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f246490g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f246491h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f246492i;

    /* renamed from: m, reason: collision with root package name */
    public a20 f246493m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f246494n = new boolean[14];

    static {
        new yy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public yy parseFrom(byte[] bArr) {
        return (yy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yy)) {
            return false;
        }
        yy yyVar = (yy) fVar;
        return oy0.f.a(this.f246487d, yyVar.f246487d) && oy0.f.a(Integer.valueOf(this.f246488e), Integer.valueOf(yyVar.f246488e)) && oy0.f.a(this.f246489f, yyVar.f246489f) && oy0.f.a(Boolean.valueOf(this.f246490g), Boolean.valueOf(yyVar.f246490g)) && oy0.f.a(Boolean.valueOf(this.f246491h), Boolean.valueOf(yyVar.f246491h)) && oy0.f.a(Boolean.valueOf(this.f246492i), Boolean.valueOf(yyVar.f246492i)) && oy0.f.a(this.f246493m, yyVar.f246493m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f246494n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246487d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246488e);
            }
            String str2 = this.f246489f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[5]) {
                aVar.a(5, this.f246490g);
            }
            if (zArr[11]) {
                aVar.a(11, this.f246491h);
            }
            if (zArr[12]) {
                aVar.a(12, this.f246492i);
            }
            a20 a20Var = this.f246493m;
            if (a20Var != null && zArr[13]) {
                aVar.i(13, a20Var.computeSize());
                this.f246493m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f246487d;
            if (str3 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f246488e);
            }
            String str4 = this.f246489f;
            if (str4 != null && zArr[3]) {
                iA += gl5.a.j(3, str4);
            }
            if (zArr[5]) {
                iA += gl5.a.a(5, this.f246490g);
            }
            if (zArr[11]) {
                iA += gl5.a.a(11, this.f246491h);
            }
            if (zArr[12]) {
                iA += gl5.a.a(12, this.f246492i);
            }
            a20 a20Var2 = this.f246493m;
            return (a20Var2 == null || !zArr[13]) ? iA : iA + gl5.a.i(13, a20Var2.computeSize());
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
            this.f246487d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246488e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246489f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 5) {
            this.f246490g = aVar3.c(iIntValue);
            zArr[5] = true;
            return 0;
        }
        switch (iIntValue) {
            case 11:
                this.f246491h = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f246492i = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    a20 a20Var3 = new a20();
                    if (bArr != null && bArr.length > 0) {
                        a20Var3.parseFrom(bArr);
                    }
                    this.f246493m = a20Var3;
                }
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
