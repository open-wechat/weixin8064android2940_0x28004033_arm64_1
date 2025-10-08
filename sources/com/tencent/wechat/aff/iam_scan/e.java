package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final e f202806i = new e();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f202807d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f202808e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f202809f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f202810g = 0;

    /* renamed from: h, reason: collision with root package name */
    public a0 f202811h = new a0();

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e parseFrom(byte[] bArr) {
        return (e) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f202807d, eVar.f202807d) && oy0.f.a(Integer.valueOf(this.f202808e), Integer.valueOf(eVar.f202808e)) && oy0.f.a(Integer.valueOf(this.f202809f), Integer.valueOf(eVar.f202809f)) && oy0.f.a(Integer.valueOf(this.f202810g), Integer.valueOf(eVar.f202810g)) && oy0.f.a(this.f202811h, eVar.f202811h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202807d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f202808e);
            aVar.e(3, this.f202809f);
            aVar.e(4, this.f202810g);
            a0 a0Var = this.f202811h;
            if (a0Var != null) {
                aVar.i(5, a0Var.computeSize());
                this.f202811h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f202808e) + gl5.a.e(3, this.f202809f) + gl5.a.e(4, this.f202810g);
            a0 a0Var2 = this.f202811h;
            return a0Var2 != null ? iG + gl5.a.i(5, a0Var2.computeSize()) : iG;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                x xVar = new x();
                if (bArr != null && bArr.length > 0) {
                    xVar.parseFrom(bArr);
                }
                linkedList.add(xVar);
            }
            return 0;
        }
        if (iIntValue == 2) {
            this.f202808e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f202809f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f202810g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            a0 a0Var3 = new a0();
            if (bArr2 != null && bArr2.length > 0) {
                a0Var3.parseFrom(bArr2);
            }
            this.f202811h = a0Var3;
        }
        return 0;
    }
}
