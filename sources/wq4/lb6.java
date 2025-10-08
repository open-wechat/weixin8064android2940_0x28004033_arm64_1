package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class lb6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403934d;

    /* renamed from: e, reason: collision with root package name */
    public String f403935e;

    /* renamed from: f, reason: collision with root package name */
    public s44 f403936f;

    /* renamed from: g, reason: collision with root package name */
    public int f403937g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lb6)) {
            return false;
        }
        lb6 lb6Var = (lb6) fVar;
        return oy0.f.a(this.BaseRequest, lb6Var.BaseRequest) && oy0.f.a(this.f403934d, lb6Var.f403934d) && oy0.f.a(this.f403935e, lb6Var.f403935e) && oy0.f.a(this.f403936f, lb6Var.f403936f) && oy0.f.a(Integer.valueOf(this.f403937g), Integer.valueOf(lb6Var.f403937g));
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
            String str = this.f403934d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f403935e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            s44 s44Var = this.f403936f;
            if (s44Var != null) {
                aVar.i(4, s44Var.computeSize());
                this.f403936f.writeFields(aVar);
            }
            aVar.e(5, this.f403937g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f403934d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f403935e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            s44 s44Var2 = this.f403936f;
            if (s44Var2 != null) {
                i17 += gl5.a.i(4, s44Var2.computeSize());
            }
            return i17 + gl5.a.e(5, this.f403937g);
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
        lb6 lb6Var = (lb6) objArr[1];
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
                lb6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            lb6Var.f403934d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lb6Var.f403935e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            lb6Var.f403937g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            s44 s44Var3 = new s44();
            if (bArr2 != null && bArr2.length > 0) {
                s44Var3.parseFrom(bArr2);
            }
            lb6Var.f403936f = s44Var3;
        }
        return 0;
    }
}
