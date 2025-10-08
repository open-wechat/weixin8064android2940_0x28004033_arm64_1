package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class a8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394515d;

    /* renamed from: e, reason: collision with root package name */
    public fz2 f394516e;

    /* renamed from: f, reason: collision with root package name */
    public long f394517f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f394518g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f394519h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a8)) {
            return false;
        }
        a8 a8Var = (a8) fVar;
        return oy0.f.a(this.f394515d, a8Var.f394515d) && oy0.f.a(this.f394516e, a8Var.f394516e) && oy0.f.a(Long.valueOf(this.f394517f), Long.valueOf(a8Var.f394517f)) && oy0.f.a(Boolean.valueOf(this.f394518g), Boolean.valueOf(a8Var.f394518g)) && oy0.f.a(this.f394519h, a8Var.f394519h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394519h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394515d;
            if (str != null) {
                aVar.j(1, str);
            }
            fz2 fz2Var = this.f394516e;
            if (fz2Var != null) {
                aVar.i(2, fz2Var.computeSize());
                this.f394516e.writeFields(aVar);
            }
            aVar.h(3, this.f394517f);
            aVar.a(4, this.f394518g);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f394515d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            fz2 fz2Var2 = this.f394516e;
            if (fz2Var2 != null) {
                iJ += gl5.a.i(2, fz2Var2.computeSize());
            }
            return iJ + gl5.a.h(3, this.f394517f) + gl5.a.a(4, this.f394518g) + gl5.a.g(5, 8, linkedList);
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
        a8 a8Var = (a8) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a8Var.f394515d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                fz2 fz2Var3 = new fz2();
                if (bArr2 != null && bArr2.length > 0) {
                    fz2Var3.parseFrom(bArr2);
                }
                a8Var.f394516e = fz2Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            a8Var.f394517f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a8Var.f394518g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            zf2 zf2Var = new zf2();
            if (bArr3 != null && bArr3.length > 0) {
                zf2Var.parseFrom(bArr3);
            }
            a8Var.f394519h.add(zf2Var);
        }
        return 0;
    }
}
