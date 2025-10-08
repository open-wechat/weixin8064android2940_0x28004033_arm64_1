package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sl f246294d;

    /* renamed from: e, reason: collision with root package name */
    public int f246295e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f246296f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f246297g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f246298h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246299i = new boolean[6];

    static {
        new y30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y30 parseFrom(byte[] bArr) {
        return (y30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y30)) {
            return false;
        }
        y30 y30Var = (y30) fVar;
        return oy0.f.a(this.f246294d, y30Var.f246294d) && oy0.f.a(Integer.valueOf(this.f246295e), Integer.valueOf(y30Var.f246295e)) && oy0.f.a(Boolean.valueOf(this.f246296f), Boolean.valueOf(y30Var.f246296f)) && oy0.f.a(Boolean.valueOf(this.f246297g), Boolean.valueOf(y30Var.f246297g)) && oy0.f.a(Boolean.valueOf(this.f246298h), Boolean.valueOf(y30Var.f246298h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f246299i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sl slVar = this.f246294d;
            if (slVar != null && zArr[1]) {
                aVar.i(1, slVar.computeSize());
                this.f246294d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246295e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246296f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f246297g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f246298h);
            }
            return 0;
        }
        if (i16 == 1) {
            sl slVar2 = this.f246294d;
            if (slVar2 != null && zArr[1]) {
                iA = 0 + gl5.a.i(1, slVar2.computeSize());
            }
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f246295e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f246296f);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f246297g);
            }
            return zArr[5] ? iA + gl5.a.a(5, this.f246298h) : iA;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                sl slVar3 = new sl();
                if (bArr != null && bArr.length > 0) {
                    slVar3.parseFrom(bArr);
                }
                this.f246294d = slVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246295e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246296f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f246297g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f246298h = aVar3.c(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
