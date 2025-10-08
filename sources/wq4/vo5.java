package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class vo5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f412692d;

    /* renamed from: e */
    public long f412693e;

    /* renamed from: g */
    public String f412695g;

    /* renamed from: f */
    public final LinkedList f412694f = new LinkedList();

    /* renamed from: h */
    public boolean f412696h = false;

    /* renamed from: i */
    public int f412697i = 0;

    /* renamed from: m */
    public int f412698m = -1;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vo5)) {
            return false;
        }
        vo5 vo5Var = (vo5) fVar;
        return oy0.f.a(this.f412692d, vo5Var.f412692d) && oy0.f.a(Long.valueOf(this.f412693e), Long.valueOf(vo5Var.f412693e)) && oy0.f.a(this.f412694f, vo5Var.f412694f) && oy0.f.a(this.f412695g, vo5Var.f412695g) && oy0.f.a(Boolean.valueOf(this.f412696h), Boolean.valueOf(vo5Var.f412696h)) && oy0.f.a(Integer.valueOf(this.f412697i), Integer.valueOf(vo5Var.f412697i)) && oy0.f.a(Integer.valueOf(this.f412698m), Integer.valueOf(vo5Var.f412698m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412694f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412692d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f412693e);
            aVar.g(3, 8, linkedList);
            String str2 = this.f412695g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f412696h);
            aVar.e(6, this.f412697i);
            aVar.e(7, this.f412698m);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f412692d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.h(2, this.f412693e) + gl5.a.g(3, 8, linkedList);
            String str4 = this.f412695g;
            if (str4 != null) {
                iJ += gl5.a.j(4, str4);
            }
            return iJ + gl5.a.a(5, this.f412696h) + gl5.a.e(6, this.f412697i) + gl5.a.e(7, this.f412698m);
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
        vo5 vo5Var = (vo5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vo5Var.f412692d = aVar3.k(iIntValue);
                return 0;
            case 2:
                vo5Var.f412693e = aVar3.i(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ro5 ro5Var = new ro5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ro5Var.parseFrom(bArr2);
                    }
                    vo5Var.f412694f.add(ro5Var);
                }
                return 0;
            case 4:
                vo5Var.f412695g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vo5Var.f412696h = aVar3.c(iIntValue);
                return 0;
            case 6:
                vo5Var.f412697i = aVar3.g(iIntValue);
                return 0;
            case 7:
                vo5Var.f412698m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
