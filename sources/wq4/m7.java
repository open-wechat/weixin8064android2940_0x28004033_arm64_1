package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m7 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404720d;

    /* renamed from: e, reason: collision with root package name */
    public String f404721e;

    /* renamed from: f, reason: collision with root package name */
    public String f404722f;

    /* renamed from: g, reason: collision with root package name */
    public String f404723g;

    /* renamed from: h, reason: collision with root package name */
    public String f404724h;

    /* renamed from: i, reason: collision with root package name */
    public String f404725i;

    /* renamed from: m, reason: collision with root package name */
    public int f404726m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m7)) {
            return false;
        }
        m7 m7Var = (m7) fVar;
        return oy0.f.a(this.BaseRequest, m7Var.BaseRequest) && oy0.f.a(this.f404720d, m7Var.f404720d) && oy0.f.a(this.f404721e, m7Var.f404721e) && oy0.f.a(this.f404722f, m7Var.f404722f) && oy0.f.a(this.f404723g, m7Var.f404723g) && oy0.f.a(this.f404724h, m7Var.f404724h) && oy0.f.a(this.f404725i, m7Var.f404725i) && oy0.f.a(Integer.valueOf(this.f404726m), Integer.valueOf(m7Var.f404726m));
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
            String str = this.f404720d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f404721e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f404722f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f404723g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f404724h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f404725i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f404726m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f404720d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f404721e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f404722f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f404723g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f404724h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            String str12 = this.f404725i;
            if (str12 != null) {
                i17 += gl5.a.j(7, str12);
            }
            return i17 + gl5.a.e(8, this.f404726m);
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
        m7 m7Var = (m7) objArr[1];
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
                    m7Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                m7Var.f404720d = aVar3.k(iIntValue);
                return 0;
            case 3:
                m7Var.f404721e = aVar3.k(iIntValue);
                return 0;
            case 4:
                m7Var.f404722f = aVar3.k(iIntValue);
                return 0;
            case 5:
                m7Var.f404723g = aVar3.k(iIntValue);
                return 0;
            case 6:
                m7Var.f404724h = aVar3.k(iIntValue);
                return 0;
            case 7:
                m7Var.f404725i = aVar3.k(iIntValue);
                return 0;
            case 8:
                m7Var.f404726m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
