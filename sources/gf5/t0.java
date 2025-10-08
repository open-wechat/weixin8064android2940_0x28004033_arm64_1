package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244446d;

    /* renamed from: e, reason: collision with root package name */
    public String f244447e;

    /* renamed from: f, reason: collision with root package name */
    public fg f244448f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244449g = new boolean[4];

    static {
        new t0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t0 parseFrom(byte[] bArr) {
        return (t0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) fVar;
        return oy0.f.a(this.f244446d, t0Var.f244446d) && oy0.f.a(this.f244447e, t0Var.f244447e) && oy0.f.a(this.f244448f, t0Var.f244448f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244449g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244446d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244447e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            fg fgVar = this.f244448f;
            if (fgVar != null && zArr[3]) {
                aVar.i(3, fgVar.computeSize());
                this.f244448f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244446d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f244447e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            fg fgVar2 = this.f244448f;
            return (fgVar2 == null || !zArr[3]) ? iJ : iJ + gl5.a.i(3, fgVar2.computeSize());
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
            this.f244446d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244447e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            fg fgVar3 = new fg();
            if (bArr != null && bArr.length > 0) {
                fgVar3.parseFrom(bArr);
            }
            this.f244448f = fgVar3;
        }
        zArr[3] = true;
        return 0;
    }
}
