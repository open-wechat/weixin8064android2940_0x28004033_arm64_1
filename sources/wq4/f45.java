package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class f45 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398762d;

    /* renamed from: e, reason: collision with root package name */
    public int f398763e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f398764f;

    /* renamed from: g, reason: collision with root package name */
    public String f398765g;

    /* renamed from: h, reason: collision with root package name */
    public int f398766h;

    /* renamed from: i, reason: collision with root package name */
    public int f398767i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f398768m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f45)) {
            return false;
        }
        f45 f45Var = (f45) fVar;
        return oy0.f.a(this.f398762d, f45Var.f398762d) && oy0.f.a(Integer.valueOf(this.f398763e), Integer.valueOf(f45Var.f398763e)) && oy0.f.a(Boolean.valueOf(this.f398764f), Boolean.valueOf(f45Var.f398764f)) && oy0.f.a(this.f398765g, f45Var.f398765g) && oy0.f.a(Integer.valueOf(this.f398766h), Integer.valueOf(f45Var.f398766h)) && oy0.f.a(Integer.valueOf(this.f398767i), Integer.valueOf(f45Var.f398767i)) && oy0.f.a(this.f398768m, f45Var.f398768m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398768m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398762d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f398763e);
            aVar.a(3, this.f398764f);
            String str2 = this.f398765g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f398766h);
            aVar.e(6, this.f398767i);
            aVar.g(7, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f398762d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f398763e) + gl5.a.a(3, this.f398764f);
            String str4 = this.f398765g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            return iJ + gl5.a.e(5, this.f398766h) + gl5.a.e(6, this.f398767i) + gl5.a.g(7, 8, linkedList);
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
        f45 f45Var = (f45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f45Var.f398762d = aVar3.k(iIntValue);
                return 0;
            case 2:
                f45Var.f398763e = aVar3.g(iIntValue);
                return 0;
            case 3:
                f45Var.f398764f = aVar3.c(iIntValue);
                return 0;
            case 4:
                f45Var.f398765g = aVar3.k(iIntValue);
                return 0;
            case 5:
                f45Var.f398766h = aVar3.g(iIntValue);
                return 0;
            case 6:
                f45Var.f398767i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    e45 e45Var = new e45();
                    if (bArr2 != null && bArr2.length > 0) {
                        e45Var.parseFrom(bArr2);
                    }
                    f45Var.f398768m.add(e45Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
