package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rh3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409053d;

    /* renamed from: e, reason: collision with root package name */
    public int f409054e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f409055f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rh3)) {
            return false;
        }
        rh3 rh3Var = (rh3) fVar;
        return oy0.f.a(this.BaseRequest, rh3Var.BaseRequest) && oy0.f.a(this.f409053d, rh3Var.f409053d) && oy0.f.a(Integer.valueOf(this.f409054e), Integer.valueOf(rh3Var.f409054e)) && oy0.f.a(this.f409055f, rh3Var.f409055f);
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
            String str = this.f409053d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f409054e);
            nh5 nh5Var = this.f409055f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f409055f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f409053d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f409054e);
            nh5 nh5Var2 = this.f409055f;
            return nh5Var2 != null ? iE + gl5.a.i(4, nh5Var2.computeSize()) : iE;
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
        rh3 rh3Var = (rh3) objArr[1];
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
                rh3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            rh3Var.f409053d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            rh3Var.f409054e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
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
            rh3Var.f409055f = nh5Var3;
        }
        return 0;
    }
}
