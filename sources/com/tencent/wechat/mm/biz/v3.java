package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class v3 extends com.tencent.mm.protobuf.f {

    /* renamed from: m */
    public static final v3 f203588m = new v3();

    /* renamed from: d */
    public long f203589d = 0;

    /* renamed from: e */
    public int f203590e = 0;

    /* renamed from: f */
    public int f203591f = 0;

    /* renamed from: g */
    public int f203592g = 0;

    /* renamed from: h */
    public final LinkedList f203593h = new LinkedList();

    /* renamed from: i */
    public j2 f203594i = j2.f203259g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v3)) {
            return false;
        }
        v3 v3Var = (v3) fVar;
        return oy0.f.a(Long.valueOf(this.f203589d), Long.valueOf(v3Var.f203589d)) && oy0.f.a(Integer.valueOf(this.f203590e), Integer.valueOf(v3Var.f203590e)) && oy0.f.a(Integer.valueOf(this.f203591f), Integer.valueOf(v3Var.f203591f)) && oy0.f.a(Integer.valueOf(this.f203592g), Integer.valueOf(v3Var.f203592g)) && oy0.f.a(this.f203593h, v3Var.f203593h) && oy0.f.a(this.f203594i, v3Var.f203594i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203593h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203589d);
            aVar.e(2, this.f203590e);
            aVar.e(3, this.f203591f);
            aVar.e(4, this.f203592g);
            aVar.g(5, 3, linkedList);
            j2 j2Var = this.f203594i;
            if (j2Var != null) {
                aVar.i(6, j2Var.computeSize());
                this.f203594i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f203589d) + 0 + gl5.a.e(2, this.f203590e) + gl5.a.e(3, this.f203591f) + gl5.a.e(4, this.f203592g) + gl5.a.g(5, 3, linkedList);
            j2 j2Var2 = this.f203594i;
            return j2Var2 != null ? iH + gl5.a.i(6, j2Var2.computeSize()) : iH;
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
        switch (iIntValue) {
            case 1:
                this.f203589d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f203590e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203591f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f203592g = aVar3.g(iIntValue);
                return 0;
            case 5:
                linkedList.add(Long.valueOf(aVar3.i(iIntValue)));
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    j2 j2Var3 = new j2();
                    if (bArr != null && bArr.length > 0) {
                        j2Var3.parseFrom(bArr);
                    }
                    this.f203594i = j2Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (v3) super.parseFrom(bArr);
    }
}
