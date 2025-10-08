package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sw3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410245d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f410246e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f410247f;

    /* renamed from: g, reason: collision with root package name */
    public int f410248g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sw3)) {
            return false;
        }
        sw3 sw3Var = (sw3) fVar;
        return oy0.f.a(this.BaseRequest, sw3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f410245d), Integer.valueOf(sw3Var.f410245d)) && oy0.f.a(this.f410246e, sw3Var.f410246e) && oy0.f.a(Integer.valueOf(this.f410247f), Integer.valueOf(sw3Var.f410247f)) && oy0.f.a(Integer.valueOf(this.f410248g), Integer.valueOf(sw3Var.f410248g));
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
            aVar.e(2, this.f410245d);
            aVar.g(3, 8, this.f410246e);
            aVar.e(4, this.f410247f);
            aVar.e(5, this.f410248g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410245d) + gl5.a.g(3, 8, this.f410246e) + gl5.a.e(4, this.f410247f) + gl5.a.e(5, this.f410248g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410246e.clear();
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
        sw3 sw3Var = (sw3) objArr[1];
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
                sw3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            sw3Var.f410245d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                sw3Var.f410247f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            sw3Var.f410248g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            ek3 ek3Var = new ek3();
            if (bArr3 != null && bArr3.length > 0) {
                ek3Var.parseFrom(bArr3);
            }
            sw3Var.f410246e.add(ek3Var);
        }
        return 0;
    }
}
