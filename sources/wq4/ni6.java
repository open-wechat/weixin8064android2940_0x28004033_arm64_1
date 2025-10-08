package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ni6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405677d;

    /* renamed from: e, reason: collision with root package name */
    public String f405678e;

    /* renamed from: f, reason: collision with root package name */
    public int f405679f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f405680g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f405681h;

    /* renamed from: i, reason: collision with root package name */
    public String f405682i;

    /* renamed from: m, reason: collision with root package name */
    public String f405683m;

    /* renamed from: n, reason: collision with root package name */
    public int f405684n;

    /* renamed from: o, reason: collision with root package name */
    public String f405685o;

    /* renamed from: p, reason: collision with root package name */
    public String f405686p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ni6)) {
            return false;
        }
        ni6 ni6Var = (ni6) fVar;
        return oy0.f.a(this.f405677d, ni6Var.f405677d) && oy0.f.a(this.f405678e, ni6Var.f405678e) && oy0.f.a(Integer.valueOf(this.f405679f), Integer.valueOf(ni6Var.f405679f)) && oy0.f.a(this.f405680g, ni6Var.f405680g) && oy0.f.a(Integer.valueOf(this.f405681h), Integer.valueOf(ni6Var.f405681h)) && oy0.f.a(this.f405682i, ni6Var.f405682i) && oy0.f.a(this.f405683m, ni6Var.f405683m) && oy0.f.a(Integer.valueOf(this.f405684n), Integer.valueOf(ni6Var.f405684n)) && oy0.f.a(this.f405685o, ni6Var.f405685o) && oy0.f.a(this.f405686p, ni6Var.f405686p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405680g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405677d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405678e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f405679f);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f405681h);
            String str3 = this.f405682i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f405683m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f405684n);
            String str5 = this.f405685o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f405686p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f405677d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f405678e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f405679f) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f405681h);
            String str9 = this.f405682i;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f405683m;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f405684n);
            String str11 = this.f405685o;
            if (str11 != null) {
                iE2 += gl5.a.j(9, str11);
            }
            String str12 = this.f405686p;
            return str12 != null ? iE2 + gl5.a.j(10, str12) : iE2;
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
        ni6 ni6Var = (ni6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ni6Var.f405677d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ni6Var.f405678e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ni6Var.f405679f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    oi6 oi6Var = new oi6();
                    if (bArr2 != null && bArr2.length > 0) {
                        oi6Var.parseFrom(bArr2);
                    }
                    ni6Var.f405680g.add(oi6Var);
                }
                return 0;
            case 5:
                ni6Var.f405681h = aVar3.g(iIntValue);
                return 0;
            case 6:
                ni6Var.f405682i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ni6Var.f405683m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ni6Var.f405684n = aVar3.g(iIntValue);
                return 0;
            case 9:
                ni6Var.f405685o = aVar3.k(iIntValue);
                return 0;
            case 10:
                ni6Var.f405686p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
