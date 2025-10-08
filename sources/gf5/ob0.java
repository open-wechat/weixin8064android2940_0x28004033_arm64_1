package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ob0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242997d;

    /* renamed from: e, reason: collision with root package name */
    public m20 f242998e;

    /* renamed from: f, reason: collision with root package name */
    public String f242999f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f243000g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f243001h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243002i = new boolean[6];

    static {
        new ob0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ob0)) {
            return false;
        }
        ob0 ob0Var = (ob0) fVar;
        return oy0.f.a(this.f242997d, ob0Var.f242997d) && oy0.f.a(this.f242998e, ob0Var.f242998e) && oy0.f.a(this.f242999f, ob0Var.f242999f) && oy0.f.a(Boolean.valueOf(this.f243000g), Boolean.valueOf(ob0Var.f243000g)) && oy0.f.a(Boolean.valueOf(this.f243001h), Boolean.valueOf(ob0Var.f243001h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ob0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f243002i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242997d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            m20 m20Var = this.f242998e;
            if (m20Var != null && zArr[2]) {
                aVar.i(2, m20Var.computeSize());
                this.f242998e.writeFields(aVar);
            }
            String str2 = this.f242999f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.a(4, this.f243000g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f243001h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f242997d;
            if (str3 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str3);
            }
            m20 m20Var2 = this.f242998e;
            if (m20Var2 != null && zArr[2]) {
                iA += gl5.a.i(2, m20Var2.computeSize());
            }
            String str4 = this.f242999f;
            if (str4 != null && zArr[3]) {
                iA += gl5.a.j(3, str4);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f243000g);
            }
            return zArr[5] ? iA + gl5.a.a(5, this.f243001h) : iA;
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
            this.f242997d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f242999f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f243000g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f243001h = aVar3.c(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            m20 m20Var3 = new m20();
            if (bArr != null && bArr.length > 0) {
                m20Var3.parseFrom(bArr);
            }
            this.f242998e = m20Var3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ob0) super.parseFrom(bArr);
    }
}
