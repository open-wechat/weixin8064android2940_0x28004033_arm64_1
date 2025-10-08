package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243918d;

    /* renamed from: e, reason: collision with root package name */
    public String f243919e;

    /* renamed from: f, reason: collision with root package name */
    public String f243920f;

    /* renamed from: g, reason: collision with root package name */
    public String f243921g;

    /* renamed from: h, reason: collision with root package name */
    public String f243922h;

    /* renamed from: i, reason: collision with root package name */
    public long f243923i;

    /* renamed from: m, reason: collision with root package name */
    public String f243924m;

    /* renamed from: n, reason: collision with root package name */
    public x5 f243925n;

    /* renamed from: o, reason: collision with root package name */
    public t60 f243926o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f243927p = new boolean[10];

    static {
        new r60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r60 parseFrom(byte[] bArr) {
        return (r60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r60)) {
            return false;
        }
        r60 r60Var = (r60) fVar;
        return oy0.f.a(this.f243918d, r60Var.f243918d) && oy0.f.a(this.f243919e, r60Var.f243919e) && oy0.f.a(this.f243920f, r60Var.f243920f) && oy0.f.a(this.f243921g, r60Var.f243921g) && oy0.f.a(this.f243922h, r60Var.f243922h) && oy0.f.a(Long.valueOf(this.f243923i), Long.valueOf(r60Var.f243923i)) && oy0.f.a(this.f243924m, r60Var.f243924m) && oy0.f.a(this.f243925n, r60Var.f243925n) && oy0.f.a(this.f243926o, r60Var.f243926o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f243927p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243918d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243919e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f243920f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f243921g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f243922h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.h(6, this.f243923i);
            }
            String str6 = this.f243924m;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            x5 x5Var = this.f243925n;
            if (x5Var != null && zArr[8]) {
                aVar.i(8, x5Var.computeSize());
                this.f243925n.writeFields(aVar);
            }
            t60 t60Var = this.f243926o;
            if (t60Var != null && zArr[9]) {
                aVar.i(9, t60Var.computeSize());
                this.f243926o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f243918d;
            if (str7 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f243919e;
            if (str8 != null && zArr[2]) {
                i17 += gl5.a.j(2, str8);
            }
            String str9 = this.f243920f;
            if (str9 != null && zArr[3]) {
                i17 += gl5.a.j(3, str9);
            }
            String str10 = this.f243921g;
            if (str10 != null && zArr[4]) {
                i17 += gl5.a.j(4, str10);
            }
            String str11 = this.f243922h;
            if (str11 != null && zArr[5]) {
                i17 += gl5.a.j(5, str11);
            }
            if (zArr[6]) {
                i17 += gl5.a.h(6, this.f243923i);
            }
            String str12 = this.f243924m;
            if (str12 != null && zArr[7]) {
                i17 += gl5.a.j(7, str12);
            }
            x5 x5Var2 = this.f243925n;
            if (x5Var2 != null && zArr[8]) {
                i17 += gl5.a.i(8, x5Var2.computeSize());
            }
            t60 t60Var2 = this.f243926o;
            return (t60Var2 == null || !zArr[9]) ? i17 : i17 + gl5.a.i(9, t60Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f243918d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243919e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f243920f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243921g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243922h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243923i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243924m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    x5 x5Var3 = new x5();
                    if (bArr != null && bArr.length > 0) {
                        x5Var3.parseFrom(bArr);
                    }
                    this.f243925n = x5Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    t60 t60Var3 = new t60();
                    if (bArr2 != null && bArr2.length > 0) {
                        t60Var3.parseFrom(bArr2);
                    }
                    this.f243926o = t60Var3;
                }
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
