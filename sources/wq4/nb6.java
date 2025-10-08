package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class nb6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405565d;

    /* renamed from: e, reason: collision with root package name */
    public String f405566e;

    /* renamed from: f, reason: collision with root package name */
    public s44 f405567f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nb6)) {
            return false;
        }
        nb6 nb6Var = (nb6) fVar;
        return oy0.f.a(this.BaseRequest, nb6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f405565d), Integer.valueOf(nb6Var.f405565d)) && oy0.f.a(this.f405566e, nb6Var.f405566e) && oy0.f.a(this.f405567f, nb6Var.f405567f);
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
            aVar.e(2, this.f405565d);
            String str = this.f405566e;
            if (str != null) {
                aVar.j(3, str);
            }
            s44 s44Var = this.f405567f;
            if (s44Var != null) {
                aVar.i(4, s44Var.computeSize());
                this.f405567f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405565d);
            String str2 = this.f405566e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            s44 s44Var2 = this.f405567f;
            return s44Var2 != null ? i17 + gl5.a.i(4, s44Var2.computeSize()) : i17;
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
        nb6 nb6Var = (nb6) objArr[1];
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
                nb6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            nb6Var.f405565d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nb6Var.f405566e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            s44 s44Var3 = new s44();
            if (bArr2 != null && bArr2.length > 0) {
                s44Var3.parseFrom(bArr2);
            }
            nb6Var.f405567f = s44Var3;
        }
        return 0;
    }
}
