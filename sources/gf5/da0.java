package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class da0 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final da0 f239271i = new da0();

    /* renamed from: d, reason: collision with root package name */
    public boolean f239272d;

    /* renamed from: e, reason: collision with root package name */
    public int f239273e;

    /* renamed from: f, reason: collision with root package name */
    public String f239274f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f239275g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239276h = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof da0)) {
            return false;
        }
        da0 da0Var = (da0) fVar;
        return oy0.f.a(Boolean.valueOf(this.f239272d), Boolean.valueOf(da0Var.f239272d)) && oy0.f.a(Integer.valueOf(this.f239273e), Integer.valueOf(da0Var.f239273e)) && oy0.f.a(this.f239274f, da0Var.f239274f) && oy0.f.a(this.f239275g, da0Var.f239275g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new da0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239275g;
        boolean[] zArr = this.f239276h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f239272d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239273e);
            }
            String str = this.f239274f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f239272d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f239273e);
            }
            String str2 = this.f239274f;
            if (str2 != null && zArr[3]) {
                iA += gl5.a.j(3, str2);
            }
            return iA + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList.clear();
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
            this.f239272d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239273e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239274f = aVar3.k(iIntValue);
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
            ba0 ba0Var = new ba0();
            if (bArr != null && bArr.length > 0) {
                ba0Var.parseFrom(bArr);
            }
            linkedList.add(ba0Var);
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (da0) super.parseFrom(bArr);
    }
}
