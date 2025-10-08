package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class zl2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f416164d;

    /* renamed from: e, reason: collision with root package name */
    public String f416165e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416166f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416167g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zl2)) {
            return false;
        }
        zl2 zl2Var = (zl2) fVar;
        return oy0.f.a(this.BaseRequest, zl2Var.BaseRequest) && oy0.f.a(this.f416164d, zl2Var.f416164d) && oy0.f.a(this.f416165e, zl2Var.f416165e) && oy0.f.a(this.f416166f, zl2Var.f416166f) && oy0.f.a(this.f416167g, zl2Var.f416167g);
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
            rq0 rq0Var = this.f416164d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f416164d.writeFields(aVar);
            }
            String str = this.f416165e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f416166f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f416167g;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f416164d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str2 = this.f416165e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f416166f;
            if (gVar3 != null) {
                i17 += gl5.a.b(4, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f416167g;
            return gVar4 != null ? i17 + gl5.a.b(5, gVar4) : i17;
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
        zl2 zl2Var = (zl2) objArr[1];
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
                zl2Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                zl2Var.f416165e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                zl2Var.f416166f = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            zl2Var.f416167g = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            rq0 rq0Var3 = new rq0();
            if (bArr2 != null && bArr2.length > 0) {
                rq0Var3.parseFrom(bArr2);
            }
            zl2Var.f416164d = rq0Var3;
        }
        return 0;
    }
}
