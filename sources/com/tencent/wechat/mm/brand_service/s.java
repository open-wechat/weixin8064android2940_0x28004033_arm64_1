package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class s extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f204014d = 0;

    /* renamed from: e */
    public String f204015e = "";

    /* renamed from: f */
    public t f204016f = t.BizShowReddotType_ShowUnReadNum;

    /* renamed from: g */
    public h f204017g = new h();

    /* renamed from: h */
    public h f204018h = new h();

    static {
        new s();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public s parseFrom(byte[] bArr) {
        return (s) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s)) {
            return false;
        }
        s sVar = (s) fVar;
        return oy0.f.a(Integer.valueOf(this.f204014d), Integer.valueOf(sVar.f204014d)) && oy0.f.a(this.f204015e, sVar.f204015e) && oy0.f.a(this.f204016f, sVar.f204016f) && oy0.f.a(this.f204017g, sVar.f204017g) && oy0.f.a(this.f204018h, sVar.f204018h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f204014d);
            String str = this.f204015e;
            if (str != null) {
                aVar.j(2, str);
            }
            t tVar = this.f204016f;
            if (tVar != null) {
                aVar.e(3, tVar.f204024d);
            }
            h hVar = this.f204017g;
            if (hVar != null) {
                aVar.i(4, hVar.computeSize());
                this.f204017g.writeFields(aVar);
            }
            h hVar2 = this.f204018h;
            if (hVar2 != null) {
                aVar.i(5, hVar2.computeSize());
                this.f204018h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f204014d) + 0;
            String str2 = this.f204015e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            t tVar2 = this.f204016f;
            if (tVar2 != null) {
                iE += gl5.a.e(3, tVar2.f204024d);
            }
            h hVar3 = this.f204017g;
            if (hVar3 != null) {
                iE += gl5.a.i(4, hVar3.computeSize());
            }
            h hVar4 = this.f204018h;
            return hVar4 != null ? iE + gl5.a.i(5, hVar4.computeSize()) : iE;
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
            this.f204014d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f204015e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            int iG = aVar3.g(iIntValue);
            this.f204016f = iG != 1 ? iG != 2 ? iG != 3 ? null : t.BizShowReddotType_NotShowRedDot : t.BizShowReddotType_ShowUnReadAsRedDot : t.BizShowReddotType_ShowUnReadNum;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                h hVar5 = new h();
                if (bArr != null && bArr.length > 0) {
                    hVar5.parseFrom(bArr);
                }
                this.f204017g = hVar5;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            h hVar6 = new h();
            if (bArr2 != null && bArr2.length > 0) {
                hVar6.parseFrom(bArr2);
            }
            this.f204018h = hVar6;
        }
        return 0;
    }
}
