package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public s10 f244481d;

    /* renamed from: f */
    public q10 f244483f;

    /* renamed from: g */
    public boolean f244484g;

    /* renamed from: e */
    public final LinkedList f244482e = new LinkedList();

    /* renamed from: h */
    public final boolean[] f244485h = new boolean[5];

    static {
        new t10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public t10 parseFrom(byte[] bArr) {
        return (t10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t10)) {
            return false;
        }
        t10 t10Var = (t10) fVar;
        return oy0.f.a(this.f244481d, t10Var.f244481d) && oy0.f.a(this.f244482e, t10Var.f244482e) && oy0.f.a(this.f244483f, t10Var.f244483f) && oy0.f.a(Boolean.valueOf(this.f244484g), Boolean.valueOf(t10Var.f244484g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244482e;
        boolean[] zArr = this.f244485h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s10 s10Var = this.f244481d;
            if (s10Var != null && zArr[1]) {
                aVar.i(1, s10Var.computeSize());
                this.f244481d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            q10 q10Var = this.f244483f;
            if (q10Var != null && zArr[3]) {
                aVar.i(3, q10Var.computeSize());
                this.f244483f.writeFields(aVar);
            }
            if (zArr[4]) {
                aVar.a(4, this.f244484g);
            }
            return 0;
        }
        if (i16 == 1) {
            s10 s10Var2 = this.f244481d;
            if (s10Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, s10Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            q10 q10Var2 = this.f244483f;
            if (q10Var2 != null && zArr[3]) {
                iG += gl5.a.i(3, q10Var2.computeSize());
            }
            return zArr[4] ? iG + gl5.a.a(4, this.f244484g) : iG;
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                s10 s10Var3 = new s10();
                if (bArr != null && bArr.length > 0) {
                    s10Var3.parseFrom(bArr);
                }
                this.f244481d = s10Var3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                r10 r10Var = new r10();
                if (bArr2 != null && bArr2.length > 0) {
                    r10Var.parseFrom(bArr2);
                }
                linkedList.add(r10Var);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f244484g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            q10 q10Var3 = new q10();
            if (bArr3 != null && bArr3.length > 0) {
                q10Var3.parseFrom(bArr3);
            }
            this.f244483f = q10Var3;
        }
        zArr[3] = true;
        return 0;
    }
}
