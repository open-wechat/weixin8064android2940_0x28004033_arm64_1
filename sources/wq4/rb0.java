package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class rb0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public vr4 f408932d;

    /* renamed from: e, reason: collision with root package name */
    public int f408933e;

    /* renamed from: f, reason: collision with root package name */
    public int f408934f;

    /* renamed from: g, reason: collision with root package name */
    public int f408935g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rb0)) {
            return false;
        }
        rb0 rb0Var = (rb0) fVar;
        return oy0.f.a(this.BaseRequest, rb0Var.BaseRequest) && oy0.f.a(this.f408932d, rb0Var.f408932d) && oy0.f.a(Integer.valueOf(this.f408933e), Integer.valueOf(rb0Var.f408933e)) && oy0.f.a(Integer.valueOf(this.f408934f), Integer.valueOf(rb0Var.f408934f)) && oy0.f.a(Integer.valueOf(this.f408935g), Integer.valueOf(rb0Var.f408935g));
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
            vr4 vr4Var = this.f408932d;
            if (vr4Var != null) {
                aVar.i(2, vr4Var.computeSize());
                this.f408932d.writeFields(aVar);
            }
            aVar.e(3, this.f408933e);
            aVar.e(4, this.f408934f);
            aVar.e(5, this.f408935g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            vr4 vr4Var2 = this.f408932d;
            if (vr4Var2 != null) {
                i17 += gl5.a.i(2, vr4Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f408933e) + gl5.a.e(4, this.f408934f) + gl5.a.e(5, this.f408935g);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        rb0 rb0Var = (rb0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                rb0Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                rb0Var.f408933e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                rb0Var.f408934f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            rb0Var.f408935g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            vr4 vr4Var3 = new vr4();
            if (bArr2 != null && bArr2.length > 0) {
                vr4Var3.parseFrom(bArr2);
            }
            rb0Var.f408932d = vr4Var3;
        }
        return 0;
    }
}
