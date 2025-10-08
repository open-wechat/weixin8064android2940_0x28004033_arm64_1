package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class je0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402295d;

    /* renamed from: e, reason: collision with root package name */
    public int f402296e;

    /* renamed from: f, reason: collision with root package name */
    public int f402297f;

    /* renamed from: g, reason: collision with root package name */
    public int f402298g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f402299h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public int f402300i;

    /* renamed from: m, reason: collision with root package name */
    public int f402301m;

    /* renamed from: n, reason: collision with root package name */
    public String f402302n;

    /* renamed from: o, reason: collision with root package name */
    public String f402303o;

    /* renamed from: p, reason: collision with root package name */
    public int f402304p;

    /* renamed from: q, reason: collision with root package name */
    public int f402305q;

    /* renamed from: r, reason: collision with root package name */
    public String f402306r;

    /* renamed from: s, reason: collision with root package name */
    public int f402307s;

    /* renamed from: t, reason: collision with root package name */
    public String f402308t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof je0)) {
            return false;
        }
        je0 je0Var = (je0) fVar;
        return oy0.f.a(this.f402295d, je0Var.f402295d) && oy0.f.a(Integer.valueOf(this.f402296e), Integer.valueOf(je0Var.f402296e)) && oy0.f.a(Integer.valueOf(this.f402297f), Integer.valueOf(je0Var.f402297f)) && oy0.f.a(Integer.valueOf(this.f402298g), Integer.valueOf(je0Var.f402298g)) && oy0.f.a(this.f402299h, je0Var.f402299h) && oy0.f.a(Integer.valueOf(this.f402300i), Integer.valueOf(je0Var.f402300i)) && oy0.f.a(Integer.valueOf(this.f402301m), Integer.valueOf(je0Var.f402301m)) && oy0.f.a(this.f402302n, je0Var.f402302n) && oy0.f.a(this.f402303o, je0Var.f402303o) && oy0.f.a(Integer.valueOf(this.f402304p), Integer.valueOf(je0Var.f402304p)) && oy0.f.a(Integer.valueOf(this.f402305q), Integer.valueOf(je0Var.f402305q)) && oy0.f.a(this.f402306r, je0Var.f402306r) && oy0.f.a(Integer.valueOf(this.f402307s), Integer.valueOf(je0Var.f402307s)) && oy0.f.a(this.f402308t, je0Var.f402308t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402299h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402295d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f402296e);
            aVar.e(3, this.f402297f);
            aVar.e(4, this.f402298g);
            aVar.g(5, 8, linkedList);
            aVar.e(6, this.f402300i);
            aVar.e(7, this.f402301m);
            String str2 = this.f402302n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f402303o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f402304p);
            aVar.e(11, this.f402305q);
            String str4 = this.f402306r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.e(13, this.f402307s);
            String str5 = this.f402308t;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f402295d;
            int iJ = (str6 != null ? gl5.a.j(1, str6) + 0 : 0) + gl5.a.e(2, this.f402296e) + gl5.a.e(3, this.f402297f) + gl5.a.e(4, this.f402298g) + gl5.a.g(5, 8, linkedList) + gl5.a.e(6, this.f402300i) + gl5.a.e(7, this.f402301m);
            String str7 = this.f402302n;
            if (str7 != null) {
                iJ += gl5.a.j(8, str7);
            }
            String str8 = this.f402303o;
            if (str8 != null) {
                iJ += gl5.a.j(9, str8);
            }
            int iE = iJ + gl5.a.e(10, this.f402304p) + gl5.a.e(11, this.f402305q);
            String str9 = this.f402306r;
            if (str9 != null) {
                iE += gl5.a.j(12, str9);
            }
            int iE2 = iE + gl5.a.e(13, this.f402307s);
            String str10 = this.f402308t;
            return str10 != null ? iE2 + gl5.a.j(14, str10) : iE2;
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
        je0 je0Var = (je0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                je0Var.f402295d = aVar3.k(iIntValue);
                return 0;
            case 2:
                je0Var.f402296e = aVar3.g(iIntValue);
                return 0;
            case 3:
                je0Var.f402297f = aVar3.g(iIntValue);
                return 0;
            case 4:
                je0Var.f402298g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ee0 ee0Var = new ee0();
                    if (bArr2 != null && bArr2.length > 0) {
                        ee0Var.parseFrom(bArr2);
                    }
                    je0Var.f402299h.add(ee0Var);
                }
                return 0;
            case 6:
                je0Var.f402300i = aVar3.g(iIntValue);
                return 0;
            case 7:
                je0Var.f402301m = aVar3.g(iIntValue);
                return 0;
            case 8:
                je0Var.f402302n = aVar3.k(iIntValue);
                return 0;
            case 9:
                je0Var.f402303o = aVar3.k(iIntValue);
                return 0;
            case 10:
                je0Var.f402304p = aVar3.g(iIntValue);
                return 0;
            case 11:
                je0Var.f402305q = aVar3.g(iIntValue);
                return 0;
            case 12:
                je0Var.f402306r = aVar3.k(iIntValue);
                return 0;
            case 13:
                je0Var.f402307s = aVar3.g(iIntValue);
                return 0;
            case 14:
                je0Var.f402308t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
