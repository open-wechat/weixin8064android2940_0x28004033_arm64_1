package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ww5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413794d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f413795e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public nh5 f413796f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ww5)) {
            return false;
        }
        ww5 ww5Var = (ww5) fVar;
        return oy0.f.a(this.BaseRequest, ww5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f413794d), Integer.valueOf(ww5Var.f413794d)) && oy0.f.a(this.f413795e, ww5Var.f413795e) && oy0.f.a(this.f413796f, ww5Var.f413796f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f413794d);
            aVar.g(3, 8, this.f413795e);
            nh5 nh5Var = this.f413796f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f413796f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413794d) + gl5.a.g(3, 8, this.f413795e);
            nh5 nh5Var2 = this.f413796f;
            return nh5Var2 != null ? i17 + gl5.a.i(4, nh5Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f413795e.clear();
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
        ww5 ww5Var = (ww5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                ww5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ww5Var.f413794d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                sw5 sw5Var = new sw5();
                if (bArr3 != null && bArr3.length > 0) {
                    sw5Var.parseFrom(bArr3);
                }
                ww5Var.f413795e.add(sw5Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            nh5 nh5Var3 = new nh5();
            if (bArr4 != null && bArr4.length > 0) {
                nh5Var3.b(bArr4);
            }
            ww5Var.f413796f = nh5Var3;
        }
        return 0;
    }
}
