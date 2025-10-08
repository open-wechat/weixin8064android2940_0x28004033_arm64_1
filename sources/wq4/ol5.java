package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class ol5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406653d;

    /* renamed from: e, reason: collision with root package name */
    public int f406654e;

    /* renamed from: f, reason: collision with root package name */
    public int f406655f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f406656g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f406657h;

    /* renamed from: i, reason: collision with root package name */
    public int f406658i;

    /* renamed from: m, reason: collision with root package name */
    public String f406659m;

    /* renamed from: n, reason: collision with root package name */
    public String f406660n;

    /* renamed from: o, reason: collision with root package name */
    public int f406661o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ol5)) {
            return false;
        }
        ol5 ol5Var = (ol5) fVar;
        return oy0.f.a(this.f406653d, ol5Var.f406653d) && oy0.f.a(Integer.valueOf(this.f406654e), Integer.valueOf(ol5Var.f406654e)) && oy0.f.a(Integer.valueOf(this.f406655f), Integer.valueOf(ol5Var.f406655f)) && oy0.f.a(this.f406656g, ol5Var.f406656g) && oy0.f.a(this.f406657h, ol5Var.f406657h) && oy0.f.a(Integer.valueOf(this.f406658i), Integer.valueOf(ol5Var.f406658i)) && oy0.f.a(this.f406659m, ol5Var.f406659m) && oy0.f.a(this.f406660n, ol5Var.f406660n) && oy0.f.a(Integer.valueOf(this.f406661o), Integer.valueOf(ol5Var.f406661o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406653d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f406654e);
            aVar.e(3, this.f406655f);
            aVar.g(4, 1, this.f406656g);
            String str2 = this.f406657h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f406658i);
            String str3 = this.f406659m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f406660n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f406661o);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f406653d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f406654e) + gl5.a.e(3, this.f406655f) + gl5.a.g(4, 1, this.f406656g);
            String str6 = this.f406657h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            int iE = iJ + gl5.a.e(6, this.f406658i);
            String str7 = this.f406659m;
            if (str7 != null) {
                iE += gl5.a.j(7, str7);
            }
            String str8 = this.f406660n;
            if (str8 != null) {
                iE += gl5.a.j(8, str8);
            }
            return iE + gl5.a.e(9, this.f406661o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f406656g.clear();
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
        ol5 ol5Var = (ol5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ol5Var.f406653d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ol5Var.f406654e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ol5Var.f406655f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ol5Var.f406656g.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                ol5Var.f406657h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ol5Var.f406658i = aVar3.g(iIntValue);
                return 0;
            case 7:
                ol5Var.f406659m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ol5Var.f406660n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ol5Var.f406661o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
