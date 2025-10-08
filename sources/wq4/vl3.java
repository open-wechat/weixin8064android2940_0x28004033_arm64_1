package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vl3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public tl3 f412612d;

    /* renamed from: e, reason: collision with root package name */
    public int f412613e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f412614f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vl3)) {
            return false;
        }
        vl3 vl3Var = (vl3) fVar;
        return oy0.f.a(this.BaseRequest, vl3Var.BaseRequest) && oy0.f.a(this.f412612d, vl3Var.f412612d) && oy0.f.a(Integer.valueOf(this.f412613e), Integer.valueOf(vl3Var.f412613e)) && oy0.f.a(this.f412614f, vl3Var.f412614f);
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
            tl3 tl3Var = this.f412612d;
            if (tl3Var != null) {
                aVar.i(2, tl3Var.computeSize());
                this.f412612d.writeFields(aVar);
            }
            aVar.e(3, this.f412613e);
            nh5 nh5Var = this.f412614f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f412614f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            tl3 tl3Var2 = this.f412612d;
            if (tl3Var2 != null) {
                i17 += gl5.a.i(2, tl3Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f412613e);
            nh5 nh5Var2 = this.f412614f;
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
        vl3 vl3Var = (vl3) objArr[1];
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
                vl3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                tl3 tl3Var3 = new tl3();
                if (bArr2 != null && bArr2.length > 0) {
                    tl3Var3.parseFrom(bArr2);
                }
                vl3Var.f412612d = tl3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            vl3Var.f412613e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            nh5 nh5Var3 = new nh5();
            if (bArr3 != null && bArr3.length > 0) {
                nh5Var3.b(bArr3);
            }
            vl3Var.f412614f = nh5Var3;
        }
        return 0;
    }
}
