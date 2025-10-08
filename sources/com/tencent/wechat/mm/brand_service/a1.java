package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f203693d;

    /* renamed from: e */
    public final LinkedList f203694e = new LinkedList();

    /* renamed from: f */
    public y0 f203695f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f203696g;

    /* renamed from: h */
    public z0 f203697h;

    static {
        new a1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public a1 parseFrom(byte[] bArr) {
        return (a1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203693d), Integer.valueOf(a1Var.f203693d)) && oy0.f.a(this.f203694e, a1Var.f203694e) && oy0.f.a(this.f203695f, a1Var.f203695f) && oy0.f.a(this.f203696g, a1Var.f203696g) && oy0.f.a(this.f203697h, a1Var.f203697h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203694e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203693d);
            aVar.g(2, 8, linkedList);
            y0 y0Var = this.f203695f;
            if (y0Var != null) {
                aVar.i(3, y0Var.computeSize());
                this.f203695f.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f203696g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            z0 z0Var = this.f203697h;
            if (z0Var != null) {
                aVar.e(5, z0Var.f204087d);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203693d) + 0 + gl5.a.g(2, 8, linkedList);
            y0 y0Var2 = this.f203695f;
            if (y0Var2 != null) {
                iE += gl5.a.i(3, y0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f203696g;
            if (gVar2 != null) {
                iE += gl5.a.b(4, gVar2);
            }
            z0 z0Var2 = this.f203697h;
            return z0Var2 != null ? iE + gl5.a.e(5, z0Var2.f204087d) : iE;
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
            this.f203693d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                v0 v0Var = new v0();
                if (bArr != null && bArr.length > 0) {
                    v0Var.parseFrom(bArr);
                }
                linkedList.add(v0Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                this.f203696g = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            int iG = aVar3.g(iIntValue);
            this.f203697h = iG != 0 ? iG != 1 ? iG != 2 ? null : z0.FinderShowType_FINDER_RECOMMEND_HORIZON : z0.FinderShowType_FINDER_NORMAL : z0.FinderShowType_DEFAULT;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            y0 y0Var3 = new y0();
            if (bArr2 != null && bArr2.length > 0) {
                y0Var3.parseFrom(bArr2);
            }
            this.f203695f = y0Var3;
        }
        return 0;
    }
}
