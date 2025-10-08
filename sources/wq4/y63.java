package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class y63 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414950d;

    /* renamed from: e, reason: collision with root package name */
    public String f414951e;

    /* renamed from: f, reason: collision with root package name */
    public String f414952f;

    /* renamed from: g, reason: collision with root package name */
    public xn f414953g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y63)) {
            return false;
        }
        y63 y63Var = (y63) fVar;
        return oy0.f.a(this.BaseRequest, y63Var.BaseRequest) && oy0.f.a(this.f414950d, y63Var.f414950d) && oy0.f.a(this.f414951e, y63Var.f414951e) && oy0.f.a(this.f414952f, y63Var.f414952f) && oy0.f.a(this.f414953g, y63Var.f414953g);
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
            String str = this.f414950d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414951e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414952f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            xn xnVar = this.f414953g;
            if (xnVar != null) {
                aVar.i(5, xnVar.computeSize());
                this.f414953g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f414950d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f414951e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f414952f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            xn xnVar2 = this.f414953g;
            return xnVar2 != null ? i17 + gl5.a.i(5, xnVar2.computeSize()) : i17;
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
        y63 y63Var = (y63) objArr[1];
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
                y63Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            y63Var.f414950d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            y63Var.f414951e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            y63Var.f414952f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            xn xnVar3 = new xn();
            if (bArr2 != null && bArr2.length > 0) {
                xnVar3.parseFrom(bArr2);
            }
            y63Var.f414953g = xnVar3;
        }
        return 0;
    }
}
