package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sj extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f409896e;

    /* renamed from: f, reason: collision with root package name */
    public String f409897f;

    /* renamed from: g, reason: collision with root package name */
    public fk f409898g;

    /* renamed from: i, reason: collision with root package name */
    public int f409900i;

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f409895d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f409899h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sj)) {
            return false;
        }
        sj sjVar = (sj) fVar;
        return oy0.f.a(this.f409895d, sjVar.f409895d) && oy0.f.a(Integer.valueOf(this.f409896e), Integer.valueOf(sjVar.f409896e)) && oy0.f.a(this.f409897f, sjVar.f409897f) && oy0.f.a(this.f409898g, sjVar.f409898g) && oy0.f.a(this.f409899h, sjVar.f409899h) && oy0.f.a(Integer.valueOf(this.f409900i), Integer.valueOf(sjVar.f409900i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409899h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f409895d);
            aVar.e(3, this.f409896e);
            String str = this.f409897f;
            if (str != null) {
                aVar.j(4, str);
            }
            fk fkVar = this.f409898g;
            if (fkVar != null) {
                aVar.i(5, fkVar.computeSize());
                this.f409898g.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f409900i);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f409895d) + 0 + gl5.a.e(3, this.f409896e);
            String str2 = this.f409897f;
            if (str2 != null) {
                iG += gl5.a.j(4, str2);
            }
            fk fkVar2 = this.f409898g;
            if (fkVar2 != null) {
                iG += gl5.a.i(5, fkVar2.computeSize());
            }
            return iG + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f409900i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409895d.clear();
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
        sj sjVar = (sj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                h5 h5Var = new h5();
                if (bArr2 != null && bArr2.length > 0) {
                    h5Var.parseFrom(bArr2);
                }
                sjVar.f409895d.add(h5Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            sjVar.f409896e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            sjVar.f409897f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                fk fkVar3 = new fk();
                if (bArr3 != null && bArr3.length > 0) {
                    fkVar3.parseFrom(bArr3);
                }
                sjVar.f409898g = fkVar3;
            }
            return 0;
        }
        if (iIntValue != 6) {
            if (iIntValue != 7) {
                return -1;
            }
            sjVar.f409900i = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            h5 h5Var2 = new h5();
            if (bArr4 != null && bArr4.length > 0) {
                h5Var2.parseFrom(bArr4);
            }
            sjVar.f409899h.add(h5Var2);
        }
        return 0;
    }
}
