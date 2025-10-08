package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ju4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402693d;

    /* renamed from: e, reason: collision with root package name */
    public String f402694e;

    /* renamed from: f, reason: collision with root package name */
    public String f402695f;

    /* renamed from: g, reason: collision with root package name */
    public String f402696g;

    /* renamed from: h, reason: collision with root package name */
    public String f402697h;

    /* renamed from: i, reason: collision with root package name */
    public String f402698i;

    /* renamed from: m, reason: collision with root package name */
    public String f402699m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ju4)) {
            return false;
        }
        ju4 ju4Var = (ju4) fVar;
        return oy0.f.a(this.BaseRequest, ju4Var.BaseRequest) && oy0.f.a(this.f402693d, ju4Var.f402693d) && oy0.f.a(this.f402694e, ju4Var.f402694e) && oy0.f.a(this.f402695f, ju4Var.f402695f) && oy0.f.a(this.f402696g, ju4Var.f402696g) && oy0.f.a(this.f402697h, ju4Var.f402697h) && oy0.f.a(this.f402698i, ju4Var.f402698i) && oy0.f.a(this.f402699m, ju4Var.f402699m);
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
            String str = this.f402693d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402694e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402695f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f402696g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f402697h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f402698i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f402699m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str8 = this.f402693d;
            if (str8 != null) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f402694e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f402695f;
            if (str10 != null) {
                i17 += gl5.a.j(4, str10);
            }
            String str11 = this.f402696g;
            if (str11 != null) {
                i17 += gl5.a.j(5, str11);
            }
            String str12 = this.f402697h;
            if (str12 != null) {
                i17 += gl5.a.j(6, str12);
            }
            String str13 = this.f402698i;
            if (str13 != null) {
                i17 += gl5.a.j(7, str13);
            }
            String str14 = this.f402699m;
            return str14 != null ? i17 + gl5.a.j(8, str14) : i17;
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
        ju4 ju4Var = (ju4) objArr[1];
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
                    ju4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ju4Var.f402693d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ju4Var.f402694e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ju4Var.f402695f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ju4Var.f402696g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ju4Var.f402697h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ju4Var.f402698i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ju4Var.f402699m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
