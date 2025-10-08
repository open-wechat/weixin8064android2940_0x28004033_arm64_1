package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bl extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395659d;

    /* renamed from: e, reason: collision with root package name */
    public wl6 f395660e;

    /* renamed from: f, reason: collision with root package name */
    public ek f395661f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bl)) {
            return false;
        }
        bl blVar = (bl) fVar;
        return oy0.f.a(this.BaseRequest, blVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f395659d), Integer.valueOf(blVar.f395659d)) && oy0.f.a(this.f395660e, blVar.f395660e) && oy0.f.a(this.f395661f, blVar.f395661f);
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
            aVar.e(2, this.f395659d);
            wl6 wl6Var = this.f395660e;
            if (wl6Var != null) {
                aVar.i(3, wl6Var.computeSize());
                this.f395660e.writeFields(aVar);
            }
            ek ekVar = this.f395661f;
            if (ekVar != null) {
                aVar.i(4, ekVar.computeSize());
                this.f395661f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395659d);
            wl6 wl6Var2 = this.f395660e;
            if (wl6Var2 != null) {
                i17 += gl5.a.i(3, wl6Var2.computeSize());
            }
            ek ekVar2 = this.f395661f;
            return ekVar2 != null ? i17 + gl5.a.i(4, ekVar2.computeSize()) : i17;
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
        bl blVar = (bl) objArr[1];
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
                blVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            blVar.f395659d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                wl6 wl6Var3 = new wl6();
                if (bArr2 != null && bArr2.length > 0) {
                    wl6Var3.parseFrom(bArr2);
                }
                blVar.f395660e = wl6Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            ek ekVar3 = new ek();
            if (bArr3 != null && bArr3.length > 0) {
                ekVar3.parseFrom(bArr3);
            }
            blVar.f395661f = ekVar3;
        }
        return 0;
    }
}
