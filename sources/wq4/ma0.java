package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class ma0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f404794d;

    /* renamed from: e */
    public String f404795e;

    /* renamed from: f */
    public String f404796f;

    /* renamed from: g */
    public LinkedList f404797g = new LinkedList();

    /* renamed from: h */
    public String f404798h;

    /* renamed from: i */
    public String f404799i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ma0)) {
            return false;
        }
        ma0 ma0Var = (ma0) fVar;
        return oy0.f.a(this.f404794d, ma0Var.f404794d) && oy0.f.a(this.f404795e, ma0Var.f404795e) && oy0.f.a(this.f404796f, ma0Var.f404796f) && oy0.f.a(this.f404797g, ma0Var.f404797g) && oy0.f.a(this.f404798h, ma0Var.f404798h) && oy0.f.a(this.f404799i, ma0Var.f404799i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404794d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404795e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404796f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, this.f404797g);
            String str4 = this.f404798h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f404799i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f404794d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f404795e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f404796f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iG = iJ + gl5.a.g(4, 1, this.f404797g);
            String str9 = this.f404798h;
            if (str9 != null) {
                iG += gl5.a.j(5, str9);
            }
            String str10 = this.f404799i;
            return str10 != null ? iG + gl5.a.j(6, str10) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404797g.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        ma0 ma0Var = (ma0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ma0Var.f404794d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ma0Var.f404795e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ma0Var.f404796f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ma0Var.f404797g.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                ma0Var.f404798h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ma0Var.f404799i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
