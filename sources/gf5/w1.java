package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245680d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245681e;

    /* renamed from: f, reason: collision with root package name */
    public x1 f245682f;

    /* renamed from: g, reason: collision with root package name */
    public r1 f245683g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245684h = new boolean[5];

    static {
        new w1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w1 parseFrom(byte[] bArr) {
        return (w1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) fVar;
        return oy0.f.a(this.f245680d, w1Var.f245680d) && oy0.f.a(Boolean.valueOf(this.f245681e), Boolean.valueOf(w1Var.f245681e)) && oy0.f.a(this.f245682f, w1Var.f245682f) && oy0.f.a(this.f245683g, w1Var.f245683g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245684h;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245680d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.a(2, this.f245681e);
            }
            x1 x1Var = this.f245682f;
            if (x1Var != null && zArr[3]) {
                aVar.i(3, x1Var.computeSize());
                this.f245682f.writeFields(aVar);
            }
            r1 r1Var = this.f245683g;
            if (r1Var != null && zArr[4]) {
                aVar.i(4, r1Var.computeSize());
                this.f245683g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f245680d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                i17 += gl5.a.a(2, this.f245681e);
            }
            x1 x1Var2 = this.f245682f;
            if (x1Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, x1Var2.computeSize());
            }
            r1 r1Var2 = this.f245683g;
            return (r1Var2 == null || !zArr[4]) ? i17 : i17 + gl5.a.i(4, r1Var2.computeSize());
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
            this.f245680d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245681e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                x1 x1Var3 = new x1();
                if (bArr != null && bArr.length > 0) {
                    x1Var3.parseFrom(bArr);
                }
                this.f245682f = x1Var3;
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
            r1 r1Var3 = new r1();
            if (bArr2 != null && bArr2.length > 0) {
                r1Var3.parseFrom(bArr2);
            }
            this.f245683g = r1Var3;
        }
        zArr[4] = true;
        return 0;
    }
}
