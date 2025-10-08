package rn0;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f347354d;

    /* renamed from: e, reason: collision with root package name */
    public long f347355e;

    /* renamed from: f, reason: collision with root package name */
    public String f347356f;

    /* renamed from: g, reason: collision with root package name */
    public int f347357g;

    /* renamed from: h, reason: collision with root package name */
    public int f347358h;

    /* renamed from: i, reason: collision with root package name */
    public String f347359i;

    /* renamed from: m, reason: collision with root package name */
    public String f347360m;

    /* renamed from: n, reason: collision with root package name */
    public String f347361n;

    /* renamed from: o, reason: collision with root package name */
    public String f347362o;

    /* renamed from: p, reason: collision with root package name */
    public int f347363p;

    /* renamed from: q, reason: collision with root package name */
    public q0 f347364q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f347365r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) fVar;
        return oy0.f.a(Long.valueOf(this.f347354d), Long.valueOf(l0Var.f347354d)) && oy0.f.a(Long.valueOf(this.f347355e), Long.valueOf(l0Var.f347355e)) && oy0.f.a(this.f347356f, l0Var.f347356f) && oy0.f.a(Integer.valueOf(this.f347357g), Integer.valueOf(l0Var.f347357g)) && oy0.f.a(Integer.valueOf(this.f347358h), Integer.valueOf(l0Var.f347358h)) && oy0.f.a(this.f347359i, l0Var.f347359i) && oy0.f.a(this.f347360m, l0Var.f347360m) && oy0.f.a(this.f347361n, l0Var.f347361n) && oy0.f.a(this.f347362o, l0Var.f347362o) && oy0.f.a(Integer.valueOf(this.f347363p), Integer.valueOf(l0Var.f347363p)) && oy0.f.a(this.f347364q, l0Var.f347364q) && oy0.f.a(this.f347365r, l0Var.f347365r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f347365r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f347354d);
            aVar.h(2, this.f347355e);
            String str = this.f347356f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f347357g);
            aVar.e(5, this.f347358h);
            String str2 = this.f347359i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f347360m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f347361n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f347362o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f347363p);
            q0 q0Var = this.f347364q;
            if (q0Var != null) {
                aVar.i(11, q0Var.computeSize());
                this.f347364q.writeFields(aVar);
            }
            aVar.g(12, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f347354d) + 0 + gl5.a.h(2, this.f347355e);
            String str6 = this.f347356f;
            if (str6 != null) {
                iH += gl5.a.j(3, str6);
            }
            int iE = iH + gl5.a.e(4, this.f347357g) + gl5.a.e(5, this.f347358h);
            String str7 = this.f347359i;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f347360m;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            String str9 = this.f347361n;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f347362o;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            int iE2 = iE + gl5.a.e(10, this.f347363p);
            q0 q0Var2 = this.f347364q;
            if (q0Var2 != null) {
                iE2 += gl5.a.i(11, q0Var2.computeSize());
            }
            return iE2 + gl5.a.g(12, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        l0 l0Var = (l0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l0Var.f347354d = aVar3.i(iIntValue);
                return 0;
            case 2:
                l0Var.f347355e = aVar3.i(iIntValue);
                return 0;
            case 3:
                l0Var.f347356f = aVar3.k(iIntValue);
                return 0;
            case 4:
                l0Var.f347357g = aVar3.g(iIntValue);
                return 0;
            case 5:
                l0Var.f347358h = aVar3.g(iIntValue);
                return 0;
            case 6:
                l0Var.f347359i = aVar3.k(iIntValue);
                return 0;
            case 7:
                l0Var.f347360m = aVar3.k(iIntValue);
                return 0;
            case 8:
                l0Var.f347361n = aVar3.k(iIntValue);
                return 0;
            case 9:
                l0Var.f347362o = aVar3.k(iIntValue);
                return 0;
            case 10:
                l0Var.f347363p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    q0 q0Var3 = new q0();
                    if (bArr2 != null && bArr2.length > 0) {
                        q0Var3.parseFrom(bArr2);
                    }
                    l0Var.f347364q = q0Var3;
                }
                return 0;
            case 12:
                l0Var.f347365r.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
