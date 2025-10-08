package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f238815d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f238816e;

    /* renamed from: f */
    public b6 f238817f;

    /* renamed from: g */
    public a6 f238818g;

    /* renamed from: h */
    public final boolean[] f238819h = new boolean[5];

    static {
        new c6();
    }

    public a6 b() {
        return this.f238819h[4] ? this.f238818g : new a6();
    }

    public b6 c() {
        return this.f238819h[3] ? this.f238817f : new b6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) fVar;
        return oy0.f.a(this.f238815d, c6Var.f238815d) && oy0.f.a(this.f238816e, c6Var.f238816e) && oy0.f.a(this.f238817f, c6Var.f238817f) && oy0.f.a(this.f238818g, c6Var.f238818g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238819h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238815d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f238816e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            b6 b6Var = this.f238817f;
            if (b6Var != null && zArr[3]) {
                aVar.i(3, b6Var.computeSize());
                this.f238817f.writeFields(aVar);
            }
            a6 a6Var = this.f238818g;
            if (a6Var != null && zArr[4]) {
                aVar.i(4, a6Var.computeSize());
                this.f238818g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f238815d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238816e;
            if (gVar2 != null && zArr[2]) {
                i17 += gl5.a.b(2, gVar2);
            }
            b6 b6Var2 = this.f238817f;
            if (b6Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, b6Var2.computeSize());
            }
            a6 a6Var2 = this.f238818g;
            return (a6Var2 == null || !zArr[4]) ? i17 : i17 + gl5.a.i(4, a6Var2.computeSize());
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
            this.f238815d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238816e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                b6 b6Var3 = new b6();
                if (bArr != null && bArr.length > 0) {
                    b6Var3.parseFrom(bArr);
                }
                this.f238817f = b6Var3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            a6 a6Var3 = new a6();
            if (bArr2 != null && bArr2.length > 0) {
                a6Var3.parseFrom(bArr2);
            }
            this.f238818g = a6Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (c6) super.parseFrom(bArr);
    }
}
