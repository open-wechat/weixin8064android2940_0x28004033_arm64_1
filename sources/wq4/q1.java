package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f407893d;

    /* renamed from: e */
    public String f407894e;

    /* renamed from: f */
    public int f407895f;

    /* renamed from: g */
    public String f407896g;

    /* renamed from: h */
    public String f407897h;

    /* renamed from: i */
    public String f407898i;

    /* renamed from: m */
    public m1 f407899m;

    /* renamed from: n */
    public String f407900n;

    /* renamed from: o */
    public l7 f407901o;

    /* renamed from: p */
    public f8 f407902p;

    /* renamed from: q */
    public e8 f407903q;

    /* renamed from: r */
    public e8 f407904r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) fVar;
        return oy0.f.a(Integer.valueOf(this.f407893d), Integer.valueOf(q1Var.f407893d)) && oy0.f.a(this.f407894e, q1Var.f407894e) && oy0.f.a(Integer.valueOf(this.f407895f), Integer.valueOf(q1Var.f407895f)) && oy0.f.a(this.f407896g, q1Var.f407896g) && oy0.f.a(this.f407897h, q1Var.f407897h) && oy0.f.a(this.f407898i, q1Var.f407898i) && oy0.f.a(this.f407899m, q1Var.f407899m) && oy0.f.a(this.f407900n, q1Var.f407900n) && oy0.f.a(this.f407901o, q1Var.f407901o) && oy0.f.a(this.f407902p, q1Var.f407902p) && oy0.f.a(this.f407903q, q1Var.f407903q) && oy0.f.a(this.f407904r, q1Var.f407904r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407893d);
            String str = this.f407894e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407895f);
            String str2 = this.f407896g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f407897h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f407898i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            m1 m1Var = this.f407899m;
            if (m1Var != null) {
                aVar.i(7, m1Var.computeSize());
                this.f407899m.writeFields(aVar);
            }
            String str5 = this.f407900n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            l7 l7Var = this.f407901o;
            if (l7Var != null) {
                aVar.i(9, l7Var.computeSize());
                this.f407901o.writeFields(aVar);
            }
            f8 f8Var = this.f407902p;
            if (f8Var != null) {
                aVar.i(10, f8Var.computeSize());
                this.f407902p.writeFields(aVar);
            }
            e8 e8Var = this.f407903q;
            if (e8Var != null) {
                aVar.i(11, e8Var.computeSize());
                this.f407903q.writeFields(aVar);
            }
            e8 e8Var2 = this.f407904r;
            if (e8Var2 != null) {
                aVar.i(12, e8Var2.computeSize());
                this.f407904r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407893d) + 0;
            String str6 = this.f407894e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            int iE2 = iE + gl5.a.e(3, this.f407895f);
            String str7 = this.f407896g;
            if (str7 != null) {
                iE2 += gl5.a.j(4, str7);
            }
            String str8 = this.f407897h;
            if (str8 != null) {
                iE2 += gl5.a.j(5, str8);
            }
            String str9 = this.f407898i;
            if (str9 != null) {
                iE2 += gl5.a.j(6, str9);
            }
            m1 m1Var2 = this.f407899m;
            if (m1Var2 != null) {
                iE2 += gl5.a.i(7, m1Var2.computeSize());
            }
            String str10 = this.f407900n;
            if (str10 != null) {
                iE2 += gl5.a.j(8, str10);
            }
            l7 l7Var2 = this.f407901o;
            if (l7Var2 != null) {
                iE2 += gl5.a.i(9, l7Var2.computeSize());
            }
            f8 f8Var2 = this.f407902p;
            if (f8Var2 != null) {
                iE2 += gl5.a.i(10, f8Var2.computeSize());
            }
            e8 e8Var3 = this.f407903q;
            if (e8Var3 != null) {
                iE2 += gl5.a.i(11, e8Var3.computeSize());
            }
            e8 e8Var4 = this.f407904r;
            return e8Var4 != null ? iE2 + gl5.a.i(12, e8Var4.computeSize()) : iE2;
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
        q1 q1Var = (q1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q1Var.f407893d = aVar3.g(iIntValue);
                return 0;
            case 2:
                q1Var.f407894e = aVar3.k(iIntValue);
                return 0;
            case 3:
                q1Var.f407895f = aVar3.g(iIntValue);
                return 0;
            case 4:
                q1Var.f407896g = aVar3.k(iIntValue);
                return 0;
            case 5:
                q1Var.f407897h = aVar3.k(iIntValue);
                return 0;
            case 6:
                q1Var.f407898i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    m1 m1Var3 = new m1();
                    if (bArr != null && bArr.length > 0) {
                        m1Var3.parseFrom(bArr);
                    }
                    q1Var.f407899m = m1Var3;
                }
                return 0;
            case 8:
                q1Var.f407900n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    l7 l7Var3 = new l7();
                    if (bArr2 != null && bArr2.length > 0) {
                        l7Var3.parseFrom(bArr2);
                    }
                    q1Var.f407901o = l7Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    f8 f8Var3 = new f8();
                    if (bArr3 != null && bArr3.length > 0) {
                        f8Var3.parseFrom(bArr3);
                    }
                    q1Var.f407902p = f8Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    e8 e8Var5 = new e8();
                    if (bArr4 != null && bArr4.length > 0) {
                        e8Var5.parseFrom(bArr4);
                    }
                    q1Var.f407903q = e8Var5;
                }
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    e8 e8Var6 = new e8();
                    if (bArr5 != null && bArr5.length > 0) {
                        e8Var6.parseFrom(bArr5);
                    }
                    q1Var.f407904r = e8Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
