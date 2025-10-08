package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class cc4 extends df5 {

    /* renamed from: d */
    public cd f396308d;

    /* renamed from: e */
    public long f396309e;

    /* renamed from: f */
    public String f396310f;

    /* renamed from: g */
    public long f396311g;

    /* renamed from: h */
    public String f396312h;

    /* renamed from: i */
    public String f396313i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cc4)) {
            return false;
        }
        cc4 cc4Var = (cc4) fVar;
        return oy0.f.a(this.BaseRequest, cc4Var.BaseRequest) && oy0.f.a(this.f396308d, cc4Var.f396308d) && oy0.f.a(Long.valueOf(this.f396309e), Long.valueOf(cc4Var.f396309e)) && oy0.f.a(this.f396310f, cc4Var.f396310f) && oy0.f.a(Long.valueOf(this.f396311g), Long.valueOf(cc4Var.f396311g)) && oy0.f.a(this.f396312h, cc4Var.f396312h) && oy0.f.a(this.f396313i, cc4Var.f396313i);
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
            cd cdVar = this.f396308d;
            if (cdVar != null) {
                aVar.i(2, cdVar.computeSize());
                this.f396308d.writeFields(aVar);
            }
            aVar.h(3, this.f396309e);
            String str = this.f396310f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.h(5, this.f396311g);
            String str2 = this.f396312h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f396313i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            cd cdVar2 = this.f396308d;
            if (cdVar2 != null) {
                i17 += gl5.a.i(2, cdVar2.computeSize());
            }
            int iH = i17 + gl5.a.h(3, this.f396309e);
            String str4 = this.f396310f;
            if (str4 != null) {
                iH += gl5.a.j(4, str4);
            }
            int iH2 = iH + gl5.a.h(5, this.f396311g);
            String str5 = this.f396312h;
            if (str5 != null) {
                iH2 += gl5.a.j(6, str5);
            }
            String str6 = this.f396313i;
            return str6 != null ? iH2 + gl5.a.j(7, str6) : iH2;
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
        cc4 cc4Var = (cc4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    cc4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    cd cdVar3 = new cd();
                    if (bArr2 != null && bArr2.length > 0) {
                        cdVar3.parseFrom(bArr2);
                    }
                    cc4Var.f396308d = cdVar3;
                }
                return 0;
            case 3:
                cc4Var.f396309e = aVar3.i(iIntValue);
                return 0;
            case 4:
                cc4Var.f396310f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cc4Var.f396311g = aVar3.i(iIntValue);
                return 0;
            case 6:
                cc4Var.f396312h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cc4Var.f396313i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
