package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sh3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409871d;

    /* renamed from: e, reason: collision with root package name */
    public pm f409872e;

    /* renamed from: f, reason: collision with root package name */
    public sn3 f409873f;

    /* renamed from: g, reason: collision with root package name */
    public gi4 f409874g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sh3)) {
            return false;
        }
        sh3 sh3Var = (sh3) fVar;
        return oy0.f.a(this.BaseResponse, sh3Var.BaseResponse) && oy0.f.a(this.f409871d, sh3Var.f409871d) && oy0.f.a(this.f409872e, sh3Var.f409872e) && oy0.f.a(this.f409873f, sh3Var.f409873f) && oy0.f.a(this.f409874g, sh3Var.f409874g);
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
            String str = this.f409871d;
            if (str != null) {
                aVar.j(2, str);
            }
            pm pmVar = this.f409872e;
            if (pmVar != null) {
                aVar.i(3, pmVar.computeSize());
                this.f409872e.writeFields(aVar);
            }
            sn3 sn3Var = this.f409873f;
            if (sn3Var != null) {
                aVar.i(4, sn3Var.computeSize());
                this.f409873f.writeFields(aVar);
            }
            gi4 gi4Var = this.f409874g;
            if (gi4Var != null) {
                aVar.i(5, gi4Var.computeSize());
                this.f409874g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f409871d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            pm pmVar2 = this.f409872e;
            if (pmVar2 != null) {
                i17 += gl5.a.i(3, pmVar2.computeSize());
            }
            sn3 sn3Var2 = this.f409873f;
            if (sn3Var2 != null) {
                i17 += gl5.a.i(4, sn3Var2.computeSize());
            }
            gi4 gi4Var2 = this.f409874g;
            return gi4Var2 != null ? i17 + gl5.a.i(5, gi4Var2.computeSize()) : i17;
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
        sh3 sh3Var = (sh3) objArr[1];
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
                sh3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            sh3Var.f409871d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                pm pmVar3 = new pm();
                if (bArr2 != null && bArr2.length > 0) {
                    pmVar3.parseFrom(bArr2);
                }
                sh3Var.f409872e = pmVar3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                sn3 sn3Var3 = new sn3();
                if (bArr3 != null && bArr3.length > 0) {
                    sn3Var3.parseFrom(bArr3);
                }
                sh3Var.f409873f = sn3Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            gi4 gi4Var3 = new gi4();
            if (bArr4 != null && bArr4.length > 0) {
                gi4Var3.parseFrom(bArr4);
            }
            sh3Var.f409874g = gi4Var3;
        }
        return 0;
    }
}
