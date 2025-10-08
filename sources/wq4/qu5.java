package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qu5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f408506d;

    /* renamed from: e, reason: collision with root package name */
    public int f408507e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f408508f;

    /* renamed from: g, reason: collision with root package name */
    public int f408509g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f408510h;

    /* renamed from: i, reason: collision with root package name */
    public int f408511i;

    /* renamed from: m, reason: collision with root package name */
    public kc5 f408512m;

    /* renamed from: n, reason: collision with root package name */
    public int f408513n;

    /* renamed from: o, reason: collision with root package name */
    public int f408514o;

    /* renamed from: p, reason: collision with root package name */
    public String f408515p;

    /* renamed from: q, reason: collision with root package name */
    public String f408516q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qu5)) {
            return false;
        }
        qu5 qu5Var = (qu5) fVar;
        return oy0.f.a(this.BaseRequest, qu5Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f408506d), Long.valueOf(qu5Var.f408506d)) && oy0.f.a(Integer.valueOf(this.f408507e), Integer.valueOf(qu5Var.f408507e)) && oy0.f.a(this.f408508f, qu5Var.f408508f) && oy0.f.a(Integer.valueOf(this.f408509g), Integer.valueOf(qu5Var.f408509g)) && oy0.f.a(this.f408510h, qu5Var.f408510h) && oy0.f.a(Integer.valueOf(this.f408511i), Integer.valueOf(qu5Var.f408511i)) && oy0.f.a(this.f408512m, qu5Var.f408512m) && oy0.f.a(Integer.valueOf(this.f408513n), Integer.valueOf(qu5Var.f408513n)) && oy0.f.a(Integer.valueOf(this.f408514o), Integer.valueOf(qu5Var.f408514o)) && oy0.f.a(this.f408515p, qu5Var.f408515p) && oy0.f.a(this.f408516q, qu5Var.f408516q);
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
            aVar.h(2, this.f408506d);
            aVar.e(3, this.f408507e);
            nh5 nh5Var = this.f408508f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f408508f.writeFields(aVar);
            }
            aVar.e(5, this.f408509g);
            nh5 nh5Var2 = this.f408510h;
            if (nh5Var2 != null) {
                aVar.i(6, nh5Var2.computeSize());
                this.f408510h.writeFields(aVar);
            }
            aVar.e(7, this.f408511i);
            kc5 kc5Var = this.f408512m;
            if (kc5Var != null) {
                aVar.i(8, kc5Var.computeSize());
                this.f408512m.writeFields(aVar);
            }
            aVar.e(9, this.f408513n);
            aVar.e(10, this.f408514o);
            String str = this.f408515p;
            if (str != null) {
                aVar.j(11, str);
            }
            String str2 = this.f408516q;
            if (str2 == null) {
                return 0;
            }
            aVar.j(12, str2);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f408506d) + gl5.a.e(3, this.f408507e);
            nh5 nh5Var3 = this.f408508f;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(4, nh5Var3.computeSize());
            }
            int iE = i17 + gl5.a.e(5, this.f408509g);
            nh5 nh5Var4 = this.f408510h;
            if (nh5Var4 != null) {
                iE += gl5.a.i(6, nh5Var4.computeSize());
            }
            int iE2 = iE + gl5.a.e(7, this.f408511i);
            kc5 kc5Var2 = this.f408512m;
            if (kc5Var2 != null) {
                iE2 += gl5.a.i(8, kc5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(9, this.f408513n) + gl5.a.e(10, this.f408514o);
            String str3 = this.f408515p;
            if (str3 != null) {
                iE3 += gl5.a.j(11, str3);
            }
            String str4 = this.f408516q;
            return str4 != null ? iE3 + gl5.a.j(12, str4) : iE3;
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
        qu5 qu5Var = (qu5) objArr[1];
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
                    qu5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                qu5Var.f408506d = aVar3.i(iIntValue);
                return 0;
            case 3:
                qu5Var.f408507e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    qu5Var.f408508f = nh5Var5;
                }
                return 0;
            case 5:
                qu5Var.f408509g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    qu5Var.f408510h = nh5Var6;
                }
                return 0;
            case 7:
                qu5Var.f408511i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    kc5 kc5Var3 = new kc5();
                    if (bArr4 != null && bArr4.length > 0) {
                        kc5Var3.parseFrom(bArr4);
                    }
                    qu5Var.f408512m = kc5Var3;
                }
                return 0;
            case 9:
                qu5Var.f408513n = aVar3.g(iIntValue);
                return 0;
            case 10:
                qu5Var.f408514o = aVar3.g(iIntValue);
                return 0;
            case 11:
                qu5Var.f408515p = aVar3.k(iIntValue);
                return 0;
            case 12:
                qu5Var.f408516q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
