package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: g */
    public static final i f202847g = new i();

    /* renamed from: d */
    public boolean f202848d = false;

    /* renamed from: e */
    public g f202849e = new g();

    /* renamed from: f */
    public String f202850f = "";

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(Boolean.valueOf(this.f202848d), Boolean.valueOf(iVar.f202848d)) && oy0.f.a(this.f202849e, iVar.f202849e) && oy0.f.a(this.f202850f, iVar.f202850f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f202848d);
            g gVar = this.f202849e;
            if (gVar != null) {
                aVar.i(2, gVar.computeSize());
                this.f202849e.writeFields(aVar);
            }
            String str = this.f202850f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f202848d) + 0;
            g gVar2 = this.f202849e;
            if (gVar2 != null) {
                iA += gl5.a.i(2, gVar2.computeSize());
            }
            String str2 = this.f202850f;
            return str2 != null ? iA + gl5.a.j(3, str2) : iA;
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
            this.f202848d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f202850f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            g gVar3 = new g();
            if (bArr != null && bArr.length > 0) {
                gVar3.parseFrom(bArr);
            }
            this.f202849e = gVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i) super.parseFrom(bArr);
    }
}
