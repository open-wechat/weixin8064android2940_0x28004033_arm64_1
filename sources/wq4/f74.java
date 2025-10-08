package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class f74 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398849d;

    /* renamed from: e, reason: collision with root package name */
    public String f398850e;

    /* renamed from: f, reason: collision with root package name */
    public String f398851f;

    /* renamed from: g, reason: collision with root package name */
    public String f398852g;

    /* renamed from: h, reason: collision with root package name */
    public String f398853h;

    /* renamed from: i, reason: collision with root package name */
    public String f398854i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f74)) {
            return false;
        }
        f74 f74Var = (f74) fVar;
        return oy0.f.a(this.BaseRequest, f74Var.BaseRequest) && oy0.f.a(this.f398849d, f74Var.f398849d) && oy0.f.a(this.f398850e, f74Var.f398850e) && oy0.f.a(this.f398851f, f74Var.f398851f) && oy0.f.a(this.f398852g, f74Var.f398852g) && oy0.f.a(this.f398853h, f74Var.f398853h) && oy0.f.a(this.f398854i, f74Var.f398854i);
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
            String str = this.f398849d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f398850e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f398851f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f398852g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f398853h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f398854i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f398849d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f398850e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f398851f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f398852g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f398853h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            String str12 = this.f398854i;
            return str12 != null ? i17 + gl5.a.j(7, str12) : i17;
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
        f74 f74Var = (f74) objArr[1];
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
                    f74Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                f74Var.f398849d = aVar3.k(iIntValue);
                return 0;
            case 3:
                f74Var.f398850e = aVar3.k(iIntValue);
                return 0;
            case 4:
                f74Var.f398851f = aVar3.k(iIntValue);
                return 0;
            case 5:
                f74Var.f398852g = aVar3.k(iIntValue);
                return 0;
            case 6:
                f74Var.f398853h = aVar3.k(iIntValue);
                return 0;
            case 7:
                f74Var.f398854i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
