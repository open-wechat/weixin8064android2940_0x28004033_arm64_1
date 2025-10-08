package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public l2 f243999d;

    /* renamed from: e, reason: collision with root package name */
    public int f244000e;

    /* renamed from: f, reason: collision with root package name */
    public String f244001f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244002g = new boolean[4];

    static {
        new rf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rf parseFrom(byte[] bArr) {
        return (rf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rf)) {
            return false;
        }
        rf rfVar = (rf) fVar;
        return oy0.f.a(this.f243999d, rfVar.f243999d) && oy0.f.a(Integer.valueOf(this.f244000e), Integer.valueOf(rfVar.f244000e)) && oy0.f.a(this.f244001f, rfVar.f244001f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244002g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            l2 l2Var = this.f243999d;
            if (l2Var != null && zArr[1]) {
                aVar.i(1, l2Var.computeSize());
                this.f243999d.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244000e);
            }
            String str = this.f244001f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            l2 l2Var2 = this.f243999d;
            if (l2Var2 != null && zArr[1]) {
                iE = 0 + gl5.a.i(1, l2Var2.computeSize());
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f244000e);
            }
            String str2 = this.f244001f;
            return (str2 == null || !zArr[3]) ? iE : iE + gl5.a.j(3, str2);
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f244000e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f244001f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            l2 l2Var3 = new l2();
            if (bArr != null && bArr.length > 0) {
                l2Var3.parseFrom(bArr);
            }
            this.f243999d = l2Var3;
        }
        zArr[1] = true;
        return 0;
    }
}
