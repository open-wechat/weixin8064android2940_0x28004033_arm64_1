package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d90 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final d90 f239262i = new d90();

    /* renamed from: d, reason: collision with root package name */
    public boolean f239263d;

    /* renamed from: e, reason: collision with root package name */
    public int f239264e;

    /* renamed from: f, reason: collision with root package name */
    public String f239265f;

    /* renamed from: g, reason: collision with root package name */
    public c90 f239266g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239267h = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d90)) {
            return false;
        }
        d90 d90Var = (d90) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239263d), Boolean.valueOf(d90Var.f239263d)) && oy0.f.a(Integer.valueOf(this.f239264e), Integer.valueOf(d90Var.f239264e)) && oy0.f.a(this.f239265f, d90Var.f239265f) && oy0.f.a(this.f239266g, d90Var.f239266g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239267h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239263d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239264e);
            }
            String str = this.f239265f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            c90 c90Var = this.f239266g;
            if (c90Var != null && zArr[4]) {
                aVar.i(4, c90Var.computeSize());
                this.f239266g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f239263d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f239264e);
            }
            String str2 = this.f239265f;
            if (str2 != null && zArr[3]) {
                iA += gl5.a.j(3, str2);
            }
            c90 c90Var2 = this.f239266g;
            return (c90Var2 == null || !zArr[4]) ? iA : iA + gl5.a.i(4, c90Var2.computeSize());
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
            this.f239263d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239264e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239265f = aVar3.k(iIntValue);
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
            c90 c90Var3 = new c90();
            if (bArr != null && bArr.length > 0) {
                c90Var3.parseFrom(bArr);
            }
            this.f239266g = c90Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (d90) super.parseFrom(bArr);
    }
}
