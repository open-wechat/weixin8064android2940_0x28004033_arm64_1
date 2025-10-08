package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246251d;

    /* renamed from: e, reason: collision with root package name */
    public z0 f246252e;

    /* renamed from: f, reason: collision with root package name */
    public int f246253f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246254g = new boolean[4];

    static {
        new y0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y0 parseFrom(byte[] bArr) {
        return (y0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) fVar;
        return oy0.f.a(this.f246251d, y0Var.f246251d) && oy0.f.a(this.f246252e, y0Var.f246252e) && oy0.f.a(Integer.valueOf(this.f246253f), Integer.valueOf(y0Var.f246253f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246254g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246251d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            z0 z0Var = this.f246252e;
            if (z0Var != null && zArr[2]) {
                aVar.i(2, z0Var.computeSize());
                this.f246252e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246253f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f246251d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            z0 z0Var2 = this.f246252e;
            if (z0Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, z0Var2.computeSize());
            }
            return zArr[3] ? i17 + gl5.a.e(3, this.f246253f) : i17;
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
            this.f246251d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f246253f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            z0 z0Var3 = new z0();
            if (bArr != null && bArr.length > 0) {
                z0Var3.parseFrom(bArr);
            }
            this.f246252e = z0Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
