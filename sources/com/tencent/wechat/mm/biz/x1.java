package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class x1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f203631d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203632e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f203633f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203634g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f203635h = "";

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f203636i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f203637m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f203638n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f203639o = 0;

    static {
        new x1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x1 parseFrom(byte[] bArr) {
        return (x1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203631d), Integer.valueOf(x1Var.f203631d)) && oy0.f.a(Integer.valueOf(this.f203632e), Integer.valueOf(x1Var.f203632e)) && oy0.f.a(this.f203633f, x1Var.f203633f) && oy0.f.a(this.f203634g, x1Var.f203634g) && oy0.f.a(this.f203635h, x1Var.f203635h) && oy0.f.a(this.f203636i, x1Var.f203636i) && oy0.f.a(Integer.valueOf(this.f203637m), Integer.valueOf(x1Var.f203637m)) && oy0.f.a(this.f203638n, x1Var.f203638n) && oy0.f.a(Integer.valueOf(this.f203639o), Integer.valueOf(x1Var.f203639o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203636i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203631d);
            aVar.e(2, this.f203632e);
            String str = this.f203633f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f203634g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f203635h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f203637m);
            String str4 = this.f203638n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f203639o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203631d) + 0 + gl5.a.e(2, this.f203632e);
            String str5 = this.f203633f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f203634g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f203635h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iG = iE + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f203637m);
            String str8 = this.f203638n;
            if (str8 != null) {
                iG += gl5.a.j(8, str8);
            }
            return iG + gl5.a.e(9, this.f203639o);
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
                this.f203631d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203632e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203633f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203634g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203635h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    x1 x1Var = new x1();
                    if (bArr != null && bArr.length > 0) {
                        x1Var.parseFrom(bArr);
                    }
                    linkedList.add(x1Var);
                }
                return 0;
            case 7:
                this.f203637m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203638n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203639o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
