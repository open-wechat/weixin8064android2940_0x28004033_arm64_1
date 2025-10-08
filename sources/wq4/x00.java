package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413882d;

    /* renamed from: e, reason: collision with root package name */
    public int f413883e;

    /* renamed from: f, reason: collision with root package name */
    public int f413884f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f413885g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413886h;

    /* renamed from: i, reason: collision with root package name */
    public nm3 f413887i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x00)) {
            return false;
        }
        x00 x00Var = (x00) fVar;
        return oy0.f.a(Integer.valueOf(this.f413882d), Integer.valueOf(x00Var.f413882d)) && oy0.f.a(Integer.valueOf(this.f413883e), Integer.valueOf(x00Var.f413883e)) && oy0.f.a(Integer.valueOf(this.f413884f), Integer.valueOf(x00Var.f413884f)) && oy0.f.a(this.f413885g, x00Var.f413885g) && oy0.f.a(this.f413886h, x00Var.f413886h) && oy0.f.a(this.f413887i, x00Var.f413887i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413885g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413882d);
            aVar.e(2, this.f413883e);
            aVar.e(3, this.f413884f);
            aVar.g(4, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f413886h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            nm3 nm3Var = this.f413887i;
            if (nm3Var != null) {
                aVar.i(6, nm3Var.computeSize());
                this.f413887i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413882d) + 0 + gl5.a.e(2, this.f413883e) + gl5.a.e(3, this.f413884f) + gl5.a.g(4, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f413886h;
            if (gVar2 != null) {
                iE += gl5.a.b(5, gVar2);
            }
            nm3 nm3Var2 = this.f413887i;
            return nm3Var2 != null ? iE + gl5.a.i(6, nm3Var2.computeSize()) : iE;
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
        x00 x00Var = (x00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x00Var.f413882d = aVar3.g(iIntValue);
                return 0;
            case 2:
                x00Var.f413883e = aVar3.g(iIntValue);
                return 0;
            case 3:
                x00Var.f413884f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    w00 w00Var = new w00();
                    if (bArr2 != null && bArr2.length > 0) {
                        w00Var.parseFrom(bArr2);
                    }
                    x00Var.f413885g.add(w00Var);
                }
                return 0;
            case 5:
                x00Var.f413886h = aVar3.d(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    nm3 nm3Var3 = new nm3();
                    if (bArr3 != null && bArr3.length > 0) {
                        nm3Var3.parseFrom(bArr3);
                    }
                    x00Var.f413887i = nm3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
