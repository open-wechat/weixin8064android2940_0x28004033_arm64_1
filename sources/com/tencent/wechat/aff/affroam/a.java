package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f202375d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f202376e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f202377f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f202378g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f202379h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f202380i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f202381m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f202382n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f202383o = new boolean[9];

    static {
        new a();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a parseFrom(byte[] bArr) {
        return (a) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(Long.valueOf(this.f202375d), Long.valueOf(aVar.f202375d)) && oy0.f.a(this.f202376e, aVar.f202376e) && oy0.f.a(this.f202377f, aVar.f202377f) && oy0.f.a(this.f202378g, aVar.f202378g) && oy0.f.a(this.f202379h, aVar.f202379h) && oy0.f.a(this.f202380i, aVar.f202380i) && oy0.f.a(this.f202381m, aVar.f202381m) && oy0.f.a(this.f202382n, aVar.f202382n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202382n;
        LinkedList linkedList2 = this.f202381m;
        LinkedList linkedList3 = this.f202380i;
        LinkedList linkedList4 = this.f202379h;
        LinkedList linkedList5 = this.f202378g;
        LinkedList linkedList6 = this.f202377f;
        LinkedList linkedList7 = this.f202376e;
        boolean[] zArr = this.f202383o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f202375d);
            }
            aVar.g(2, 1, linkedList7);
            aVar.g(3, 2, linkedList6);
            aVar.g(4, 1, linkedList5);
            aVar.g(5, 1, linkedList4);
            aVar.g(6, 2, linkedList3);
            aVar.g(7, 3, linkedList2);
            aVar.g(8, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? gl5.a.h(1, this.f202375d) + 0 : 0) + gl5.a.g(2, 1, linkedList7) + gl5.a.g(3, 2, linkedList6) + gl5.a.g(4, 1, linkedList5) + gl5.a.g(5, 1, linkedList4) + gl5.a.g(6, 2, linkedList3) + gl5.a.g(7, 3, linkedList2) + gl5.a.g(8, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList7.clear();
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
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
        switch (iIntValue) {
            case 1:
                this.f202375d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                linkedList7.add(aVar3.k(iIntValue));
                zArr[2] = true;
                return 0;
            case 3:
                linkedList6.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[3] = true;
                return 0;
            case 4:
                linkedList5.add(aVar3.k(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                linkedList4.add(aVar3.k(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                linkedList3.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[6] = true;
                return 0;
            case 7:
                linkedList2.add(Long.valueOf(aVar3.i(iIntValue)));
                zArr[7] = true;
                return 0;
            case 8:
                linkedList.add(aVar3.k(iIntValue));
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
