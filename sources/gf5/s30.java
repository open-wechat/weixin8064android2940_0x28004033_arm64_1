package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244151d;

    /* renamed from: e, reason: collision with root package name */
    public int f244152e;

    /* renamed from: f, reason: collision with root package name */
    public String f244153f;

    /* renamed from: g, reason: collision with root package name */
    public l30 f244154g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244155h = new boolean[5];

    static {
        new s30();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s30)) {
            return false;
        }
        s30 s30Var = (s30) fVar;
        return oy0.f.a(this.f244151d, s30Var.f244151d) && oy0.f.a(Integer.valueOf(this.f244152e), Integer.valueOf(s30Var.f244152e)) && oy0.f.a(this.f244153f, s30Var.f244153f) && oy0.f.a(this.f244154g, s30Var.f244154g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244155h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244151d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244152e);
            }
            String str2 = this.f244153f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            l30 l30Var = this.f244154g;
            if (l30Var != null && zArr[4]) {
                aVar.i(4, l30Var.computeSize());
                this.f244154g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244151d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iJ += gl5.a.e(2, this.f244152e);
            }
            String str4 = this.f244153f;
            if (str4 != null && zArr[3]) {
                iJ += gl5.a.j(3, str4);
            }
            l30 l30Var2 = this.f244154g;
            return (l30Var2 == null || !zArr[4]) ? iJ : iJ + gl5.a.i(4, l30Var2.computeSize());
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
            this.f244151d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244152e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244153f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            l30 l30Var3 = new l30();
            if (bArr != null && bArr.length > 0) {
                l30Var3.parseFrom(bArr);
            }
            this.f244154g = l30Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (s30) super.parseFrom(bArr);
    }
}
