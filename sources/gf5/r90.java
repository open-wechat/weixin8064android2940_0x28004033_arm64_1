package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r90 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final r90 f243958i = new r90();

    /* renamed from: d, reason: collision with root package name */
    public boolean f243959d;

    /* renamed from: e, reason: collision with root package name */
    public int f243960e;

    /* renamed from: f, reason: collision with root package name */
    public String f243961f;

    /* renamed from: g, reason: collision with root package name */
    public p90 f243962g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243963h = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r90)) {
            return false;
        }
        r90 r90Var = (r90) fVar;
        return oy0.f.a(Boolean.valueOf(this.f243959d), Boolean.valueOf(r90Var.f243959d)) && oy0.f.a(Integer.valueOf(this.f243960e), Integer.valueOf(r90Var.f243960e)) && oy0.f.a(this.f243961f, r90Var.f243961f) && oy0.f.a(this.f243962g, r90Var.f243962g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243963h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f243959d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243960e);
            }
            String str = this.f243961f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            p90 p90Var = this.f243962g;
            if (p90Var != null && zArr[4]) {
                aVar.i(4, p90Var.computeSize());
                this.f243962g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f243959d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f243960e);
            }
            String str2 = this.f243961f;
            if (str2 != null && zArr[3]) {
                iA += gl5.a.j(3, str2);
            }
            p90 p90Var2 = this.f243962g;
            return (p90Var2 == null || !zArr[4]) ? iA : iA + gl5.a.i(4, p90Var2.computeSize());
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
            this.f243959d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243960e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243961f = aVar3.k(iIntValue);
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
            p90 p90Var3 = new p90();
            if (bArr != null && bArr.length > 0) {
                p90Var3.parseFrom(bArr);
            }
            this.f243962g = p90Var3;
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (r90) super.parseFrom(bArr);
    }
}
