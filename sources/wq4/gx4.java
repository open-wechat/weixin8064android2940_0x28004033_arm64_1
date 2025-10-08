package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400356d;

    /* renamed from: e, reason: collision with root package name */
    public String f400357e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f400358f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f400359g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f400360h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public String f400361i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f400362m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gx4)) {
            return false;
        }
        gx4 gx4Var = (gx4) fVar;
        return oy0.f.a(this.f400356d, gx4Var.f400356d) && oy0.f.a(this.f400357e, gx4Var.f400357e) && oy0.f.a(this.f400358f, gx4Var.f400358f) && oy0.f.a(this.f400359g, gx4Var.f400359g) && oy0.f.a(this.f400360h, gx4Var.f400360h) && oy0.f.a(this.f400361i, gx4Var.f400361i) && oy0.f.a(Boolean.valueOf(this.f400362m), Boolean.valueOf(gx4Var.f400362m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400360h;
        LinkedList linkedList2 = this.f400359g;
        LinkedList linkedList3 = this.f400358f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400356d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400357e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 2, linkedList2);
            aVar.g(5, 2, linkedList);
            String str3 = this.f400361i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.a(7, this.f400362m);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f400356d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f400357e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 2, linkedList2) + gl5.a.g(5, 2, linkedList);
            String str6 = this.f400361i;
            if (str6 != null) {
                iG += gl5.a.j(6, str6);
            }
            return iG + gl5.a.a(7, this.f400362m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        gx4 gx4Var = (gx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gx4Var.f400356d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gx4Var.f400357e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    q86 q86Var = new q86();
                    if (bArr2 != null && bArr2.length > 0) {
                        q86Var.parseFrom(bArr2);
                    }
                    gx4Var.f400358f.add(q86Var);
                }
                return 0;
            case 4:
                gx4Var.f400359g.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 5:
                gx4Var.f400360h.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 6:
                gx4Var.f400361i = aVar3.k(iIntValue);
                return 0;
            case 7:
                gx4Var.f400362m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
