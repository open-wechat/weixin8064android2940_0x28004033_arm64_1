package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class b05 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public ra4 f395205d;

    /* renamed from: e, reason: collision with root package name */
    public String f395206e;

    /* renamed from: f, reason: collision with root package name */
    public String f395207f;

    /* renamed from: g, reason: collision with root package name */
    public gy6 f395208g;

    /* renamed from: h, reason: collision with root package name */
    public bq3 f395209h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b05)) {
            return false;
        }
        b05 b05Var = (b05) fVar;
        return oy0.f.a(this.BaseResponse, b05Var.BaseResponse) && oy0.f.a(this.f395205d, b05Var.f395205d) && oy0.f.a(this.f395206e, b05Var.f395206e) && oy0.f.a(this.f395207f, b05Var.f395207f) && oy0.f.a(this.f395208g, b05Var.f395208g) && oy0.f.a(this.f395209h, b05Var.f395209h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            ra4 ra4Var = this.f395205d;
            if (ra4Var != null) {
                aVar.i(2, ra4Var.computeSize());
                this.f395205d.writeFields(aVar);
            }
            String str = this.f395206e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f395207f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            gy6 gy6Var = this.f395208g;
            if (gy6Var != null) {
                aVar.i(5, gy6Var.computeSize());
                this.f395208g.writeFields(aVar);
            }
            bq3 bq3Var = this.f395209h;
            if (bq3Var != null) {
                aVar.i(100, bq3Var.computeSize());
                this.f395209h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ra4 ra4Var2 = this.f395205d;
            if (ra4Var2 != null) {
                i17 += gl5.a.i(2, ra4Var2.computeSize());
            }
            String str3 = this.f395206e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f395207f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            gy6 gy6Var2 = this.f395208g;
            if (gy6Var2 != null) {
                i17 += gl5.a.i(5, gy6Var2.computeSize());
            }
            bq3 bq3Var2 = this.f395209h;
            return bq3Var2 != null ? i17 + gl5.a.i(100, bq3Var2.computeSize()) : i17;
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
        b05 b05Var = (b05) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                b05Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ra4 ra4Var3 = new ra4();
                if (bArr2 != null && bArr2.length > 0) {
                    ra4Var3.parseFrom(bArr2);
                }
                b05Var.f395205d = ra4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            b05Var.f395206e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            b05Var.f395207f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                gy6 gy6Var3 = new gy6();
                if (bArr3 != null && bArr3.length > 0) {
                    gy6Var3.parseFrom(bArr3);
                }
                b05Var.f395208g = gy6Var3;
            }
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            bq3 bq3Var3 = new bq3();
            if (bArr4 != null && bArr4.length > 0) {
                bq3Var3.parseFrom(bArr4);
            }
            b05Var.f395209h = bq3Var3;
        }
        return 0;
    }
}
