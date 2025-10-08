package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final i f203824h = new i();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f203825d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f203826e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f203827f = 0;

    /* renamed from: g, reason: collision with root package name */
    public i1 f203828g = new i1();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.f203825d, iVar.f203825d) && oy0.f.a(Boolean.valueOf(this.f203826e), Boolean.valueOf(iVar.f203826e)) && oy0.f.a(Integer.valueOf(this.f203827f), Integer.valueOf(iVar.f203827f)) && oy0.f.a(this.f203828g, iVar.f203828g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203825d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.a(2, this.f203826e);
            aVar.e(3, this.f203827f);
            i1 i1Var = this.f203828g;
            if (i1Var != null) {
                aVar.i(4, i1Var.computeSize());
                this.f203828g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.a(2, this.f203826e) + gl5.a.e(3, this.f203827f);
            i1 i1Var2 = this.f203828g;
            return i1Var2 != null ? iG + gl5.a.i(4, i1Var2.computeSize()) : iG;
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
                h hVar = new h();
                if (bArr != null && bArr.length > 0) {
                    hVar.parseFrom(bArr);
                }
                linkedList.add(hVar);
            }
            return 0;
        }
        if (iIntValue == 2) {
            this.f203826e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203827f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            i1 i1Var3 = new i1();
            if (bArr2 != null && bArr2.length > 0) {
                i1Var3.parseFrom(bArr2);
            }
            this.f203828g = i1Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i) super.parseFrom(bArr);
    }
}
