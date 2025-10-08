package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fn6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399221d;

    /* renamed from: e, reason: collision with root package name */
    public long f399222e;

    /* renamed from: f, reason: collision with root package name */
    public String f399223f;

    /* renamed from: g, reason: collision with root package name */
    public String f399224g;

    /* renamed from: h, reason: collision with root package name */
    public String f399225h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399226i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f399227m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public String f399228n;

    /* renamed from: o, reason: collision with root package name */
    public long f399229o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fn6)) {
            return false;
        }
        fn6 fn6Var = (fn6) fVar;
        return oy0.f.a(this.f399221d, fn6Var.f399221d) && oy0.f.a(Long.valueOf(this.f399222e), Long.valueOf(fn6Var.f399222e)) && oy0.f.a(this.f399223f, fn6Var.f399223f) && oy0.f.a(this.f399224g, fn6Var.f399224g) && oy0.f.a(this.f399225h, fn6Var.f399225h) && oy0.f.a(this.f399226i, fn6Var.f399226i) && oy0.f.a(this.f399227m, fn6Var.f399227m) && oy0.f.a(this.f399228n, fn6Var.f399228n) && oy0.f.a(Long.valueOf(this.f399229o), Long.valueOf(fn6Var.f399229o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399227m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399221d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f399222e);
            String str2 = this.f399223f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399224g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f399225h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f399226i;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.g(7, 8, linkedList);
            String str5 = this.f399228n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.h(9, this.f399229o);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f399221d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.h(2, this.f399222e);
            String str7 = this.f399223f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f399224g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            String str9 = this.f399225h;
            if (str9 != null) {
                iJ += gl5.a.j(5, str9);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f399226i;
            if (gVar2 != null) {
                iJ += gl5.a.b(6, gVar2);
            }
            int iG = iJ + gl5.a.g(7, 8, linkedList);
            String str10 = this.f399228n;
            if (str10 != null) {
                iG += gl5.a.j(8, str10);
            }
            return iG + gl5.a.h(9, this.f399229o);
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
        fn6 fn6Var = (fn6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fn6Var.f399221d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fn6Var.f399222e = aVar3.i(iIntValue);
                return 0;
            case 3:
                fn6Var.f399223f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fn6Var.f399224g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fn6Var.f399225h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fn6Var.f399226i = aVar3.d(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    nn6 nn6Var = new nn6();
                    if (bArr2 != null && bArr2.length > 0) {
                        nn6Var.parseFrom(bArr2);
                    }
                    fn6Var.f399227m.add(nn6Var);
                }
                return 0;
            case 8:
                fn6Var.f399228n = aVar3.k(iIntValue);
                return 0;
            case 9:
                fn6Var.f399229o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
