package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class u33 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411273d;

    /* renamed from: e, reason: collision with root package name */
    public int f411274e;

    /* renamed from: f, reason: collision with root package name */
    public String f411275f;

    /* renamed from: g, reason: collision with root package name */
    public int f411276g;

    /* renamed from: h, reason: collision with root package name */
    public int f411277h;

    /* renamed from: i, reason: collision with root package name */
    public long f411278i;

    /* renamed from: m, reason: collision with root package name */
    public zg5 f411279m;

    /* renamed from: n, reason: collision with root package name */
    public String f411280n;

    /* renamed from: o, reason: collision with root package name */
    public xg5 f411281o;

    /* renamed from: p, reason: collision with root package name */
    public int f411282p;

    /* renamed from: q, reason: collision with root package name */
    public String f411283q;

    /* renamed from: r, reason: collision with root package name */
    public nh5 f411284r;

    /* renamed from: s, reason: collision with root package name */
    public nh5 f411285s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u33)) {
            return false;
        }
        u33 u33Var = (u33) fVar;
        return oy0.f.a(this.BaseResponse, u33Var.BaseResponse) && oy0.f.a(this.f411273d, u33Var.f411273d) && oy0.f.a(Integer.valueOf(this.f411274e), Integer.valueOf(u33Var.f411274e)) && oy0.f.a(this.f411275f, u33Var.f411275f) && oy0.f.a(Integer.valueOf(this.f411276g), Integer.valueOf(u33Var.f411276g)) && oy0.f.a(Integer.valueOf(this.f411277h), Integer.valueOf(u33Var.f411277h)) && oy0.f.a(Long.valueOf(this.f411278i), Long.valueOf(u33Var.f411278i)) && oy0.f.a(this.f411279m, u33Var.f411279m) && oy0.f.a(this.f411280n, u33Var.f411280n) && oy0.f.a(this.f411281o, u33Var.f411281o) && oy0.f.a(Integer.valueOf(this.f411282p), Integer.valueOf(u33Var.f411282p)) && oy0.f.a(this.f411283q, u33Var.f411283q) && oy0.f.a(this.f411284r, u33Var.f411284r) && oy0.f.a(this.f411285s, u33Var.f411285s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f411273d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f411274e);
            String str2 = this.f411275f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f411276g);
            aVar.e(6, this.f411277h);
            aVar.h(7, this.f411278i);
            zg5 zg5Var = this.f411279m;
            if (zg5Var != null) {
                aVar.i(8, zg5Var.computeSize());
                this.f411279m.writeFields(aVar);
            }
            String str3 = this.f411280n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            xg5 xg5Var = this.f411281o;
            if (xg5Var != null) {
                aVar.i(10, xg5Var.computeSize());
                this.f411281o.writeFields(aVar);
            }
            aVar.e(11, this.f411282p);
            String str4 = this.f411283q;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            nh5 nh5Var = this.f411284r;
            if (nh5Var != null) {
                aVar.i(13, nh5Var.computeSize());
                this.f411284r.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f411285s;
            if (nh5Var2 != null) {
                aVar.i(14, nh5Var2.computeSize());
                this.f411285s.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            String str5 = this.f411273d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f411274e);
            String str6 = this.f411275f;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            int iE2 = iE + gl5.a.e(5, this.f411276g) + gl5.a.e(6, this.f411277h) + gl5.a.h(7, this.f411278i);
            zg5 zg5Var2 = this.f411279m;
            if (zg5Var2 != null) {
                iE2 += gl5.a.i(8, zg5Var2.computeSize());
            }
            String str7 = this.f411280n;
            if (str7 != null) {
                iE2 += gl5.a.j(9, str7);
            }
            xg5 xg5Var2 = this.f411281o;
            if (xg5Var2 != null) {
                iE2 += gl5.a.i(10, xg5Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(11, this.f411282p);
            String str8 = this.f411283q;
            if (str8 != null) {
                iE3 += gl5.a.j(12, str8);
            }
            nh5 nh5Var3 = this.f411284r;
            if (nh5Var3 != null) {
                iE3 += gl5.a.i(13, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f411285s;
            return nh5Var4 != null ? iE3 + gl5.a.i(14, nh5Var4.computeSize()) : iE3;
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
        u33 u33Var = (u33) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    u33Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                u33Var.f411273d = aVar3.k(iIntValue);
                return 0;
            case 3:
                u33Var.f411274e = aVar3.g(iIntValue);
                return 0;
            case 4:
                u33Var.f411275f = aVar3.k(iIntValue);
                return 0;
            case 5:
                u33Var.f411276g = aVar3.g(iIntValue);
                return 0;
            case 6:
                u33Var.f411277h = aVar3.g(iIntValue);
                return 0;
            case 7:
                u33Var.f411278i = aVar3.i(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    zg5 zg5Var3 = new zg5();
                    if (bArr2 != null && bArr2.length > 0) {
                        zg5Var3.parseFrom(bArr2);
                    }
                    u33Var.f411279m = zg5Var3;
                }
                return 0;
            case 9:
                u33Var.f411280n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    xg5 xg5Var3 = new xg5();
                    if (bArr3 != null && bArr3.length > 0) {
                        xg5Var3.parseFrom(bArr3);
                    }
                    u33Var.f411281o = xg5Var3;
                }
                return 0;
            case 11:
                u33Var.f411282p = aVar3.g(iIntValue);
                return 0;
            case 12:
                u33Var.f411283q = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var5 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var5.b(bArr4);
                    }
                    u33Var.f411284r = nh5Var5;
                }
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var6 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var6.b(bArr5);
                    }
                    u33Var.f411285s = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
