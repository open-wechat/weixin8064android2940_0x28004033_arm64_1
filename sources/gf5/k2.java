package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c2 f241492d;

    /* renamed from: e, reason: collision with root package name */
    public String f241493e;

    /* renamed from: f, reason: collision with root package name */
    public String f241494f;

    /* renamed from: g, reason: collision with root package name */
    public n2 f241495g;

    /* renamed from: h, reason: collision with root package name */
    public String f241496h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f241497i = new boolean[7];

    static {
        new k2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k2 parseFrom(byte[] bArr) {
        return (k2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) fVar;
        return oy0.f.a(this.f241492d, k2Var.f241492d) && oy0.f.a(this.f241493e, k2Var.f241493e) && oy0.f.a(this.f241494f, k2Var.f241494f) && oy0.f.a(this.f241495g, k2Var.f241495g) && oy0.f.a(this.f241496h, k2Var.f241496h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f241497i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c2 c2Var = this.f241492d;
            if (c2Var != null && zArr[2]) {
                aVar.i(2, c2Var.computeSize());
                this.f241492d.writeFields(aVar);
            }
            String str = this.f241493e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f241494f;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            n2 n2Var = this.f241495g;
            if (n2Var != null && zArr[5]) {
                aVar.i(5, n2Var.computeSize());
                this.f241495g.writeFields(aVar);
            }
            String str3 = this.f241496h;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            c2 c2Var2 = this.f241492d;
            if (c2Var2 != null && zArr[2]) {
                i17 = 0 + gl5.a.i(2, c2Var2.computeSize());
            }
            String str4 = this.f241493e;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f241494f;
            if (str5 != null && zArr[4]) {
                i17 += gl5.a.j(4, str5);
            }
            n2 n2Var2 = this.f241495g;
            if (n2Var2 != null && zArr[5]) {
                i17 += gl5.a.i(5, n2Var2.computeSize());
            }
            String str6 = this.f241496h;
            return (str6 == null || !zArr[6]) ? i17 : i17 + gl5.a.j(6, str6);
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
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                c2 c2Var3 = new c2();
                if (bArr != null && bArr.length > 0) {
                    c2Var3.parseFrom(bArr);
                }
                this.f241492d = c2Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241493e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241494f = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue != 6) {
                return -1;
            }
            this.f241496h = aVar3.k(iIntValue);
            zArr[6] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            n2 n2Var3 = new n2();
            if (bArr2 != null && bArr2.length > 0) {
                n2Var3.parseFrom(bArr2);
            }
            this.f241495g = n2Var3;
        }
        zArr[5] = true;
        return 0;
    }
}
