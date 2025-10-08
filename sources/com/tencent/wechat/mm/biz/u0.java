package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u0 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final u0 f203522m = new u0();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f203523d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f203524e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f203525f = "";

    /* renamed from: g, reason: collision with root package name */
    public h1 f203526g = h1.f203205f;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f203527h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f203528i = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u0 parseFrom(byte[] bArr) {
        return (u0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) fVar;
        return oy0.f.a(this.f203523d, u0Var.f203523d) && oy0.f.a(Integer.valueOf(this.f203524e), Integer.valueOf(u0Var.f203524e)) && oy0.f.a(this.f203525f, u0Var.f203525f) && oy0.f.a(this.f203526g, u0Var.f203526g) && oy0.f.a(this.f203527h, u0Var.f203527h) && oy0.f.a(Integer.valueOf(this.f203528i), Integer.valueOf(u0Var.f203528i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203527h;
        LinkedList linkedList2 = this.f203523d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            aVar.e(3, this.f203524e);
            String str = this.f203525f;
            if (str != null) {
                aVar.j(4, str);
            }
            h1 h1Var = this.f203526g;
            if (h1Var != null) {
                aVar.i(5, h1Var.computeSize());
                this.f203526g.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f203528i);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0 + gl5.a.e(3, this.f203524e);
            String str2 = this.f203525f;
            if (str2 != null) {
                iG += gl5.a.j(4, str2);
            }
            h1 h1Var2 = this.f203526g;
            if (h1Var2 != null) {
                iG += gl5.a.i(5, h1Var2.computeSize());
            }
            return iG + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f203528i);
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                t0 t0Var = new t0();
                if (bArr != null && bArr.length > 0) {
                    t0Var.parseFrom(bArr);
                }
                linkedList2.add(t0Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            this.f203524e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f203525f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                h1 h1Var3 = new h1();
                if (bArr2 != null && bArr2.length > 0) {
                    h1Var3.parseFrom(bArr2);
                }
                this.f203526g = h1Var3;
            }
            return 0;
        }
        if (iIntValue != 6) {
            if (iIntValue != 7) {
                return -1;
            }
            this.f203528i = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            t0 t0Var2 = new t0();
            if (bArr3 != null && bArr3.length > 0) {
                t0Var2.parseFrom(bArr3);
            }
            linkedList.add(t0Var2);
        }
        return 0;
    }
}
