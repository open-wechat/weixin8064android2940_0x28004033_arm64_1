package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d3 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final d3 f203113i = new d3();

    /* renamed from: d, reason: collision with root package name */
    public int f203114d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f203115e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public x2 f203116f = x2.f203640e;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f203117g = com.tencent.mm.protobuf.g.f181695b;

    /* renamed from: h, reason: collision with root package name */
    public c3 f203118h = c3.FinderShowType_DEFAULT;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d3 parseFrom(byte[] bArr) {
        return (d3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) fVar;
        return oy0.f.a(Integer.valueOf(this.f203114d), Integer.valueOf(d3Var.f203114d)) && oy0.f.a(this.f203115e, d3Var.f203115e) && oy0.f.a(this.f203116f, d3Var.f203116f) && oy0.f.a(this.f203117g, d3Var.f203117g) && oy0.f.a(this.f203118h, d3Var.f203118h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203115e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203114d);
            aVar.g(2, 8, linkedList);
            x2 x2Var = this.f203116f;
            if (x2Var != null) {
                aVar.i(3, x2Var.computeSize());
                this.f203116f.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f203117g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f203118h.f203101d);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203114d) + 0 + gl5.a.g(2, 8, linkedList);
            x2 x2Var2 = this.f203116f;
            if (x2Var2 != null) {
                iE += gl5.a.i(3, x2Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f203117g;
            if (gVar2 != null) {
                iE += gl5.a.b(4, gVar2);
            }
            return iE + gl5.a.e(5, this.f203118h.f203101d);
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
            this.f203114d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                u2 u2Var = new u2();
                if (bArr != null && bArr.length > 0) {
                    u2Var.parseFrom(bArr);
                }
                linkedList.add(u2Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f203117g = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            int iG = aVar3.g(iIntValue);
            this.f203118h = iG != 0 ? iG != 1 ? iG != 2 ? null : c3.FinderShowType_FINDER_RECOMMEND_HORIZON : c3.FinderShowType_FINDER_NORMAL : c3.FinderShowType_DEFAULT;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            x2 x2Var3 = new x2();
            if (bArr2 != null && bArr2.length > 0) {
                x2Var3.parseFrom(bArr2);
            }
            this.f203116f = x2Var3;
        }
        return 0;
    }
}
