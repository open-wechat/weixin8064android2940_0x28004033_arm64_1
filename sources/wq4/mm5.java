package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class mm5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public tl3 f405029d;

    /* renamed from: e, reason: collision with root package name */
    public xl3 f405030e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f405031f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mm5)) {
            return false;
        }
        mm5 mm5Var = (mm5) fVar;
        return oy0.f.a(this.BaseRequest, mm5Var.BaseRequest) && oy0.f.a(this.f405029d, mm5Var.f405029d) && oy0.f.a(this.f405030e, mm5Var.f405030e) && oy0.f.a(this.f405031f, mm5Var.f405031f);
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
            tl3 tl3Var = this.f405029d;
            if (tl3Var != null) {
                aVar.i(2, tl3Var.computeSize());
                this.f405029d.writeFields(aVar);
            }
            xl3 xl3Var = this.f405030e;
            if (xl3Var != null) {
                aVar.i(3, xl3Var.computeSize());
                this.f405030e.writeFields(aVar);
            }
            nh5 nh5Var = this.f405031f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f405031f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            tl3 tl3Var2 = this.f405029d;
            if (tl3Var2 != null) {
                i17 += gl5.a.i(2, tl3Var2.computeSize());
            }
            xl3 xl3Var2 = this.f405030e;
            if (xl3Var2 != null) {
                i17 += gl5.a.i(3, xl3Var2.computeSize());
            }
            nh5 nh5Var2 = this.f405031f;
            return nh5Var2 != null ? i17 + gl5.a.i(4, nh5Var2.computeSize()) : i17;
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
        mm5 mm5Var = (mm5) objArr[1];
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
                mm5Var.BaseRequest = jdVar3;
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
                mm5Var.f405029d = tl3Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                xl3 xl3Var3 = new xl3();
                if (bArr3 != null && bArr3.length > 0) {
                    xl3Var3.parseFrom(bArr3);
                }
                mm5Var.f405030e = xl3Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            nh5 nh5Var3 = new nh5();
            if (bArr4 != null && bArr4.length > 0) {
                nh5Var3.b(bArr4);
            }
            mm5Var.f405031f = nh5Var3;
        }
        return 0;
    }
}
