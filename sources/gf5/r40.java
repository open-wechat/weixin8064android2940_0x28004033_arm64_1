package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class r40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243899d;

    /* renamed from: e, reason: collision with root package name */
    public r4 f243900e;

    /* renamed from: f, reason: collision with root package name */
    public int f243901f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f243902g = new boolean[4];

    static {
        new r40();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r40 parseFrom(byte[] bArr) {
        return (r40) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r40)) {
            return false;
        }
        r40 r40Var = (r40) fVar;
        return oy0.f.a(this.f243899d, r40Var.f243899d) && oy0.f.a(this.f243900e, r40Var.f243900e) && oy0.f.a(Integer.valueOf(this.f243901f), Integer.valueOf(r40Var.f243901f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243902g;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243899d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            r4 r4Var = this.f243900e;
            if (r4Var != null && zArr[2]) {
                aVar.i(2, r4Var.computeSize());
                this.f243900e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243901f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243899d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            r4 r4Var2 = this.f243900e;
            if (r4Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, r4Var2.computeSize());
            }
            return zArr[3] ? i17 + gl5.a.e(3, this.f243901f) : i17;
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
            this.f243899d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f243901f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            r4 r4Var3 = new r4();
            if (bArr != null && bArr.length > 0) {
                r4Var3.parseFrom(bArr);
            }
            this.f243900e = r4Var3;
        }
        zArr[2] = true;
        return 0;
    }
}
