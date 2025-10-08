package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class uw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f412027d;

    /* renamed from: f */
    public ro5 f412029f;

    /* renamed from: m */
    public String f412033m;

    /* renamed from: n */
    public long f412034n;

    /* renamed from: e */
    public final LinkedList f412028e = new LinkedList();

    /* renamed from: g */
    public final LinkedList f412030g = new LinkedList();

    /* renamed from: h */
    public boolean f412031h = false;

    /* renamed from: i */
    public boolean f412032i = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uw2)) {
            return false;
        }
        uw2 uw2Var = (uw2) fVar;
        return oy0.f.a(this.f412027d, uw2Var.f412027d) && oy0.f.a(this.f412028e, uw2Var.f412028e) && oy0.f.a(this.f412029f, uw2Var.f412029f) && oy0.f.a(this.f412030g, uw2Var.f412030g) && oy0.f.a(Boolean.valueOf(this.f412031h), Boolean.valueOf(uw2Var.f412031h)) && oy0.f.a(Boolean.valueOf(this.f412032i), Boolean.valueOf(uw2Var.f412032i)) && oy0.f.a(this.f412033m, uw2Var.f412033m) && oy0.f.a(Long.valueOf(this.f412034n), Long.valueOf(uw2Var.f412034n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412030g;
        LinkedList linkedList2 = this.f412028e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412027d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList2);
            ro5 ro5Var = this.f412029f;
            if (ro5Var != null) {
                aVar.i(3, ro5Var.computeSize());
                this.f412029f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            aVar.a(5, this.f412031h);
            aVar.a(6, this.f412032i);
            String str2 = this.f412033m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.h(8, this.f412034n);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f412027d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.g(2, 8, linkedList2);
            ro5 ro5Var2 = this.f412029f;
            if (ro5Var2 != null) {
                iJ += gl5.a.i(3, ro5Var2.computeSize());
            }
            int iG = iJ + gl5.a.g(4, 8, linkedList) + gl5.a.a(5, this.f412031h) + gl5.a.a(6, this.f412032i);
            String str4 = this.f412033m;
            if (str4 != null) {
                iG += gl5.a.j(7, str4);
            }
            return iG + gl5.a.h(8, this.f412034n);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        uw2 uw2Var = (uw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uw2Var.f412027d = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ro5 ro5Var3 = new ro5();
                    if (bArr2 != null && bArr2.length > 0) {
                        ro5Var3.parseFrom(bArr2);
                    }
                    uw2Var.f412028e.add(ro5Var3);
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    ro5 ro5Var4 = new ro5();
                    if (bArr3 != null && bArr3.length > 0) {
                        ro5Var4.parseFrom(bArr3);
                    }
                    uw2Var.f412029f = ro5Var4;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    tw2 tw2Var = new tw2();
                    if (bArr4 != null && bArr4.length > 0) {
                        tw2Var.parseFrom(bArr4);
                    }
                    uw2Var.f412030g.add(tw2Var);
                }
                return 0;
            case 5:
                uw2Var.f412031h = aVar3.c(iIntValue);
                return 0;
            case 6:
                uw2Var.f412032i = aVar3.c(iIntValue);
                return 0;
            case 7:
                uw2Var.f412033m = aVar3.k(iIntValue);
                return 0;
            case 8:
                uw2Var.f412034n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
