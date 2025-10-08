package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ng6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405642d;

    /* renamed from: e, reason: collision with root package name */
    public String f405643e;

    /* renamed from: f, reason: collision with root package name */
    public String f405644f;

    /* renamed from: g, reason: collision with root package name */
    public String f405645g;

    /* renamed from: h, reason: collision with root package name */
    public int f405646h;

    /* renamed from: i, reason: collision with root package name */
    public int f405647i;

    /* renamed from: m, reason: collision with root package name */
    public int f405648m;

    /* renamed from: n, reason: collision with root package name */
    public int f405649n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ng6)) {
            return false;
        }
        ng6 ng6Var = (ng6) fVar;
        return oy0.f.a(this.BaseResponse, ng6Var.BaseResponse) && oy0.f.a(this.f405642d, ng6Var.f405642d) && oy0.f.a(this.f405643e, ng6Var.f405643e) && oy0.f.a(this.f405644f, ng6Var.f405644f) && oy0.f.a(this.f405645g, ng6Var.f405645g) && oy0.f.a(Integer.valueOf(this.f405646h), Integer.valueOf(ng6Var.f405646h)) && oy0.f.a(Integer.valueOf(this.f405647i), Integer.valueOf(ng6Var.f405647i)) && oy0.f.a(Integer.valueOf(this.f405648m), Integer.valueOf(ng6Var.f405648m)) && oy0.f.a(Integer.valueOf(this.f405649n), Integer.valueOf(ng6Var.f405649n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f405642d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f405643e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f405644f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f405645g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f405646h);
            aVar.e(7, this.f405647i);
            aVar.e(8, this.f405648m);
            aVar.e(9, this.f405649n);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f405642d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f405643e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f405644f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f405645g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            return i17 + gl5.a.e(6, this.f405646h) + gl5.a.e(7, this.f405647i) + gl5.a.e(8, this.f405648m) + gl5.a.e(9, this.f405649n);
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
        ng6 ng6Var = (ng6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    ng6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ng6Var.f405642d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ng6Var.f405643e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ng6Var.f405644f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ng6Var.f405645g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ng6Var.f405646h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ng6Var.f405647i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ng6Var.f405648m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ng6Var.f405649n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
