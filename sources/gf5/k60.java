package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241544d;

    /* renamed from: e, reason: collision with root package name */
    public int f241545e;

    /* renamed from: f, reason: collision with root package name */
    public x5 f241546f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241547g = new boolean[4];

    static {
        new k60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k60 parseFrom(byte[] bArr) {
        return (k60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k60)) {
            return false;
        }
        k60 k60Var = (k60) fVar;
        return oy0.f.a(this.f241544d, k60Var.f241544d) && oy0.f.a(Integer.valueOf(this.f241545e), Integer.valueOf(k60Var.f241545e)) && oy0.f.a(this.f241546f, k60Var.f241546f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241547g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241544d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241545e);
            }
            x5 x5Var = this.f241546f;
            if (x5Var != null && zArr[3]) {
                aVar.i(3, x5Var.computeSize());
                this.f241546f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241544d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241545e);
            }
            x5 x5Var2 = this.f241546f;
            return (x5Var2 == null || !zArr[3]) ? iE : iE + gl5.a.i(3, x5Var2.computeSize());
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
            this.f241544d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241545e = aVar3.g(iIntValue);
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
            x5 x5Var3 = new x5();
            if (bArr != null && bArr.length > 0) {
                x5Var3.parseFrom(bArr);
            }
            this.f241546f = x5Var3;
        }
        zArr[3] = true;
        return 0;
    }
}
