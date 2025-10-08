package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class bk6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395655d;

    /* renamed from: e, reason: collision with root package name */
    public int f395656e;

    /* renamed from: f, reason: collision with root package name */
    public no3 f395657f;

    /* renamed from: g, reason: collision with root package name */
    public oo3 f395658g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bk6)) {
            return false;
        }
        bk6 bk6Var = (bk6) fVar;
        return oy0.f.a(this.BaseRequest, bk6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395655d), Integer.valueOf(bk6Var.f395655d)) && oy0.f.a(Integer.valueOf(this.f395656e), Integer.valueOf(bk6Var.f395656e)) && oy0.f.a(this.f395657f, bk6Var.f395657f) && oy0.f.a(this.f395658g, bk6Var.f395658g);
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
            aVar.e(2, this.f395655d);
            aVar.e(3, this.f395656e);
            no3 no3Var = this.f395657f;
            if (no3Var != null) {
                aVar.i(4, no3Var.computeSize());
                this.f395657f.writeFields(aVar);
            }
            oo3 oo3Var = this.f395658g;
            if (oo3Var != null) {
                aVar.i(5, oo3Var.computeSize());
                this.f395658g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395655d) + gl5.a.e(3, this.f395656e);
            no3 no3Var2 = this.f395657f;
            if (no3Var2 != null) {
                i17 += gl5.a.i(4, no3Var2.computeSize());
            }
            oo3 oo3Var2 = this.f395658g;
            return oo3Var2 != null ? i17 + gl5.a.i(5, oo3Var2.computeSize()) : i17;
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
        bk6 bk6Var = (bk6) objArr[1];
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
                bk6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            bk6Var.f395655d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bk6Var.f395656e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                no3 no3Var3 = new no3();
                if (bArr2 != null && bArr2.length > 0) {
                    no3Var3.parseFrom(bArr2);
                }
                bk6Var.f395657f = no3Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            oo3 oo3Var3 = new oo3();
            if (bArr3 != null && bArr3.length > 0) {
                oo3Var3.parseFrom(bArr3);
            }
            bk6Var.f395658g = oo3Var3;
        }
        return 0;
    }
}
