package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f20 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398712d;

    /* renamed from: e, reason: collision with root package name */
    public String f398713e;

    /* renamed from: f, reason: collision with root package name */
    public int f398714f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398715g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f398716h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f398717i;

    /* renamed from: m, reason: collision with root package name */
    public String f398718m;

    /* renamed from: n, reason: collision with root package name */
    public long f398719n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f20)) {
            return false;
        }
        f20 f20Var = (f20) fVar;
        return oy0.f.a(this.BaseRequest, f20Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f398712d), Integer.valueOf(f20Var.f398712d)) && oy0.f.a(this.f398713e, f20Var.f398713e) && oy0.f.a(Integer.valueOf(this.f398714f), Integer.valueOf(f20Var.f398714f)) && oy0.f.a(this.f398715g, f20Var.f398715g) && oy0.f.a(this.f398716h, f20Var.f398716h) && oy0.f.a(Integer.valueOf(this.f398717i), Integer.valueOf(f20Var.f398717i)) && oy0.f.a(this.f398718m, f20Var.f398718m) && oy0.f.a(Long.valueOf(this.f398719n), Long.valueOf(f20Var.f398719n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398716h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f398712d);
            String str = this.f398713e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f398714f);
            com.tencent.mm.protobuf.g gVar = this.f398715g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f398717i);
            String str2 = this.f398718m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.h(9, this.f398719n);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398712d);
            String str3 = this.f398713e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f398714f);
            com.tencent.mm.protobuf.g gVar2 = this.f398715g;
            if (gVar2 != null) {
                iE += gl5.a.b(5, gVar2);
            }
            int iG = iE + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f398717i);
            String str4 = this.f398718m;
            if (str4 != null) {
                iG += gl5.a.j(8, str4);
            }
            return iG + gl5.a.h(9, this.f398719n);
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
        f20 f20Var = (f20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    f20Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                f20Var.f398712d = aVar3.g(iIntValue);
                return 0;
            case 3:
                f20Var.f398713e = aVar3.k(iIntValue);
                return 0;
            case 4:
                f20Var.f398714f = aVar3.g(iIntValue);
                return 0;
            case 5:
                f20Var.f398715g = aVar3.d(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    un0 un0Var = new un0();
                    if (bArr3 != null && bArr3.length > 0) {
                        un0Var.parseFrom(bArr3);
                    }
                    f20Var.f398716h.add(un0Var);
                }
                return 0;
            case 7:
                f20Var.f398717i = aVar3.g(iIntValue);
                return 0;
            case 8:
                f20Var.f398718m = aVar3.k(iIntValue);
                return 0;
            case 9:
                f20Var.f398719n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
