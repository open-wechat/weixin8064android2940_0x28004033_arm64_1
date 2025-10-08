package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class pm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: m */
    public int f407508m;

    /* renamed from: n */
    public int f407509n;

    /* renamed from: d */
    public String f407502d = "";

    /* renamed from: e */
    public String f407503e = "";

    /* renamed from: f */
    public String f407504f = "";

    /* renamed from: g */
    public String f407505g = "";

    /* renamed from: h */
    public String f407506h = "";

    /* renamed from: i */
    public int f407507i = 0;

    /* renamed from: o */
    public long f407510o = 0;

    /* renamed from: p */
    public long f407511p = 0;

    /* renamed from: q */
    public int f407512q = 0;

    /* renamed from: r */
    public final LinkedList f407513r = new LinkedList();

    /* renamed from: s */
    public final LinkedList f407514s = new LinkedList();

    /* renamed from: t */
    public boolean f407515t = true;

    /* renamed from: u */
    public int f407516u = -1;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pm6)) {
            return false;
        }
        pm6 pm6Var = (pm6) fVar;
        return oy0.f.a(this.f407502d, pm6Var.f407502d) && oy0.f.a(this.f407503e, pm6Var.f407503e) && oy0.f.a(this.f407504f, pm6Var.f407504f) && oy0.f.a(this.f407505g, pm6Var.f407505g) && oy0.f.a(this.f407506h, pm6Var.f407506h) && oy0.f.a(Integer.valueOf(this.f407507i), Integer.valueOf(pm6Var.f407507i)) && oy0.f.a(Integer.valueOf(this.f407508m), Integer.valueOf(pm6Var.f407508m)) && oy0.f.a(Integer.valueOf(this.f407509n), Integer.valueOf(pm6Var.f407509n)) && oy0.f.a(Long.valueOf(this.f407510o), Long.valueOf(pm6Var.f407510o)) && oy0.f.a(Long.valueOf(this.f407511p), Long.valueOf(pm6Var.f407511p)) && oy0.f.a(Integer.valueOf(this.f407512q), Integer.valueOf(pm6Var.f407512q)) && oy0.f.a(this.f407513r, pm6Var.f407513r) && oy0.f.a(this.f407514s, pm6Var.f407514s) && oy0.f.a(Boolean.valueOf(this.f407515t), Boolean.valueOf(pm6Var.f407515t)) && oy0.f.a(Integer.valueOf(this.f407516u), Integer.valueOf(pm6Var.f407516u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407514s;
        LinkedList linkedList2 = this.f407513r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407502d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407503e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407504f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407505g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f407506h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f407507i);
            aVar.e(7, this.f407508m);
            aVar.e(8, this.f407509n);
            aVar.h(9, this.f407510o);
            aVar.h(10, this.f407511p);
            aVar.e(11, this.f407512q);
            aVar.g(12, 8, linkedList2);
            aVar.g(13, 8, linkedList);
            aVar.a(14, this.f407515t);
            aVar.e(15, this.f407516u);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f407502d;
            int iJ = str6 != null ? gl5.a.j(1, str6) + 0 : 0;
            String str7 = this.f407503e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f407504f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f407505g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f407506h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            return iJ + gl5.a.e(6, this.f407507i) + gl5.a.e(7, this.f407508m) + gl5.a.e(8, this.f407509n) + gl5.a.h(9, this.f407510o) + gl5.a.h(10, this.f407511p) + gl5.a.e(11, this.f407512q) + gl5.a.g(12, 8, linkedList2) + gl5.a.g(13, 8, linkedList) + gl5.a.a(14, this.f407515t) + gl5.a.e(15, this.f407516u);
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
        pm6 pm6Var = (pm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pm6Var.f407502d = aVar3.k(iIntValue);
                return 0;
            case 2:
                pm6Var.f407503e = aVar3.k(iIntValue);
                return 0;
            case 3:
                pm6Var.f407504f = aVar3.k(iIntValue);
                return 0;
            case 4:
                pm6Var.f407505g = aVar3.k(iIntValue);
                return 0;
            case 5:
                pm6Var.f407506h = aVar3.k(iIntValue);
                return 0;
            case 6:
                pm6Var.f407507i = aVar3.g(iIntValue);
                return 0;
            case 7:
                pm6Var.f407508m = aVar3.g(iIntValue);
                return 0;
            case 8:
                pm6Var.f407509n = aVar3.g(iIntValue);
                return 0;
            case 9:
                pm6Var.f407510o = aVar3.i(iIntValue);
                return 0;
            case 10:
                pm6Var.f407511p = aVar3.i(iIntValue);
                return 0;
            case 11:
                pm6Var.f407512q = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    bk bkVar = new bk();
                    if (bArr2 != null && bArr2.length > 0) {
                        bkVar.parseFrom(bArr2);
                    }
                    pm6Var.f407513r.add(bkVar);
                }
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    fu3 fu3Var = new fu3();
                    if (bArr3 != null && bArr3.length > 0) {
                        fu3Var.parseFrom(bArr3);
                    }
                    pm6Var.f407514s.add(fu3Var);
                }
                return 0;
            case 14:
                pm6Var.f407515t = aVar3.c(iIntValue);
                return 0;
            case 15:
                pm6Var.f407516u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
