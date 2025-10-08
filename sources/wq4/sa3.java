package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sa3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ra3 f409750d;

    /* renamed from: e, reason: collision with root package name */
    public int f409751e;

    /* renamed from: f, reason: collision with root package name */
    public qa3 f409752f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f409753g;

    /* renamed from: h, reason: collision with root package name */
    public String f409754h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sa3)) {
            return false;
        }
        sa3 sa3Var = (sa3) fVar;
        return oy0.f.a(this.f409750d, sa3Var.f409750d) && oy0.f.a(Integer.valueOf(this.f409751e), Integer.valueOf(sa3Var.f409751e)) && oy0.f.a(this.f409752f, sa3Var.f409752f) && oy0.f.a(this.f409753g, sa3Var.f409753g) && oy0.f.a(this.f409754h, sa3Var.f409754h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ra3 ra3Var = this.f409750d;
            if (ra3Var != null) {
                aVar.i(1, ra3Var.computeSize());
                this.f409750d.writeFields(aVar);
            }
            aVar.e(2, this.f409751e);
            qa3 qa3Var = this.f409752f;
            if (qa3Var != null) {
                aVar.i(3, qa3Var.computeSize());
                this.f409752f.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f409753g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str = this.f409754h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            ra3 ra3Var2 = this.f409750d;
            int i17 = (ra3Var2 != null ? 0 + gl5.a.i(1, ra3Var2.computeSize()) : 0) + gl5.a.e(2, this.f409751e);
            qa3 qa3Var2 = this.f409752f;
            if (qa3Var2 != null) {
                i17 += gl5.a.i(3, qa3Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f409753g;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            String str2 = this.f409754h;
            return str2 != null ? i17 + gl5.a.j(5, str2) : i17;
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
        sa3 sa3Var = (sa3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ra3 ra3Var3 = new ra3();
                if (bArr != null && bArr.length > 0) {
                    ra3Var3.parseFrom(bArr);
                }
                sa3Var.f409750d = ra3Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            sa3Var.f409751e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                sa3Var.f409753g = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            sa3Var.f409754h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            qa3 qa3Var3 = new qa3();
            if (bArr2 != null && bArr2.length > 0) {
                qa3Var3.parseFrom(bArr2);
            }
            sa3Var.f409752f = qa3Var3;
        }
        return 0;
    }
}
