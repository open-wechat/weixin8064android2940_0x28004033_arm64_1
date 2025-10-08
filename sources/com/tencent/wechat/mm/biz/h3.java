package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h3 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final h3 f203213m = new h3();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f203214d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f203215e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f203216f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203217g = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f203218h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f203219i = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h3 parseFrom(byte[] bArr) {
        return (h3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) fVar;
        return oy0.f.a(this.f203214d, h3Var.f203214d) && oy0.f.a(this.f203215e, h3Var.f203215e) && oy0.f.a(this.f203216f, h3Var.f203216f) && oy0.f.a(this.f203217g, h3Var.f203217g) && oy0.f.a(Boolean.valueOf(this.f203218h), Boolean.valueOf(h3Var.f203218h)) && oy0.f.a(Integer.valueOf(this.f203219i), Integer.valueOf(h3Var.f203219i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203214d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f203215e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f203216f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f203217g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.a(5, this.f203218h);
            aVar.e(6, this.f203219i);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str4 = this.f203215e;
            if (str4 != null) {
                iG += gl5.a.j(2, str4);
            }
            String str5 = this.f203216f;
            if (str5 != null) {
                iG += gl5.a.j(3, str5);
            }
            String str6 = this.f203217g;
            if (str6 != null) {
                iG += gl5.a.j(4, str6);
            }
            return iG + gl5.a.a(5, this.f203218h) + gl5.a.e(6, this.f203219i);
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f3 f3Var = new f3();
                    if (bArr != null && bArr.length > 0) {
                        f3Var.parseFrom(bArr);
                    }
                    linkedList.add(f3Var);
                }
                return 0;
            case 2:
                this.f203215e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203216f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203217g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203218h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f203219i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
