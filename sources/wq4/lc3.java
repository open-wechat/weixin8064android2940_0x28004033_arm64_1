package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lc3 extends df5 {

    /* renamed from: d */
    public oh5 f403948d;

    /* renamed from: e */
    public int f403949e;

    /* renamed from: f */
    public int f403950f;

    /* renamed from: g */
    public oh5 f403951g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lc3)) {
            return false;
        }
        lc3 lc3Var = (lc3) fVar;
        return oy0.f.a(this.BaseRequest, lc3Var.BaseRequest) && oy0.f.a(this.f403948d, lc3Var.f403948d) && oy0.f.a(Integer.valueOf(this.f403949e), Integer.valueOf(lc3Var.f403949e)) && oy0.f.a(Integer.valueOf(this.f403950f), Integer.valueOf(lc3Var.f403950f)) && oy0.f.a(this.f403951g, lc3Var.f403951g);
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
            oh5 oh5Var = this.f403948d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f403948d.writeFields(aVar);
            }
            aVar.e(3, this.f403949e);
            aVar.e(4, this.f403950f);
            oh5 oh5Var2 = this.f403951g;
            if (oh5Var2 != null) {
                aVar.i(5, oh5Var2.computeSize());
                this.f403951g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            oh5 oh5Var3 = this.f403948d;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(2, oh5Var3.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f403949e) + gl5.a.e(4, this.f403950f);
            oh5 oh5Var4 = this.f403951g;
            return oh5Var4 != null ? iE + gl5.a.i(5, oh5Var4.computeSize()) : iE;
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
        lc3 lc3Var = (lc3) objArr[1];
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
                lc3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                oh5 oh5Var5 = new oh5();
                if (bArr2 != null && bArr2.length > 0) {
                    oh5Var5.b(bArr2);
                }
                lc3Var.f403948d = oh5Var5;
            }
            return 0;
        }
        if (iIntValue == 3) {
            lc3Var.f403949e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            lc3Var.f403950f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            oh5 oh5Var6 = new oh5();
            if (bArr3 != null && bArr3.length > 0) {
                oh5Var6.b(bArr3);
            }
            lc3Var.f403951g = oh5Var6;
        }
        return 0;
    }
}
