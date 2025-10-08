package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sg6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409856d;

    /* renamed from: e, reason: collision with root package name */
    public int f409857e;

    /* renamed from: f, reason: collision with root package name */
    public int f409858f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409859g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f409860h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f409861i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f409862m;

    /* renamed from: n, reason: collision with root package name */
    public String f409863n;

    /* renamed from: o, reason: collision with root package name */
    public String f409864o;

    /* renamed from: p, reason: collision with root package name */
    public String f409865p;

    static {
        new sg6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sg6 parseFrom(byte[] bArr) {
        return (sg6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sg6)) {
            return false;
        }
        sg6 sg6Var = (sg6) fVar;
        return oy0.f.a(this.f409856d, sg6Var.f409856d) && oy0.f.a(Integer.valueOf(this.f409857e), Integer.valueOf(sg6Var.f409857e)) && oy0.f.a(Integer.valueOf(this.f409858f), Integer.valueOf(sg6Var.f409858f)) && oy0.f.a(this.f409859g, sg6Var.f409859g) && oy0.f.a(Boolean.valueOf(this.f409860h), Boolean.valueOf(sg6Var.f409860h)) && oy0.f.a(this.f409861i, sg6Var.f409861i) && oy0.f.a(this.f409862m, sg6Var.f409862m) && oy0.f.a(this.f409863n, sg6Var.f409863n) && oy0.f.a(this.f409864o, sg6Var.f409864o) && oy0.f.a(this.f409865p, sg6Var.f409865p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sg6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409861i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409856d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f409857e);
            aVar.e(3, this.f409858f);
            com.tencent.mm.protobuf.g gVar = this.f409859g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.a(5, this.f409860h);
            aVar.g(6, 1, linkedList);
            String str2 = this.f409862m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f409863n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f409864o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.f409865p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f409856d;
            int iJ = (str6 != null ? 0 + gl5.a.j(1, str6) : 0) + gl5.a.e(2, this.f409857e) + gl5.a.e(3, this.f409858f);
            com.tencent.mm.protobuf.g gVar2 = this.f409859g;
            if (gVar2 != null) {
                iJ += gl5.a.b(4, gVar2);
            }
            int iA = iJ + gl5.a.a(5, this.f409860h) + gl5.a.g(6, 1, linkedList);
            String str7 = this.f409862m;
            if (str7 != null) {
                iA += gl5.a.j(7, str7);
            }
            String str8 = this.f409863n;
            if (str8 != null) {
                iA += gl5.a.j(8, str8);
            }
            String str9 = this.f409864o;
            if (str9 != null) {
                iA += gl5.a.j(9, str9);
            }
            String str10 = this.f409865p;
            return str10 != null ? iA + gl5.a.j(10, str10) : iA;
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
                this.f409856d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f409857e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f409858f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f409859g = aVar3.d(iIntValue);
                return 0;
            case 5:
                this.f409860h = aVar3.c(iIntValue);
                return 0;
            case 6:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                this.f409862m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f409863n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f409864o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f409865p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
