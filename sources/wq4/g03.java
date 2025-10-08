package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g03 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399545d;

    /* renamed from: e, reason: collision with root package name */
    public String f399546e;

    /* renamed from: f, reason: collision with root package name */
    public String f399547f;

    /* renamed from: g, reason: collision with root package name */
    public long f399548g;

    /* renamed from: h, reason: collision with root package name */
    public long f399549h;

    /* renamed from: i, reason: collision with root package name */
    public long f399550i;

    /* renamed from: m, reason: collision with root package name */
    public String f399551m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g03)) {
            return false;
        }
        g03 g03Var = (g03) fVar;
        return oy0.f.a(this.BaseRequest, g03Var.BaseRequest) && oy0.f.a(this.f399545d, g03Var.f399545d) && oy0.f.a(this.f399546e, g03Var.f399546e) && oy0.f.a(this.f399547f, g03Var.f399547f) && oy0.f.a(Long.valueOf(this.f399548g), Long.valueOf(g03Var.f399548g)) && oy0.f.a(Long.valueOf(this.f399549h), Long.valueOf(g03Var.f399549h)) && oy0.f.a(Long.valueOf(this.f399550i), Long.valueOf(g03Var.f399550i)) && oy0.f.a(this.f399551m, g03Var.f399551m);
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
            String str = this.f399545d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399546e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399547f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.h(5, this.f399548g);
            aVar.h(6, this.f399549h);
            aVar.h(7, this.f399550i);
            String str4 = this.f399551m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f399545d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f399546e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f399547f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iH = i17 + gl5.a.h(5, this.f399548g) + gl5.a.h(6, this.f399549h) + gl5.a.h(7, this.f399550i);
            String str8 = this.f399551m;
            return str8 != null ? iH + gl5.a.j(8, str8) : iH;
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
        g03 g03Var = (g03) objArr[1];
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
                    g03Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                g03Var.f399545d = aVar3.k(iIntValue);
                return 0;
            case 3:
                g03Var.f399546e = aVar3.k(iIntValue);
                return 0;
            case 4:
                g03Var.f399547f = aVar3.k(iIntValue);
                return 0;
            case 5:
                g03Var.f399548g = aVar3.i(iIntValue);
                return 0;
            case 6:
                g03Var.f399549h = aVar3.i(iIntValue);
                return 0;
            case 7:
                g03Var.f399550i = aVar3.i(iIntValue);
                return 0;
            case 8:
                g03Var.f399551m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
