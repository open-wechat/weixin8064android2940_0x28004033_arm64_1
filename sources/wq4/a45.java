package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a45 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f394427d;

    /* renamed from: e, reason: collision with root package name */
    public int f394428e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f394429f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f394430g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394431h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f394432i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a45)) {
            return false;
        }
        a45 a45Var = (a45) fVar;
        return oy0.f.a(this.BaseRequest, a45Var.BaseRequest) && oy0.f.a(this.f394427d, a45Var.f394427d) && oy0.f.a(Integer.valueOf(this.f394428e), Integer.valueOf(a45Var.f394428e)) && oy0.f.a(this.f394429f, a45Var.f394429f) && oy0.f.a(Integer.valueOf(this.f394430g), Integer.valueOf(a45Var.f394430g)) && oy0.f.a(this.f394431h, a45Var.f394431h) && oy0.f.a(Boolean.valueOf(this.f394432i), Boolean.valueOf(a45Var.f394432i));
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
            String str = this.f394427d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f394428e);
            aVar.g(4, 1, this.f394429f);
            aVar.e(5, this.f394430g);
            com.tencent.mm.protobuf.g gVar = this.f394431h;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.a(7, this.f394432i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f394427d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f394428e) + gl5.a.g(4, 1, this.f394429f) + gl5.a.e(5, this.f394430g);
            com.tencent.mm.protobuf.g gVar2 = this.f394431h;
            if (gVar2 != null) {
                iE += gl5.a.b(6, gVar2);
            }
            return iE + gl5.a.a(7, this.f394432i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394429f.clear();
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
        a45 a45Var = (a45) objArr[1];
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
                    a45Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                a45Var.f394427d = aVar3.k(iIntValue);
                return 0;
            case 3:
                a45Var.f394428e = aVar3.g(iIntValue);
                return 0;
            case 4:
                a45Var.f394429f.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                a45Var.f394430g = aVar3.g(iIntValue);
                return 0;
            case 6:
                a45Var.f394431h = aVar3.d(iIntValue);
                return 0;
            case 7:
                a45Var.f394432i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
