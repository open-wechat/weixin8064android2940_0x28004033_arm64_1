package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class y4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246300d;

    /* renamed from: e, reason: collision with root package name */
    public x5 f246301e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f246302f;

    /* renamed from: g, reason: collision with root package name */
    public String f246303g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f246304h = new boolean[6];

    /* renamed from: q2, reason: collision with root package name */
    public int f246305q2;

    static {
        new y4();
    }

    public x5 b() {
        return this.f246304h[2] ? this.f246301e : new x5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public y4 parseFrom(byte[] bArr) {
        return (y4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y4)) {
            return false;
        }
        y4 y4Var = (y4) fVar;
        return oy0.f.a(Integer.valueOf(this.f246300d), Integer.valueOf(y4Var.f246300d)) && oy0.f.a(this.f246301e, y4Var.f246301e) && oy0.f.a(Boolean.valueOf(this.f246302f), Boolean.valueOf(y4Var.f246302f)) && oy0.f.a(this.f246303g, y4Var.f246303g) && oy0.f.a(Integer.valueOf(this.f246305q2), Integer.valueOf(y4Var.f246305q2));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246304h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246300d);
            }
            x5 x5Var = this.f246301e;
            if (x5Var != null && zArr[2]) {
                aVar.i(2, x5Var.computeSize());
                this.f246301e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246302f);
            }
            String str = this.f246303g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246305q2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246300d) : 0;
            x5 x5Var2 = this.f246301e;
            if (x5Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, x5Var2.computeSize());
            }
            if (zArr[3]) {
                iE += gl5.a.a(3, this.f246302f);
            }
            String str2 = this.f246303g;
            if (str2 != null && zArr[4]) {
                iE += gl5.a.j(4, str2);
            }
            return zArr[5] ? iE + gl5.a.e(5, this.f246305q2) : iE;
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
            this.f246300d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f246302f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue == 4) {
                this.f246303g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f246305q2 = aVar3.g(iIntValue);
            zArr[5] = true;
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
            this.f246301e = x5Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
