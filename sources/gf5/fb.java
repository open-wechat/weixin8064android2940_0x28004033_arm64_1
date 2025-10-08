package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes9.dex */
public class fb extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public bs f239930d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239931e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f239932f = new boolean[4];

    static {
        new fb();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fb)) {
            return false;
        }
        fb fbVar = (fb) fVar;
        return oy0.f.a(this.BaseRequest, fbVar.BaseRequest) && oy0.f.a(this.f239930d, fbVar.f239930d) && oy0.f.a(this.f239931e, fbVar.f239931e);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f239932f[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f239932f;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            bs bsVar = this.f239930d;
            if (bsVar != null && zArr[2]) {
                aVar.i(2, bsVar.computeSize());
                this.f239930d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f239931e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            bs bsVar2 = this.f239930d;
            if (bsVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, bsVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239931e;
            return (gVar2 == null || !zArr[3]) ? i17 : i17 + gl5.a.b(3, gVar2);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                wq4.jd jdVar3 = new wq4.jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                this.BaseRequest = jdVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f239931e = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            bs bsVar3 = new bs();
            if (bArr2 != null && bArr2.length > 0) {
                bsVar3.parseFrom(bArr2);
            }
            this.f239930d = bsVar3;
        }
        zArr[2] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (fb) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f239932f[1] = true;
        return this;
    }
}
