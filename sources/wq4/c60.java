package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f396186d;

    /* renamed from: e */
    public w35 f396187e;

    /* renamed from: f */
    public w35 f396188f;

    /* renamed from: g */
    public int f396189g;

    /* renamed from: h */
    public final LinkedList f396190h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) fVar;
        return oy0.f.a(this.f396186d, c60Var.f396186d) && oy0.f.a(this.f396187e, c60Var.f396187e) && oy0.f.a(this.f396188f, c60Var.f396188f) && oy0.f.a(Integer.valueOf(this.f396189g), Integer.valueOf(c60Var.f396189g)) && oy0.f.a(this.f396190h, c60Var.f396190h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396190h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396186d;
            if (str != null) {
                aVar.j(1, str);
            }
            w35 w35Var = this.f396187e;
            if (w35Var != null) {
                aVar.i(2, w35Var.computeSize());
                this.f396187e.writeFields(aVar);
            }
            w35 w35Var2 = this.f396188f;
            if (w35Var2 != null) {
                aVar.i(3, w35Var2.computeSize());
                this.f396188f.writeFields(aVar);
            }
            aVar.e(4, this.f396189g);
            aVar.g(5, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396186d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            w35 w35Var3 = this.f396187e;
            if (w35Var3 != null) {
                iJ += gl5.a.i(2, w35Var3.computeSize());
            }
            w35 w35Var4 = this.f396188f;
            if (w35Var4 != null) {
                iJ += gl5.a.i(3, w35Var4.computeSize());
            }
            return iJ + gl5.a.e(4, this.f396189g) + gl5.a.g(5, 1, linkedList);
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
        c60 c60Var = (c60) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c60Var.f396186d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                w35 w35Var5 = new w35();
                if (bArr2 != null && bArr2.length > 0) {
                    w35Var5.parseFrom(bArr2);
                }
                c60Var.f396187e = w35Var5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                c60Var.f396189g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            c60Var.f396190h.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            w35 w35Var6 = new w35();
            if (bArr3 != null && bArr3.length > 0) {
                w35Var6.parseFrom(bArr3);
            }
            c60Var.f396188f = w35Var6;
        }
        return 0;
    }
}
