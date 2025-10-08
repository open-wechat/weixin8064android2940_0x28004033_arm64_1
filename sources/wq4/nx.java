package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nx extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f406103d;

    /* renamed from: e, reason: collision with root package name */
    public String f406104e;

    /* renamed from: f, reason: collision with root package name */
    public String f406105f;

    /* renamed from: g, reason: collision with root package name */
    public String f406106g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nx)) {
            return false;
        }
        nx nxVar = (nx) fVar;
        return oy0.f.a(this.BaseResponse, nxVar.BaseResponse) && oy0.f.a(this.f406103d, nxVar.f406103d) && oy0.f.a(this.f406104e, nxVar.f406104e) && oy0.f.a(this.f406105f, nxVar.f406105f) && oy0.f.a(this.f406106g, nxVar.f406106g);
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
            String str = this.f406103d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f406104e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f406105f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f406106g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f406103d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f406104e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f406105f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f406106g;
            return str8 != null ? i17 + gl5.a.j(5, str8) : i17;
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
        nx nxVar = (nx) objArr[1];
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
                nxVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            nxVar.f406103d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nxVar.f406104e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            nxVar.f406105f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        nxVar.f406106g = aVar3.k(iIntValue);
        return 0;
    }
}
