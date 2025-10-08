package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a05 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public ra4 f394340d;

    /* renamed from: e, reason: collision with root package name */
    public String f394341e;

    /* renamed from: f, reason: collision with root package name */
    public String f394342f;

    /* renamed from: g, reason: collision with root package name */
    public String f394343g;

    /* renamed from: h, reason: collision with root package name */
    public bq3 f394344h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a05)) {
            return false;
        }
        a05 a05Var = (a05) fVar;
        return oy0.f.a(this.BaseResponse, a05Var.BaseResponse) && oy0.f.a(this.f394340d, a05Var.f394340d) && oy0.f.a(this.f394341e, a05Var.f394341e) && oy0.f.a(this.f394342f, a05Var.f394342f) && oy0.f.a(this.f394343g, a05Var.f394343g) && oy0.f.a(this.f394344h, a05Var.f394344h);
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
            ra4 ra4Var = this.f394340d;
            if (ra4Var != null) {
                aVar.i(2, ra4Var.computeSize());
                this.f394340d.writeFields(aVar);
            }
            String str = this.f394341e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f394342f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f394343g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            bq3 bq3Var = this.f394344h;
            if (bq3Var != null) {
                aVar.i(100, bq3Var.computeSize());
                this.f394344h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ra4 ra4Var2 = this.f394340d;
            if (ra4Var2 != null) {
                i17 += gl5.a.i(2, ra4Var2.computeSize());
            }
            String str4 = this.f394341e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f394342f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f394343g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            bq3 bq3Var2 = this.f394344h;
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
        a05 a05Var = (a05) objArr[1];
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
                a05Var.BaseResponse = kdVar3;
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
                a05Var.f394340d = ra4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            a05Var.f394341e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            a05Var.f394342f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            a05Var.f394343g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            bq3 bq3Var3 = new bq3();
            if (bArr3 != null && bArr3.length > 0) {
                bq3Var3.parseFrom(bArr3);
            }
            a05Var.f394344h = bq3Var3;
        }
        return 0;
    }
}
