package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class or5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f406757d;

    /* renamed from: e, reason: collision with root package name */
    public int f406758e;

    /* renamed from: f, reason: collision with root package name */
    public int f406759f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f406760g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof or5)) {
            return false;
        }
        or5 or5Var = (or5) fVar;
        return oy0.f.a(this.BaseRequest, or5Var.BaseRequest) && oy0.f.a(this.f406757d, or5Var.f406757d) && oy0.f.a(Integer.valueOf(this.f406758e), Integer.valueOf(or5Var.f406758e)) && oy0.f.a(Integer.valueOf(this.f406759f), Integer.valueOf(or5Var.f406759f)) && oy0.f.a(this.f406760g, or5Var.f406760g);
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
            String str = this.f406757d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f406758e);
            aVar.e(4, this.f406759f);
            aVar.k(5, 2, this.f406760g);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f406757d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f406758e) + gl5.a.e(4, this.f406759f) + gl5.a.k(5, 2, this.f406760g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406760g.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        or5 or5Var = (or5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                or5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            or5Var.f406757d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            or5Var.f406758e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            or5Var.f406759f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        byte[] bArr3 = aVar3.d(iIntValue).f181696a;
        jl5.a aVar4 = new jl5.a(bArr3, 0, bArr3.length);
        LinkedList linkedList = new LinkedList();
        while (aVar4.f280927c < aVar4.f280926b) {
            linkedList.add(Integer.valueOf(aVar4.f()));
        }
        or5Var.f406760g = linkedList;
        return 0;
    }
}
