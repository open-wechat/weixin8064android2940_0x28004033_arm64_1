package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class bb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395414d;

    /* renamed from: e, reason: collision with root package name */
    public String f395415e;

    /* renamed from: f, reason: collision with root package name */
    public String f395416f;

    /* renamed from: g, reason: collision with root package name */
    public int f395417g;

    /* renamed from: h, reason: collision with root package name */
    public int f395418h;

    /* renamed from: i, reason: collision with root package name */
    public int f395419i;

    /* renamed from: m, reason: collision with root package name */
    public lo6 f395420m;

    /* renamed from: n, reason: collision with root package name */
    public int f395421n;

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f395422o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public int f395423p;

    /* renamed from: q, reason: collision with root package name */
    public int f395424q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bb0)) {
            return false;
        }
        bb0 bb0Var = (bb0) fVar;
        return oy0.f.a(Integer.valueOf(this.f395414d), Integer.valueOf(bb0Var.f395414d)) && oy0.f.a(this.f395415e, bb0Var.f395415e) && oy0.f.a(this.f395416f, bb0Var.f395416f) && oy0.f.a(Integer.valueOf(this.f395417g), Integer.valueOf(bb0Var.f395417g)) && oy0.f.a(Integer.valueOf(this.f395418h), Integer.valueOf(bb0Var.f395418h)) && oy0.f.a(Integer.valueOf(this.f395419i), Integer.valueOf(bb0Var.f395419i)) && oy0.f.a(this.f395420m, bb0Var.f395420m) && oy0.f.a(Integer.valueOf(this.f395421n), Integer.valueOf(bb0Var.f395421n)) && oy0.f.a(this.f395422o, bb0Var.f395422o) && oy0.f.a(Integer.valueOf(this.f395423p), Integer.valueOf(bb0Var.f395423p)) && oy0.f.a(Integer.valueOf(this.f395424q), Integer.valueOf(bb0Var.f395424q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395414d);
            String str = this.f395415e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395416f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f395417g);
            aVar.e(5, this.f395418h);
            aVar.e(6, this.f395419i);
            lo6 lo6Var = this.f395420m;
            if (lo6Var != null) {
                aVar.i(7, lo6Var.computeSize());
                this.f395420m.writeFields(aVar);
            }
            aVar.e(8, this.f395421n);
            aVar.g(9, 8, this.f395422o);
            aVar.e(10, this.f395423p);
            aVar.e(11, this.f395424q);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f395414d) + 0;
            String str3 = this.f395415e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f395416f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            int iE2 = iE + gl5.a.e(4, this.f395417g) + gl5.a.e(5, this.f395418h) + gl5.a.e(6, this.f395419i);
            lo6 lo6Var2 = this.f395420m;
            if (lo6Var2 != null) {
                iE2 += gl5.a.i(7, lo6Var2.computeSize());
            }
            return iE2 + gl5.a.e(8, this.f395421n) + gl5.a.g(9, 8, this.f395422o) + gl5.a.e(10, this.f395423p) + gl5.a.e(11, this.f395424q);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f395422o.clear();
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
        bb0 bb0Var = (bb0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bb0Var.f395414d = aVar3.g(iIntValue);
                return 0;
            case 2:
                bb0Var.f395415e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bb0Var.f395416f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bb0Var.f395417g = aVar3.g(iIntValue);
                return 0;
            case 5:
                bb0Var.f395418h = aVar3.g(iIntValue);
                return 0;
            case 6:
                bb0Var.f395419i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    lo6 lo6Var3 = new lo6();
                    if (bArr2 != null && bArr2.length > 0) {
                        lo6Var3.parseFrom(bArr2);
                    }
                    bb0Var.f395420m = lo6Var3;
                }
                return 0;
            case 8:
                bb0Var.f395421n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    cq6 cq6Var = new cq6();
                    if (bArr3 != null && bArr3.length > 0) {
                        cq6Var.parseFrom(bArr3);
                    }
                    bb0Var.f395422o.add(cq6Var);
                }
                return 0;
            case 10:
                bb0Var.f395423p = aVar3.g(iIntValue);
                return 0;
            case 11:
                bb0Var.f395424q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
