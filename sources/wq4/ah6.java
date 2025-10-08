package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ah6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394798d;

    /* renamed from: e, reason: collision with root package name */
    public int f394799e;

    /* renamed from: f, reason: collision with root package name */
    public int f394800f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f394801g;

    /* renamed from: h, reason: collision with root package name */
    public String f394802h;

    /* renamed from: i, reason: collision with root package name */
    public String f394803i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f394804m;

    /* renamed from: n, reason: collision with root package name */
    public String f394805n;

    /* renamed from: o, reason: collision with root package name */
    public String f394806o;

    /* renamed from: p, reason: collision with root package name */
    public int f394807p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ah6)) {
            return false;
        }
        ah6 ah6Var = (ah6) fVar;
        return oy0.f.a(this.BaseRequest, ah6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f394798d), Integer.valueOf(ah6Var.f394798d)) && oy0.f.a(Integer.valueOf(this.f394799e), Integer.valueOf(ah6Var.f394799e)) && oy0.f.a(Integer.valueOf(this.f394800f), Integer.valueOf(ah6Var.f394800f)) && oy0.f.a(this.f394801g, ah6Var.f394801g) && oy0.f.a(this.f394802h, ah6Var.f394802h) && oy0.f.a(this.f394803i, ah6Var.f394803i) && oy0.f.a(this.f394804m, ah6Var.f394804m) && oy0.f.a(this.f394805n, ah6Var.f394805n) && oy0.f.a(this.f394806o, ah6Var.f394806o) && oy0.f.a(Integer.valueOf(this.f394807p), Integer.valueOf(ah6Var.f394807p));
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
            aVar.e(2, this.f394798d);
            aVar.e(3, this.f394799e);
            aVar.e(4, this.f394800f);
            nh5 nh5Var = this.f394801g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f394801g.writeFields(aVar);
            }
            String str = this.f394802h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f394803i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            nh5 nh5Var2 = this.f394804m;
            if (nh5Var2 != null) {
                aVar.i(8, nh5Var2.computeSize());
                this.f394804m.writeFields(aVar);
            }
            String str3 = this.f394805n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            String str4 = this.f394806o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            aVar.e(11, this.f394807p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394798d) + gl5.a.e(3, this.f394799e) + gl5.a.e(4, this.f394800f);
            nh5 nh5Var3 = this.f394801g;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(5, nh5Var3.computeSize());
            }
            String str5 = this.f394802h;
            if (str5 != null) {
                i17 += gl5.a.j(6, str5);
            }
            String str6 = this.f394803i;
            if (str6 != null) {
                i17 += gl5.a.j(7, str6);
            }
            nh5 nh5Var4 = this.f394804m;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(8, nh5Var4.computeSize());
            }
            String str7 = this.f394805n;
            if (str7 != null) {
                i17 += gl5.a.j(9, str7);
            }
            String str8 = this.f394806o;
            if (str8 != null) {
                i17 += gl5.a.j(10, str8);
            }
            return i17 + gl5.a.e(11, this.f394807p);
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
        ah6 ah6Var = (ah6) objArr[1];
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
                    ah6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ah6Var.f394798d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ah6Var.f394799e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ah6Var.f394800f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    ah6Var.f394801g = nh5Var5;
                }
                return 0;
            case 6:
                ah6Var.f394802h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ah6Var.f394803i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    ah6Var.f394804m = nh5Var6;
                }
                return 0;
            case 9:
                ah6Var.f394805n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ah6Var.f394806o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ah6Var.f394807p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
