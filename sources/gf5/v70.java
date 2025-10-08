package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class v70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f245289d;

    /* renamed from: e */
    public int f245290e;

    /* renamed from: f */
    public String f245291f;

    /* renamed from: g */
    public long f245292g;

    /* renamed from: h */
    public long f245293h;

    /* renamed from: i */
    public long f245294i;

    /* renamed from: m */
    public int f245295m;

    /* renamed from: n */
    public String f245296n;

    /* renamed from: o */
    public t70 f245297o;

    /* renamed from: p */
    public u70 f245298p;

    /* renamed from: q */
    public com.tencent.mm.protobuf.g f245299q;

    /* renamed from: r */
    public final boolean[] f245300r = new boolean[12];

    static {
        new v70();
    }

    public t70 b() {
        return this.f245300r[9] ? this.f245297o : new t70();
    }

    public String c() {
        return this.f245300r[3] ? this.f245291f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v70)) {
            return false;
        }
        v70 v70Var = (v70) fVar;
        return oy0.f.a(Integer.valueOf(this.f245289d), Integer.valueOf(v70Var.f245289d)) && oy0.f.a(Integer.valueOf(this.f245290e), Integer.valueOf(v70Var.f245290e)) && oy0.f.a(this.f245291f, v70Var.f245291f) && oy0.f.a(Long.valueOf(this.f245292g), Long.valueOf(v70Var.f245292g)) && oy0.f.a(Long.valueOf(this.f245293h), Long.valueOf(v70Var.f245293h)) && oy0.f.a(Long.valueOf(this.f245294i), Long.valueOf(v70Var.f245294i)) && oy0.f.a(Integer.valueOf(this.f245295m), Integer.valueOf(v70Var.f245295m)) && oy0.f.a(this.f245296n, v70Var.f245296n) && oy0.f.a(this.f245297o, v70Var.f245297o) && oy0.f.a(this.f245298p, v70Var.f245298p) && oy0.f.a(this.f245299q, v70Var.f245299q);
    }

    public u70 d() {
        return this.f245300r[10] ? this.f245298p : new u70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: e */
    public v70 parseFrom(byte[] bArr) {
        return (v70) super.parseFrom(bArr);
    }

    public String getTitle() {
        return this.f245300r[8] ? this.f245296n : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245300r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245289d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245290e);
            }
            String str = this.f245291f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.h(4, this.f245292g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f245293h);
            }
            if (zArr[6]) {
                aVar.h(6, this.f245294i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245295m);
            }
            String str2 = this.f245296n;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            t70 t70Var = this.f245297o;
            if (t70Var != null && zArr[9]) {
                aVar.i(9, t70Var.computeSize());
                this.f245297o.writeFields(aVar);
            }
            u70 u70Var = this.f245298p;
            if (u70Var != null && zArr[10]) {
                aVar.i(10, u70Var.computeSize());
                this.f245298p.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f245299q;
            if (gVar != null && zArr[11]) {
                aVar.b(11, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245289d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f245290e);
            }
            String str3 = this.f245291f;
            if (str3 != null && zArr[3]) {
                iE += gl5.a.j(3, str3);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f245292g);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f245293h);
            }
            if (zArr[6]) {
                iE += gl5.a.h(6, this.f245294i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f245295m);
            }
            String str4 = this.f245296n;
            if (str4 != null && zArr[8]) {
                iE += gl5.a.j(8, str4);
            }
            t70 t70Var2 = this.f245297o;
            if (t70Var2 != null && zArr[9]) {
                iE += gl5.a.i(9, t70Var2.computeSize());
            }
            u70 u70Var2 = this.f245298p;
            if (u70Var2 != null && zArr[10]) {
                iE += gl5.a.i(10, u70Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245299q;
            return (gVar2 == null || !zArr[11]) ? iE : iE + gl5.a.b(11, gVar2);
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
                this.f245289d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245290e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f245291f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245292g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f245293h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f245294i = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245295m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f245296n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t70 t70Var3 = new t70();
                    if (bArr != null && bArr.length > 0) {
                        t70Var3.parseFrom(bArr);
                    }
                    this.f245297o = t70Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    u70 u70Var3 = new u70();
                    if (bArr2 != null && bArr2.length > 0) {
                        u70Var3.parseFrom(bArr2);
                    }
                    this.f245298p = u70Var3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f245299q = aVar3.d(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
