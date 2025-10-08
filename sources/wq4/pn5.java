package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pn5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407533d;

    /* renamed from: e, reason: collision with root package name */
    public int f407534e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f407535f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f407536g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pn5)) {
            return false;
        }
        pn5 pn5Var = (pn5) fVar;
        return oy0.f.a(this.BaseRequest, pn5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f407533d), Integer.valueOf(pn5Var.f407533d)) && oy0.f.a(Integer.valueOf(this.f407534e), Integer.valueOf(pn5Var.f407534e)) && oy0.f.a(this.f407535f, pn5Var.f407535f) && oy0.f.a(Integer.valueOf(this.f407536g), Integer.valueOf(pn5Var.f407536g));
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
            aVar.e(2, this.f407533d);
            aVar.e(3, this.f407534e);
            aVar.g(4, 8, this.f407535f);
            aVar.e(5, this.f407536g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407533d) + gl5.a.e(3, this.f407534e) + gl5.a.g(4, 8, this.f407535f) + gl5.a.e(5, this.f407536g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f407535f.clear();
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
        pn5 pn5Var = (pn5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                pn5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            pn5Var.f407533d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pn5Var.f407534e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            pn5Var.f407536g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            js6 js6Var = new js6();
            if (bArr3 != null && bArr3.length > 0) {
                js6Var.parseFrom(bArr3);
            }
            pn5Var.f407535f.add(js6Var);
        }
        return 0;
    }
}
