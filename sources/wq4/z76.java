package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class z76 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f415804d;

    /* renamed from: e */
    public String f415805e;

    /* renamed from: f */
    public String f415806f;

    /* renamed from: g */
    public float f415807g;

    /* renamed from: h */
    public jh5 f415808h;

    /* renamed from: i */
    public int f415809i;

    /* renamed from: m */
    public String f415810m;

    /* renamed from: n */
    public gc0 f415811n;

    /* renamed from: o */
    public gc0 f415812o;

    /* renamed from: p */
    public float f415813p;

    /* renamed from: q */
    public int f415814q;

    /* renamed from: r */
    public t50 f415815r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z76)) {
            return false;
        }
        z76 z76Var = (z76) fVar;
        return oy0.f.a(Long.valueOf(this.f415804d), Long.valueOf(z76Var.f415804d)) && oy0.f.a(this.f415805e, z76Var.f415805e) && oy0.f.a(this.f415806f, z76Var.f415806f) && oy0.f.a(Float.valueOf(this.f415807g), Float.valueOf(z76Var.f415807g)) && oy0.f.a(this.f415808h, z76Var.f415808h) && oy0.f.a(Integer.valueOf(this.f415809i), Integer.valueOf(z76Var.f415809i)) && oy0.f.a(this.f415810m, z76Var.f415810m) && oy0.f.a(this.f415811n, z76Var.f415811n) && oy0.f.a(this.f415812o, z76Var.f415812o) && oy0.f.a(Float.valueOf(this.f415813p), Float.valueOf(z76Var.f415813p)) && oy0.f.a(Integer.valueOf(this.f415814q), Integer.valueOf(z76Var.f415814q)) && oy0.f.a(this.f415815r, z76Var.f415815r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f415804d);
            String str = this.f415805e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415806f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.d(4, this.f415807g);
            jh5 jh5Var = this.f415808h;
            if (jh5Var != null) {
                aVar.i(5, jh5Var.computeSize());
                this.f415808h.writeFields(aVar);
            }
            aVar.e(6, this.f415809i);
            String str3 = this.f415810m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            gc0 gc0Var = this.f415811n;
            if (gc0Var != null) {
                aVar.i(8, gc0Var.computeSize());
                this.f415811n.writeFields(aVar);
            }
            gc0 gc0Var2 = this.f415812o;
            if (gc0Var2 != null) {
                aVar.i(9, gc0Var2.computeSize());
                this.f415812o.writeFields(aVar);
            }
            aVar.d(10, this.f415813p);
            aVar.e(11, this.f415814q);
            t50 t50Var = this.f415815r;
            if (t50Var == null) {
                return 0;
            }
            aVar.i(12, t50Var.computeSize());
            this.f415815r.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f415804d) + 0;
            String str4 = this.f415805e;
            if (str4 != null) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.f415806f;
            if (str5 != null) {
                iH += gl5.a.j(3, str5);
            }
            int iD = iH + gl5.a.d(4, this.f415807g);
            jh5 jh5Var2 = this.f415808h;
            if (jh5Var2 != null) {
                iD += gl5.a.i(5, jh5Var2.computeSize());
            }
            int iE = iD + gl5.a.e(6, this.f415809i);
            String str6 = this.f415810m;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            gc0 gc0Var3 = this.f415811n;
            if (gc0Var3 != null) {
                iE += gl5.a.i(8, gc0Var3.computeSize());
            }
            gc0 gc0Var4 = this.f415812o;
            if (gc0Var4 != null) {
                iE += gl5.a.i(9, gc0Var4.computeSize());
            }
            int iD2 = iE + gl5.a.d(10, this.f415813p) + gl5.a.e(11, this.f415814q);
            t50 t50Var2 = this.f415815r;
            return t50Var2 != null ? iD2 + gl5.a.i(12, t50Var2.computeSize()) : iD2;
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
        z76 z76Var = (z76) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z76Var.f415804d = aVar3.i(iIntValue);
                return 0;
            case 2:
                z76Var.f415805e = aVar3.k(iIntValue);
                return 0;
            case 3:
                z76Var.f415806f = aVar3.k(iIntValue);
                return 0;
            case 4:
                z76Var.f415807g = aVar3.f(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jh5 jh5Var3 = new jh5();
                    if (bArr != null && bArr.length > 0) {
                        jh5Var3.parseFrom(bArr);
                    }
                    z76Var.f415808h = jh5Var3;
                }
                return 0;
            case 6:
                z76Var.f415809i = aVar3.g(iIntValue);
                return 0;
            case 7:
                z76Var.f415810m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    gc0 gc0Var5 = new gc0();
                    if (bArr2 != null && bArr2.length > 0) {
                        gc0Var5.parseFrom(bArr2);
                    }
                    z76Var.f415811n = gc0Var5;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    gc0 gc0Var6 = new gc0();
                    if (bArr3 != null && bArr3.length > 0) {
                        gc0Var6.parseFrom(bArr3);
                    }
                    z76Var.f415812o = gc0Var6;
                }
                return 0;
            case 10:
                z76Var.f415813p = aVar3.f(iIntValue);
                return 0;
            case 11:
                z76Var.f415814q = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    t50 t50Var3 = new t50();
                    if (bArr4 != null && bArr4.length > 0) {
                        t50Var3.parseFrom(bArr4);
                    }
                    z76Var.f415815r = t50Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
