package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402464d;

    /* renamed from: e, reason: collision with root package name */
    public String f402465e;

    /* renamed from: f, reason: collision with root package name */
    public String f402466f;

    /* renamed from: g, reason: collision with root package name */
    public String f402467g;

    /* renamed from: h, reason: collision with root package name */
    public String f402468h;

    /* renamed from: i, reason: collision with root package name */
    public String f402469i;

    /* renamed from: m, reason: collision with root package name */
    public String f402470m;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f402471n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f402472o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public int f402473p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jk)) {
            return false;
        }
        jk jkVar = (jk) fVar;
        return oy0.f.a(Integer.valueOf(this.f402464d), Integer.valueOf(jkVar.f402464d)) && oy0.f.a(this.f402465e, jkVar.f402465e) && oy0.f.a(this.f402466f, jkVar.f402466f) && oy0.f.a(this.f402467g, jkVar.f402467g) && oy0.f.a(this.f402468h, jkVar.f402468h) && oy0.f.a(this.f402469i, jkVar.f402469i) && oy0.f.a(this.f402470m, jkVar.f402470m) && oy0.f.a(this.f402471n, jkVar.f402471n) && oy0.f.a(this.f402472o, jkVar.f402472o) && oy0.f.a(Integer.valueOf(this.f402473p), Integer.valueOf(jkVar.f402473p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402472o;
        LinkedList linkedList2 = this.f402471n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402464d);
            String str = this.f402465e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402466f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402467g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f402468h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f402469i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f402470m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.g(8, 8, linkedList2);
            aVar.g(9, 1, linkedList);
            aVar.e(10, this.f402473p);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402464d) + 0;
            String str7 = this.f402465e;
            if (str7 != null) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f402466f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f402467g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f402468h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f402469i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f402470m;
            if (str12 != null) {
                iE += gl5.a.j(7, str12);
            }
            return iE + gl5.a.g(8, 8, linkedList2) + gl5.a.g(9, 1, linkedList) + gl5.a.e(10, this.f402473p);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        jk jkVar = (jk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jkVar.f402464d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jkVar.f402465e = aVar3.k(iIntValue);
                return 0;
            case 3:
                jkVar.f402466f = aVar3.k(iIntValue);
                return 0;
            case 4:
                jkVar.f402467g = aVar3.k(iIntValue);
                return 0;
            case 5:
                jkVar.f402468h = aVar3.k(iIntValue);
                return 0;
            case 6:
                jkVar.f402469i = aVar3.k(iIntValue);
                return 0;
            case 7:
                jkVar.f402470m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ik ikVar = new ik();
                    if (bArr2 != null && bArr2.length > 0) {
                        ikVar.parseFrom(bArr2);
                    }
                    jkVar.f402471n.add(ikVar);
                }
                return 0;
            case 9:
                jkVar.f402472o.add(aVar3.k(iIntValue));
                return 0;
            case 10:
                jkVar.f402473p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
