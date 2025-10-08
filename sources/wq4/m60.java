package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m60 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404690d;

    /* renamed from: e, reason: collision with root package name */
    public long f404691e;

    /* renamed from: f, reason: collision with root package name */
    public String f404692f;

    /* renamed from: g, reason: collision with root package name */
    public String f404693g;

    /* renamed from: h, reason: collision with root package name */
    public int f404694h;

    /* renamed from: i, reason: collision with root package name */
    public String f404695i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f404696m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m60)) {
            return false;
        }
        m60 m60Var = (m60) fVar;
        return oy0.f.a(this.BaseRequest, m60Var.BaseRequest) && oy0.f.a(this.f404690d, m60Var.f404690d) && oy0.f.a(Long.valueOf(this.f404691e), Long.valueOf(m60Var.f404691e)) && oy0.f.a(this.f404692f, m60Var.f404692f) && oy0.f.a(this.f404693g, m60Var.f404693g) && oy0.f.a(Integer.valueOf(this.f404694h), Integer.valueOf(m60Var.f404694h)) && oy0.f.a(this.f404695i, m60Var.f404695i) && oy0.f.a(Boolean.valueOf(this.f404696m), Boolean.valueOf(m60Var.f404696m));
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
            String str = this.f404690d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f404691e);
            String str2 = this.f404692f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f404693g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f404694h);
            String str4 = this.f404695i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.a(8, this.f404696m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f404690d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iH = i17 + gl5.a.h(3, this.f404691e);
            String str6 = this.f404692f;
            if (str6 != null) {
                iH += gl5.a.j(4, str6);
            }
            String str7 = this.f404693g;
            if (str7 != null) {
                iH += gl5.a.j(5, str7);
            }
            int iE = iH + gl5.a.e(6, this.f404694h);
            String str8 = this.f404695i;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            return iE + gl5.a.a(8, this.f404696m);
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
        m60 m60Var = (m60) objArr[1];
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
                    m60Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m60Var.f404690d = aVar3.k(iIntValue);
                return 0;
            case 3:
                m60Var.f404691e = aVar3.i(iIntValue);
                return 0;
            case 4:
                m60Var.f404692f = aVar3.k(iIntValue);
                return 0;
            case 5:
                m60Var.f404693g = aVar3.k(iIntValue);
                return 0;
            case 6:
                m60Var.f404694h = aVar3.g(iIntValue);
                return 0;
            case 7:
                m60Var.f404695i = aVar3.k(iIntValue);
                return 0;
            case 8:
                m60Var.f404696m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
