package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p27 extends df5 {

    /* renamed from: d */
    public String f407016d;

    /* renamed from: e */
    public int f407017e;

    /* renamed from: f */
    public int f407018f;

    /* renamed from: g */
    public int f407019g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p27)) {
            return false;
        }
        p27 p27Var = (p27) fVar;
        return oy0.f.a(this.BaseRequest, p27Var.BaseRequest) && oy0.f.a(this.f407016d, p27Var.f407016d) && oy0.f.a(Integer.valueOf(this.f407017e), Integer.valueOf(p27Var.f407017e)) && oy0.f.a(Integer.valueOf(this.f407018f), Integer.valueOf(p27Var.f407018f)) && oy0.f.a(Integer.valueOf(this.f407019g), Integer.valueOf(p27Var.f407019g));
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
            String str = this.f407016d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407017e);
            aVar.e(4, this.f407018f);
            aVar.e(5, this.f407019g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f407016d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f407017e) + gl5.a.e(4, this.f407018f) + gl5.a.e(5, this.f407019g);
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
        p27 p27Var = (p27) objArr[1];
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
                p27Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            p27Var.f407016d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            p27Var.f407017e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            p27Var.f407018f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        p27Var.f407019g = aVar3.g(iIntValue);
        return 0;
    }
}
