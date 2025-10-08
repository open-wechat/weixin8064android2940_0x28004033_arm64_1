package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class et4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398501d;

    /* renamed from: e, reason: collision with root package name */
    public gt4 f398502e;

    /* renamed from: f, reason: collision with root package name */
    public int f398503f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398504g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof et4)) {
            return false;
        }
        et4 et4Var = (et4) fVar;
        return oy0.f.a(this.BaseRequest, et4Var.BaseRequest) && oy0.f.a(this.f398501d, et4Var.f398501d) && oy0.f.a(this.f398502e, et4Var.f398502e) && oy0.f.a(Integer.valueOf(this.f398503f), Integer.valueOf(et4Var.f398503f)) && oy0.f.a(this.f398504g, et4Var.f398504g);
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
            String str = this.f398501d;
            if (str != null) {
                aVar.j(2, str);
            }
            gt4 gt4Var = this.f398502e;
            if (gt4Var != null) {
                aVar.i(3, gt4Var.computeSize());
                this.f398502e.writeFields(aVar);
            }
            aVar.e(4, this.f398503f);
            com.tencent.mm.protobuf.g gVar = this.f398504g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f398501d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            gt4 gt4Var2 = this.f398502e;
            if (gt4Var2 != null) {
                i17 += gl5.a.i(3, gt4Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f398503f);
            com.tencent.mm.protobuf.g gVar2 = this.f398504g;
            return gVar2 != null ? iE + gl5.a.b(5, gVar2) : iE;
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
        et4 et4Var = (et4) objArr[1];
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
                et4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            et4Var.f398501d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                et4Var.f398503f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            et4Var.f398504g = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            gt4 gt4Var3 = new gt4();
            if (bArr2 != null && bArr2.length > 0) {
                gt4Var3.parseFrom(bArr2);
            }
            et4Var.f398502e = gt4Var3;
        }
        return 0;
    }
}
