package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class na0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405529d;

    /* renamed from: e, reason: collision with root package name */
    public String f405530e;

    /* renamed from: f, reason: collision with root package name */
    public int f405531f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f405532g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof na0)) {
            return false;
        }
        na0 na0Var = (na0) fVar;
        return oy0.f.a(this.f405529d, na0Var.f405529d) && oy0.f.a(this.f405530e, na0Var.f405530e) && oy0.f.a(Integer.valueOf(this.f405531f), Integer.valueOf(na0Var.f405531f)) && oy0.f.a(this.f405532g, na0Var.f405532g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405529d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405530e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f405531f);
            aVar.g(4, 8, this.f405532g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f405529d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f405530e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f405531f) + gl5.a.g(4, 8, this.f405532g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405532g.clear();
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
        na0 na0Var = (na0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            na0Var.f405529d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            na0Var.f405530e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            na0Var.f405531f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            s20 s20Var = new s20();
            if (bArr2 != null && bArr2.length > 0) {
                s20Var.parseFrom(bArr2);
            }
            na0Var.f405532g.add(s20Var);
        }
        return 0;
    }
}
