package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f202829d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f202830e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f202831f = "";

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f202832g = new LinkedList();

    static {
        new g();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g parseFrom(byte[] bArr) {
        return (g) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(Long.valueOf(this.f202829d), Long.valueOf(gVar.f202829d)) && oy0.f.a(this.f202830e, gVar.f202830e) && oy0.f.a(this.f202831f, gVar.f202831f) && oy0.f.a(this.f202832g, gVar.f202832g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202832g;
        LinkedList linkedList2 = this.f202830e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202829d);
            aVar.g(2, 8, linkedList2);
            String str = this.f202831f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f202829d) + 0 + gl5.a.g(2, 8, linkedList2);
            String str2 = this.f202831f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            return iH + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList2.clear();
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
            this.f202829d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                x xVar = new x();
                if (bArr != null && bArr.length > 0) {
                    xVar.parseFrom(bArr);
                }
                linkedList2.add(xVar);
            }
            return 0;
        }
        if (iIntValue == 3) {
            this.f202831f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            i0 i0Var = new i0();
            if (bArr2 != null && bArr2.length > 0) {
                i0Var.parseFrom(bArr2);
            }
            linkedList.add(i0Var);
        }
        return 0;
    }
}
