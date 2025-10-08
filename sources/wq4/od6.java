package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class od6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f406498d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f406499e;

    /* renamed from: f, reason: collision with root package name */
    public qd6 f406500f;

    /* renamed from: g, reason: collision with root package name */
    public rd6 f406501g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof od6)) {
            return false;
        }
        od6 od6Var = (od6) fVar;
        return oy0.f.a(this.f406498d, od6Var.f406498d) && oy0.f.a(Integer.valueOf(this.f406499e), Integer.valueOf(od6Var.f406499e)) && oy0.f.a(this.f406500f, od6Var.f406500f) && oy0.f.a(this.f406501g, od6Var.f406501g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406498d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f406499e);
            qd6 qd6Var = this.f406500f;
            if (qd6Var != null) {
                aVar.i(3, qd6Var.computeSize());
                this.f406500f.writeFields(aVar);
            }
            rd6 rd6Var = this.f406501g;
            if (rd6Var != null) {
                aVar.i(4, rd6Var.computeSize());
                this.f406501g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f406499e);
            qd6 qd6Var2 = this.f406500f;
            if (qd6Var2 != null) {
                iG += gl5.a.i(3, qd6Var2.computeSize());
            }
            rd6 rd6Var2 = this.f406501g;
            return rd6Var2 != null ? iG + gl5.a.i(4, rd6Var2.computeSize()) : iG;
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
        od6 od6Var = (od6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                fd6 fd6Var = new fd6();
                if (bArr2 != null && bArr2.length > 0) {
                    fd6Var.parseFrom(bArr2);
                }
                od6Var.f406498d.add(fd6Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            od6Var.f406499e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                qd6 qd6Var3 = new qd6();
                if (bArr3 != null && bArr3.length > 0) {
                    qd6Var3.parseFrom(bArr3);
                }
                od6Var.f406500f = qd6Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            rd6 rd6Var3 = new rd6();
            if (bArr4 != null && bArr4.length > 0) {
                rd6Var3.parseFrom(bArr4);
            }
            od6Var.f406501g = rd6Var3;
        }
        return 0;
    }
}
