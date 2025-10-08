package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f238144d;

    /* renamed from: e, reason: collision with root package name */
    public long f238145e;

    /* renamed from: f, reason: collision with root package name */
    public String f238146f;

    /* renamed from: g, reason: collision with root package name */
    public z30 f238147g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f238148h;

    /* renamed from: i, reason: collision with root package name */
    public long f238149i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f238150m = new boolean[7];

    static {
        new a40();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a40 parseFrom(byte[] bArr) {
        return (a40) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a40)) {
            return false;
        }
        a40 a40Var = (a40) fVar;
        return oy0.f.a(Long.valueOf(this.f238144d), Long.valueOf(a40Var.f238144d)) && oy0.f.a(Long.valueOf(this.f238145e), Long.valueOf(a40Var.f238145e)) && oy0.f.a(this.f238146f, a40Var.f238146f) && oy0.f.a(this.f238147g, a40Var.f238147g) && oy0.f.a(Boolean.valueOf(this.f238148h), Boolean.valueOf(a40Var.f238148h)) && oy0.f.a(Long.valueOf(this.f238149i), Long.valueOf(a40Var.f238149i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238150m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f238144d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f238145e);
            }
            String str = this.f238146f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            z30 z30Var = this.f238147g;
            if (z30Var != null && zArr[4]) {
                aVar.i(4, z30Var.computeSize());
                this.f238147g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.a(5, this.f238148h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f238149i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f238144d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f238145e);
            }
            String str2 = this.f238146f;
            if (str2 != null && zArr[3]) {
                iH += gl5.a.j(3, str2);
            }
            z30 z30Var2 = this.f238147g;
            if (z30Var2 != null && zArr[4]) {
                iH += gl5.a.i(4, z30Var2.computeSize());
            }
            if (zArr[5]) {
                iH += gl5.a.a(5, this.f238148h);
            }
            return zArr[6] ? iH + gl5.a.h(6, this.f238149i) : iH;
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
        switch (iIntValue) {
            case 1:
                this.f238144d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238145e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238146f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    z30 z30Var3 = new z30();
                    if (bArr != null && bArr.length > 0) {
                        z30Var3.parseFrom(bArr);
                    }
                    this.f238147g = z30Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f238148h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238149i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
