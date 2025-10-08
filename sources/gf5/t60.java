package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244537d;

    /* renamed from: e, reason: collision with root package name */
    public x5 f244538e;

    /* renamed from: f, reason: collision with root package name */
    public String f244539f;

    /* renamed from: g, reason: collision with root package name */
    public int f244540g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244541h = new boolean[5];

    static {
        new t60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t60 parseFrom(byte[] bArr) {
        return (t60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t60)) {
            return false;
        }
        t60 t60Var = (t60) fVar;
        return oy0.f.a(this.f244537d, t60Var.f244537d) && oy0.f.a(this.f244538e, t60Var.f244538e) && oy0.f.a(this.f244539f, t60Var.f244539f) && oy0.f.a(Integer.valueOf(this.f244540g), Integer.valueOf(t60Var.f244540g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244541h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244537d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            x5 x5Var = this.f244538e;
            if (x5Var != null && zArr[2]) {
                aVar.i(2, x5Var.computeSize());
                this.f244538e.writeFields(aVar);
            }
            String str2 = this.f244539f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244540g);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244537d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            x5 x5Var2 = this.f244538e;
            if (x5Var2 != null && zArr[2]) {
                iJ += gl5.a.i(2, x5Var2.computeSize());
            }
            String str4 = this.f244539f;
            if (str4 != null && zArr[3]) {
                iJ += gl5.a.j(3, str4);
            }
            return zArr[4] ? iJ + gl5.a.e(4, this.f244540g) : iJ;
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
            this.f244537d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f244539f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f244540g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            x5 x5Var3 = new x5();
            if (bArr != null && bArr.length > 0) {
                x5Var3.parseFrom(bArr);
            }
            this.f244538e = x5Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
