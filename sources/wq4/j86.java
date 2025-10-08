package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j86 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402181d;

    /* renamed from: e, reason: collision with root package name */
    public int f402182e;

    /* renamed from: f, reason: collision with root package name */
    public String f402183f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f402184g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j86)) {
            return false;
        }
        j86 j86Var = (j86) fVar;
        return oy0.f.a(this.BaseRequest, j86Var.BaseRequest) && oy0.f.a(this.f402181d, j86Var.f402181d) && oy0.f.a(Integer.valueOf(this.f402182e), Integer.valueOf(j86Var.f402182e)) && oy0.f.a(this.f402183f, j86Var.f402183f) && oy0.f.a(this.f402184g, j86Var.f402184g);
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
            String str = this.f402181d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f402182e);
            String str2 = this.f402183f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            nh5 nh5Var = this.f402184g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f402184g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f402181d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f402182e);
            String str4 = this.f402183f;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            nh5 nh5Var2 = this.f402184g;
            return nh5Var2 != null ? iE + gl5.a.i(5, nh5Var2.computeSize()) : iE;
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
        j86 j86Var = (j86) objArr[1];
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
                j86Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            j86Var.f402181d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            j86Var.f402182e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            j86Var.f402183f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nh5 nh5Var3 = new nh5();
            if (bArr2 != null && bArr2.length > 0) {
                nh5Var3.b(bArr2);
            }
            j86Var.f402184g = nh5Var3;
        }
        return 0;
    }
}
