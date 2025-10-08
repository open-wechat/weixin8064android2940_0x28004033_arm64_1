package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class gh6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f399928d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f399929e;

    /* renamed from: f, reason: collision with root package name */
    public int f399930f;

    /* renamed from: g, reason: collision with root package name */
    public int f399931g;

    /* renamed from: h, reason: collision with root package name */
    public int f399932h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f399933i;

    /* renamed from: m, reason: collision with root package name */
    public int f399934m;

    /* renamed from: n, reason: collision with root package name */
    public int f399935n;

    /* renamed from: o, reason: collision with root package name */
    public int f399936o;

    /* renamed from: p, reason: collision with root package name */
    public int f399937p;

    /* renamed from: q, reason: collision with root package name */
    public int f399938q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gh6)) {
            return false;
        }
        gh6 gh6Var = (gh6) fVar;
        return oy0.f.a(this.BaseRequest, gh6Var.BaseRequest) && oy0.f.a(this.f399928d, gh6Var.f399928d) && oy0.f.a(this.f399929e, gh6Var.f399929e) && oy0.f.a(Integer.valueOf(this.f399930f), Integer.valueOf(gh6Var.f399930f)) && oy0.f.a(Integer.valueOf(this.f399931g), Integer.valueOf(gh6Var.f399931g)) && oy0.f.a(Integer.valueOf(this.f399932h), Integer.valueOf(gh6Var.f399932h)) && oy0.f.a(this.f399933i, gh6Var.f399933i) && oy0.f.a(Integer.valueOf(this.f399934m), Integer.valueOf(gh6Var.f399934m)) && oy0.f.a(Integer.valueOf(this.f399935n), Integer.valueOf(gh6Var.f399935n)) && oy0.f.a(Integer.valueOf(this.f399936o), Integer.valueOf(gh6Var.f399936o)) && oy0.f.a(Integer.valueOf(this.f399937p), Integer.valueOf(gh6Var.f399937p)) && oy0.f.a(Integer.valueOf(this.f399938q), Integer.valueOf(gh6Var.f399938q));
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
            oh5 oh5Var = this.f399928d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f399928d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f399929e;
            if (oh5Var2 != null) {
                aVar.i(3, oh5Var2.computeSize());
                this.f399929e.writeFields(aVar);
            }
            aVar.e(4, this.f399930f);
            aVar.e(5, this.f399931g);
            aVar.e(6, this.f399932h);
            nh5 nh5Var = this.f399933i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f399933i.writeFields(aVar);
            }
            aVar.e(8, this.f399934m);
            aVar.e(9, this.f399935n);
            aVar.e(10, this.f399936o);
            aVar.e(11, this.f399937p);
            aVar.e(12, this.f399938q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            oh5 oh5Var3 = this.f399928d;
            if (oh5Var3 != null) {
                i17 += gl5.a.i(2, oh5Var3.computeSize());
            }
            oh5 oh5Var4 = this.f399929e;
            if (oh5Var4 != null) {
                i17 += gl5.a.i(3, oh5Var4.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f399930f) + gl5.a.e(5, this.f399931g) + gl5.a.e(6, this.f399932h);
            nh5 nh5Var2 = this.f399933i;
            if (nh5Var2 != null) {
                iE += gl5.a.i(7, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(8, this.f399934m) + gl5.a.e(9, this.f399935n) + gl5.a.e(10, this.f399936o) + gl5.a.e(11, this.f399937p) + gl5.a.e(12, this.f399938q);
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
        gh6 gh6Var = (gh6) objArr[1];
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
                    gh6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var5 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var5.b(bArr2);
                    }
                    gh6Var.f399928d = oh5Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var6 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var6.b(bArr3);
                    }
                    gh6Var.f399929e = oh5Var6;
                }
                return 0;
            case 4:
                gh6Var.f399930f = aVar3.g(iIntValue);
                return 0;
            case 5:
                gh6Var.f399931g = aVar3.g(iIntValue);
                return 0;
            case 6:
                gh6Var.f399932h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var3 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var3.b(bArr4);
                    }
                    gh6Var.f399933i = nh5Var3;
                }
                return 0;
            case 8:
                gh6Var.f399934m = aVar3.g(iIntValue);
                return 0;
            case 9:
                gh6Var.f399935n = aVar3.g(iIntValue);
                return 0;
            case 10:
                gh6Var.f399936o = aVar3.g(iIntValue);
                return 0;
            case 11:
                gh6Var.f399937p = aVar3.g(iIntValue);
                return 0;
            case 12:
                gh6Var.f399938q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
