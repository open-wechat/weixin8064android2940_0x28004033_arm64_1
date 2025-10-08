package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203829d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f203830e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f203831f;

    /* renamed from: g, reason: collision with root package name */
    public String f203832g;

    /* renamed from: h, reason: collision with root package name */
    public long f203833h;

    /* renamed from: i, reason: collision with root package name */
    public int f203834i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f203835m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f203836n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public long f203837o;

    static {
        new i0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i0 parseFrom(byte[] bArr) {
        return (i0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(this.f203829d, i0Var.f203829d) && oy0.f.a(Boolean.valueOf(this.f203830e), Boolean.valueOf(i0Var.f203830e)) && oy0.f.a(Boolean.valueOf(this.f203831f), Boolean.valueOf(i0Var.f203831f)) && oy0.f.a(this.f203832g, i0Var.f203832g) && oy0.f.a(Long.valueOf(this.f203833h), Long.valueOf(i0Var.f203833h)) && oy0.f.a(Integer.valueOf(this.f203834i), Integer.valueOf(i0Var.f203834i)) && oy0.f.a(Boolean.valueOf(this.f203835m), Boolean.valueOf(i0Var.f203835m)) && oy0.f.a(this.f203836n, i0Var.f203836n) && oy0.f.a(Long.valueOf(this.f203837o), Long.valueOf(i0Var.f203837o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203836n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203829d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.a(2, this.f203830e);
            aVar.a(3, this.f203831f);
            String str2 = this.f203832g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f203833h);
            aVar.e(6, this.f203834i);
            aVar.a(7, this.f203835m);
            aVar.g(8, 8, linkedList);
            aVar.h(9, this.f203837o);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f203829d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.a(2, this.f203830e) + gl5.a.a(3, this.f203831f);
            String str4 = this.f203832g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            return iJ + gl5.a.h(5, this.f203833h) + gl5.a.e(6, this.f203834i) + gl5.a.a(7, this.f203835m) + gl5.a.g(8, 8, linkedList) + gl5.a.h(9, this.f203837o);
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
                this.f203829d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203830e = aVar3.c(iIntValue);
                return 0;
            case 3:
                this.f203831f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f203832g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203833h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f203834i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203835m = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    h0 h0Var = new h0();
                    if (bArr != null && bArr.length > 0) {
                        h0Var.parseFrom(bArr);
                    }
                    linkedList.add(h0Var);
                }
                return 0;
            case 9:
                this.f203837o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
