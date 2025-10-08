package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final f f202432h = new f();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f202433d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f202434e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f202435f = false;

    /* renamed from: g, reason: collision with root package name */
    public int f202436g = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.f202433d, fVar2.f202433d) && oy0.f.a(this.f202434e, fVar2.f202434e) && oy0.f.a(Boolean.valueOf(this.f202435f), Boolean.valueOf(fVar2.f202435f)) && oy0.f.a(Integer.valueOf(this.f202436g), Integer.valueOf(fVar2.f202436g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202434e;
        LinkedList linkedList2 = this.f202433d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList2);
            aVar.g(2, 3, linkedList);
            aVar.a(3, this.f202435f);
            aVar.e(4, this.f202436g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList2) + 0 + gl5.a.g(2, 3, linkedList) + gl5.a.a(3, this.f202435f) + gl5.a.e(4, this.f202436g);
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
            linkedList2.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 2) {
            linkedList.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        if (iIntValue == 3) {
            this.f202435f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f202436g = aVar3.g(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (f) super.parseFrom(bArr);
    }
}
