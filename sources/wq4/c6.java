package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396182d;

    /* renamed from: e, reason: collision with root package name */
    public String f396183e;

    /* renamed from: f, reason: collision with root package name */
    public int f396184f;

    /* renamed from: g, reason: collision with root package name */
    public long f396185g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) fVar;
        return oy0.f.a(this.BaseRequest, c6Var.BaseRequest) && oy0.f.a(this.f396182d, c6Var.f396182d) && oy0.f.a(this.f396183e, c6Var.f396183e) && oy0.f.a(Integer.valueOf(this.f396184f), Integer.valueOf(c6Var.f396184f)) && oy0.f.a(Long.valueOf(this.f396185g), Long.valueOf(c6Var.f396185g));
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
            String str = this.f396182d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f396183e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f396184f);
            aVar.h(5, this.f396185g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f396182d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f396183e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f396184f) + gl5.a.h(5, this.f396185g);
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
        c6 c6Var = (c6) objArr[1];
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
                c6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            c6Var.f396182d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c6Var.f396183e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            c6Var.f396184f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        c6Var.f396185g = aVar3.i(iIntValue);
        return 0;
    }
}
