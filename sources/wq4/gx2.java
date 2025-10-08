package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gx2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f400351d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f400352e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f400353f;

    /* renamed from: g, reason: collision with root package name */
    public String f400354g;

    /* renamed from: h, reason: collision with root package name */
    public int f400355h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gx2)) {
            return false;
        }
        gx2 gx2Var = (gx2) fVar;
        return oy0.f.a(this.BaseRequest, gx2Var.BaseRequest) && oy0.f.a(this.f400351d, gx2Var.f400351d) && oy0.f.a(this.f400352e, gx2Var.f400352e) && oy0.f.a(this.f400353f, gx2Var.f400353f) && oy0.f.a(this.f400354g, gx2Var.f400354g) && oy0.f.a(Integer.valueOf(this.f400355h), Integer.valueOf(gx2Var.f400355h));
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
            aVar.g(2, 1, this.f400351d);
            aVar.g(3, 1, this.f400352e);
            String str = this.f400353f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f400354g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f400355h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, this.f400351d) + gl5.a.g(3, 1, this.f400352e);
            String str3 = this.f400353f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            String str4 = this.f400354g;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            return i17 + gl5.a.e(6, this.f400355h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400351d.clear();
            this.f400352e.clear();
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
        gx2 gx2Var = (gx2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    gx2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gx2Var.f400351d.add(aVar3.k(iIntValue));
                return 0;
            case 3:
                gx2Var.f400352e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                gx2Var.f400353f = aVar3.k(iIntValue);
                return 0;
            case 5:
                gx2Var.f400354g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gx2Var.f400355h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
