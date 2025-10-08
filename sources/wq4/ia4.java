package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ia4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401425d;

    /* renamed from: e, reason: collision with root package name */
    public long f401426e;

    /* renamed from: f, reason: collision with root package name */
    public String f401427f;

    /* renamed from: g, reason: collision with root package name */
    public String f401428g;

    /* renamed from: h, reason: collision with root package name */
    public String f401429h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ia4)) {
            return false;
        }
        ia4 ia4Var = (ia4) fVar;
        return oy0.f.a(this.BaseRequest, ia4Var.BaseRequest) && oy0.f.a(this.f401425d, ia4Var.f401425d) && oy0.f.a(Long.valueOf(this.f401426e), Long.valueOf(ia4Var.f401426e)) && oy0.f.a(this.f401427f, ia4Var.f401427f) && oy0.f.a(this.f401428g, ia4Var.f401428g) && oy0.f.a(this.f401429h, ia4Var.f401429h);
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
            String str = this.f401425d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f401426e);
            String str2 = this.f401427f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f401428g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f401429h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f401425d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iH = i17 + gl5.a.h(3, this.f401426e);
            String str6 = this.f401427f;
            if (str6 != null) {
                iH += gl5.a.j(4, str6);
            }
            String str7 = this.f401428g;
            if (str7 != null) {
                iH += gl5.a.j(5, str7);
            }
            String str8 = this.f401429h;
            return str8 != null ? iH + gl5.a.j(6, str8) : iH;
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
        ia4 ia4Var = (ia4) objArr[1];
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
                    ia4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ia4Var.f401425d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ia4Var.f401426e = aVar3.i(iIntValue);
                return 0;
            case 4:
                ia4Var.f401427f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ia4Var.f401428g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ia4Var.f401429h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
