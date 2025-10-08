package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class d60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f397141d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397142e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f397143f;

    /* renamed from: g, reason: collision with root package name */
    public String f397144g;

    /* renamed from: h, reason: collision with root package name */
    public int f397145h;

    /* renamed from: i, reason: collision with root package name */
    public int f397146i;

    /* renamed from: m, reason: collision with root package name */
    public String f397147m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d60)) {
            return false;
        }
        d60 d60Var = (d60) fVar;
        return oy0.f.a(Boolean.valueOf(this.f397141d), Boolean.valueOf(d60Var.f397141d)) && oy0.f.a(this.f397142e, d60Var.f397142e) && oy0.f.a(this.f397143f, d60Var.f397143f) && oy0.f.a(this.f397144g, d60Var.f397144g) && oy0.f.a(Integer.valueOf(this.f397145h), Integer.valueOf(d60Var.f397145h)) && oy0.f.a(Integer.valueOf(this.f397146i), Integer.valueOf(d60Var.f397146i)) && oy0.f.a(this.f397147m, d60Var.f397147m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397142e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f397141d);
            aVar.g(2, 8, linkedList);
            String str = this.f397143f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f397144g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f397145h);
            aVar.e(6, this.f397146i);
            String str3 = this.f397147m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f397141d) + 0 + gl5.a.g(2, 8, linkedList);
            String str4 = this.f397143f;
            if (str4 != null) {
                iA += gl5.a.j(3, str4);
            }
            String str5 = this.f397144g;
            if (str5 != null) {
                iA += gl5.a.j(4, str5);
            }
            int iE = iA + gl5.a.e(5, this.f397145h) + gl5.a.e(6, this.f397146i);
            String str6 = this.f397147m;
            return str6 != null ? iE + gl5.a.j(7, str6) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        d60 d60Var = (d60) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d60Var.f397141d = aVar3.c(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    da5 da5Var = new da5();
                    if (bArr2 != null && bArr2.length > 0) {
                        da5Var.parseFrom(bArr2);
                    }
                    d60Var.f397142e.add(da5Var);
                }
                return 0;
            case 3:
                d60Var.f397143f = aVar3.k(iIntValue);
                return 0;
            case 4:
                d60Var.f397144g = aVar3.k(iIntValue);
                return 0;
            case 5:
                d60Var.f397145h = aVar3.g(iIntValue);
                return 0;
            case 6:
                d60Var.f397146i = aVar3.g(iIntValue);
                return 0;
            case 7:
                d60Var.f397147m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
