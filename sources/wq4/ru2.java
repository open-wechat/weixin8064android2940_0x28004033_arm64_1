package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ru2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409286d;

    /* renamed from: e, reason: collision with root package name */
    public String f409287e;

    /* renamed from: f, reason: collision with root package name */
    public String f409288f;

    /* renamed from: g, reason: collision with root package name */
    public String f409289g;

    /* renamed from: h, reason: collision with root package name */
    public String f409290h;

    /* renamed from: i, reason: collision with root package name */
    public String f409291i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ru2)) {
            return false;
        }
        ru2 ru2Var = (ru2) fVar;
        return oy0.f.a(this.BaseRequest, ru2Var.BaseRequest) && oy0.f.a(this.f409286d, ru2Var.f409286d) && oy0.f.a(this.f409287e, ru2Var.f409287e) && oy0.f.a(this.f409288f, ru2Var.f409288f) && oy0.f.a(this.f409289g, ru2Var.f409289g) && oy0.f.a(this.f409290h, ru2Var.f409290h) && oy0.f.a(this.f409291i, ru2Var.f409291i);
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
            String str = this.f409286d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409287e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409288f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f409289g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f409290h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f409291i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f409286d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f409287e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f409288f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f409289g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f409290h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            String str12 = this.f409291i;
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
        ru2 ru2Var = (ru2) objArr[1];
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
                    ru2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ru2Var.f409286d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ru2Var.f409287e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ru2Var.f409288f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ru2Var.f409289g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ru2Var.f409290h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ru2Var.f409291i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
