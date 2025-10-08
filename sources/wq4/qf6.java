package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qf6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408245d;

    /* renamed from: e, reason: collision with root package name */
    public String f408246e;

    /* renamed from: f, reason: collision with root package name */
    public int f408247f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f408248g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qf6)) {
            return false;
        }
        qf6 qf6Var = (qf6) fVar;
        return oy0.f.a(this.BaseRequest, qf6Var.BaseRequest) && oy0.f.a(this.f408245d, qf6Var.f408245d) && oy0.f.a(this.f408246e, qf6Var.f408246e) && oy0.f.a(Integer.valueOf(this.f408247f), Integer.valueOf(qf6Var.f408247f)) && oy0.f.a(this.f408248g, qf6Var.f408248g);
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
            String str = this.f408245d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f408246e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f408247f);
            nh5 nh5Var = this.f408248g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f408248g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f408245d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f408246e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iE = i17 + gl5.a.e(4, this.f408247f);
            nh5 nh5Var2 = this.f408248g;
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
        qf6 qf6Var = (qf6) objArr[1];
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
                qf6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            qf6Var.f408245d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            qf6Var.f408246e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            qf6Var.f408247f = aVar3.g(iIntValue);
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
            qf6Var.f408248g = nh5Var3;
        }
        return 0;
    }
}
