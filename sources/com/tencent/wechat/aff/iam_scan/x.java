package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class x extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f202926d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f202927e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f202928f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f202929g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f202930h = 0;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f202931i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f202932m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f202933n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f202934o = 0;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f202935p = com.tencent.mm.protobuf.g.f181695b;

    static {
        new x();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x parseFrom(byte[] bArr) {
        return (x) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x)) {
            return false;
        }
        x xVar = (x) fVar;
        return oy0.f.a(this.f202926d, xVar.f202926d) && oy0.f.a(Integer.valueOf(this.f202927e), Integer.valueOf(xVar.f202927e)) && oy0.f.a(this.f202928f, xVar.f202928f) && oy0.f.a(this.f202929g, xVar.f202929g) && oy0.f.a(Integer.valueOf(this.f202930h), Integer.valueOf(xVar.f202930h)) && oy0.f.a(this.f202931i, xVar.f202931i) && oy0.f.a(Integer.valueOf(this.f202932m), Integer.valueOf(xVar.f202932m)) && oy0.f.a(Integer.valueOf(this.f202933n), Integer.valueOf(xVar.f202933n)) && oy0.f.a(Integer.valueOf(this.f202934o), Integer.valueOf(xVar.f202934o)) && oy0.f.a(this.f202935p, xVar.f202935p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202931i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202926d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f202927e);
            String str2 = this.f202928f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f202929g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f202930h);
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f202932m);
            aVar.e(8, this.f202933n);
            aVar.e(9, this.f202934o);
            com.tencent.mm.protobuf.g gVar = this.f202935p;
            if (gVar != null) {
                aVar.b(10, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f202926d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f202927e);
            String str5 = this.f202928f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f202929g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            int iE = iJ + gl5.a.e(5, this.f202930h) + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f202932m) + gl5.a.e(8, this.f202933n) + gl5.a.e(9, this.f202934o);
            com.tencent.mm.protobuf.g gVar2 = this.f202935p;
            return gVar2 != null ? iE + gl5.a.b(10, gVar2) : iE;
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
                this.f202926d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f202927e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f202928f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f202929g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f202930h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l lVar = new l();
                    if (bArr != null && bArr.length > 0) {
                        lVar.parseFrom(bArr);
                    }
                    linkedList.add(lVar);
                }
                return 0;
            case 7:
                this.f202932m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f202933n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f202934o = aVar3.g(iIntValue);
                return 0;
            case 10:
                this.f202935p = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
