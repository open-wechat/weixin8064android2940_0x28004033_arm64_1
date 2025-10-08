package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f395379d;

    /* renamed from: e */
    public String f395380e;

    /* renamed from: f */
    public String f395381f;

    /* renamed from: g */
    public int f395382g;

    /* renamed from: h */
    public String f395383h;

    /* renamed from: i */
    public String f395384i;

    /* renamed from: m */
    public String f395385m;

    /* renamed from: n */
    public final LinkedList f395386n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b96)) {
            return false;
        }
        b96 b96Var = (b96) fVar;
        return oy0.f.a(this.f395379d, b96Var.f395379d) && oy0.f.a(this.f395380e, b96Var.f395380e) && oy0.f.a(this.f395381f, b96Var.f395381f) && oy0.f.a(Integer.valueOf(this.f395382g), Integer.valueOf(b96Var.f395382g)) && oy0.f.a(this.f395383h, b96Var.f395383h) && oy0.f.a(this.f395384i, b96Var.f395384i) && oy0.f.a(this.f395385m, b96Var.f395385m) && oy0.f.a(this.f395386n, b96Var.f395386n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395386n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395379d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395380e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f395381f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f395382g);
            String str4 = this.f395383h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f395384i;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f395385m;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            aVar.g(10, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f395379d;
            int iJ = str7 != null ? 0 + gl5.a.j(2, str7) : 0;
            String str8 = this.f395380e;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f395381f;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            int iE = iJ + gl5.a.e(5, this.f395382g);
            String str10 = this.f395383h;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f395384i;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            String str12 = this.f395385m;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            return iE + gl5.a.g(10, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        b96 b96Var = (b96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 2:
                b96Var.f395379d = aVar3.k(iIntValue);
                return 0;
            case 3:
                b96Var.f395380e = aVar3.k(iIntValue);
                return 0;
            case 4:
                b96Var.f395381f = aVar3.k(iIntValue);
                return 0;
            case 5:
                b96Var.f395382g = aVar3.g(iIntValue);
                return 0;
            case 6:
                b96Var.f395383h = aVar3.k(iIntValue);
                return 0;
            case 7:
            default:
                return -1;
            case 8:
                b96Var.f395384i = aVar3.k(iIntValue);
                return 0;
            case 9:
                b96Var.f395385m = aVar3.k(iIntValue);
                return 0;
            case 10:
                b96Var.f395386n.add(aVar3.k(iIntValue));
                return 0;
        }
    }
}
