package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class x70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f246039d;

    /* renamed from: e */
    public int f246040e;

    /* renamed from: f */
    public String f246041f;

    /* renamed from: g */
    public long f246042g;

    /* renamed from: h */
    public int f246043h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f246044i;

    /* renamed from: m */
    public String f246045m;

    /* renamed from: n */
    public t70 f246046n;

    /* renamed from: o */
    public u70 f246047o;

    /* renamed from: p */
    public final boolean[] f246048p = new boolean[10];

    static {
        new x70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public x70 parseFrom(byte[] bArr) {
        return (x70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x70)) {
            return false;
        }
        x70 x70Var = (x70) fVar;
        return oy0.f.a(Integer.valueOf(this.f246039d), Integer.valueOf(x70Var.f246039d)) && oy0.f.a(Integer.valueOf(this.f246040e), Integer.valueOf(x70Var.f246040e)) && oy0.f.a(this.f246041f, x70Var.f246041f) && oy0.f.a(Long.valueOf(this.f246042g), Long.valueOf(x70Var.f246042g)) && oy0.f.a(Integer.valueOf(this.f246043h), Integer.valueOf(x70Var.f246043h)) && oy0.f.a(this.f246044i, x70Var.f246044i) && oy0.f.a(this.f246045m, x70Var.f246045m) && oy0.f.a(this.f246046n, x70Var.f246046n) && oy0.f.a(this.f246047o, x70Var.f246047o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246048p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246039d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246040e);
            }
            String str = this.f246041f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.h(4, this.f246042g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246043h);
            }
            com.tencent.mm.protobuf.g gVar = this.f246044i;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            String str2 = this.f246045m;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            t70 t70Var = this.f246046n;
            if (t70Var != null && zArr[8]) {
                aVar.i(8, t70Var.computeSize());
                this.f246046n.writeFields(aVar);
            }
            u70 u70Var = this.f246047o;
            if (u70Var != null && zArr[9]) {
                aVar.i(9, u70Var.computeSize());
                this.f246047o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246039d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246040e);
            }
            String str3 = this.f246041f;
            if (str3 != null && zArr[3]) {
                iE += gl5.a.j(3, str3);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f246042g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246043h);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f246044i;
            if (gVar2 != null && zArr[6]) {
                iE += gl5.a.b(6, gVar2);
            }
            String str4 = this.f246045m;
            if (str4 != null && zArr[7]) {
                iE += gl5.a.j(7, str4);
            }
            t70 t70Var2 = this.f246046n;
            if (t70Var2 != null && zArr[8]) {
                iE += gl5.a.i(8, t70Var2.computeSize());
            }
            u70 u70Var2 = this.f246047o;
            return (u70Var2 == null || !zArr[9]) ? iE : iE + gl5.a.i(9, u70Var2.computeSize());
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
                this.f246039d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246040e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246041f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246042g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246043h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246044i = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246045m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t70 t70Var3 = new t70();
                    if (bArr != null && bArr.length > 0) {
                        t70Var3.parseFrom(bArr);
                    }
                    this.f246046n = t70Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    u70 u70Var3 = new u70();
                    if (bArr2 != null && bArr2.length > 0) {
                        u70Var3.parseFrom(bArr2);
                    }
                    this.f246047o = u70Var3;
                }
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
