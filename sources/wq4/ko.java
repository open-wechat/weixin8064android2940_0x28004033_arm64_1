package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ko extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f403295d;

    /* renamed from: e, reason: collision with root package name */
    public jh5 f403296e;

    /* renamed from: f, reason: collision with root package name */
    public int f403297f;

    /* renamed from: g, reason: collision with root package name */
    public bp3 f403298g;

    /* renamed from: h, reason: collision with root package name */
    public String f403299h;

    /* renamed from: i, reason: collision with root package name */
    public String f403300i;

    /* renamed from: m, reason: collision with root package name */
    public int f403301m;

    /* renamed from: n, reason: collision with root package name */
    public a20 f403302n;

    /* renamed from: o, reason: collision with root package name */
    public long f403303o;

    /* renamed from: p, reason: collision with root package name */
    public long f403304p;

    /* renamed from: q, reason: collision with root package name */
    public gc0 f403305q;

    /* renamed from: r, reason: collision with root package name */
    public gc0 f403306r;

    /* renamed from: s, reason: collision with root package name */
    public long f403307s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ko)) {
            return false;
        }
        ko koVar = (ko) fVar;
        return oy0.f.a(Integer.valueOf(this.f403295d), Integer.valueOf(koVar.f403295d)) && oy0.f.a(this.f403296e, koVar.f403296e) && oy0.f.a(Integer.valueOf(this.f403297f), Integer.valueOf(koVar.f403297f)) && oy0.f.a(this.f403298g, koVar.f403298g) && oy0.f.a(this.f403299h, koVar.f403299h) && oy0.f.a(this.f403300i, koVar.f403300i) && oy0.f.a(Integer.valueOf(this.f403301m), Integer.valueOf(koVar.f403301m)) && oy0.f.a(this.f403302n, koVar.f403302n) && oy0.f.a(Long.valueOf(this.f403303o), Long.valueOf(koVar.f403303o)) && oy0.f.a(Long.valueOf(this.f403304p), Long.valueOf(koVar.f403304p)) && oy0.f.a(this.f403305q, koVar.f403305q) && oy0.f.a(this.f403306r, koVar.f403306r) && oy0.f.a(Long.valueOf(this.f403307s), Long.valueOf(koVar.f403307s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f403295d);
            jh5 jh5Var = this.f403296e;
            if (jh5Var != null) {
                aVar.i(2, jh5Var.computeSize());
                this.f403296e.writeFields(aVar);
            }
            aVar.e(3, this.f403297f);
            bp3 bp3Var = this.f403298g;
            if (bp3Var != null) {
                aVar.i(4, bp3Var.computeSize());
                this.f403298g.writeFields(aVar);
            }
            String str = this.f403299h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f403300i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f403301m);
            a20 a20Var = this.f403302n;
            if (a20Var != null) {
                aVar.i(8, a20Var.computeSize());
                this.f403302n.writeFields(aVar);
            }
            aVar.h(9, this.f403303o);
            aVar.h(10, this.f403304p);
            gc0 gc0Var = this.f403305q;
            if (gc0Var != null) {
                aVar.i(11, gc0Var.computeSize());
                this.f403305q.writeFields(aVar);
            }
            gc0 gc0Var2 = this.f403306r;
            if (gc0Var2 != null) {
                aVar.i(12, gc0Var2.computeSize());
                this.f403306r.writeFields(aVar);
            }
            aVar.h(13, this.f403307s);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f403295d) + 0;
            jh5 jh5Var2 = this.f403296e;
            if (jh5Var2 != null) {
                iE += gl5.a.i(2, jh5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(3, this.f403297f);
            bp3 bp3Var2 = this.f403298g;
            if (bp3Var2 != null) {
                iE2 += gl5.a.i(4, bp3Var2.computeSize());
            }
            String str3 = this.f403299h;
            if (str3 != null) {
                iE2 += gl5.a.j(5, str3);
            }
            String str4 = this.f403300i;
            if (str4 != null) {
                iE2 += gl5.a.j(6, str4);
            }
            int iE3 = iE2 + gl5.a.e(7, this.f403301m);
            a20 a20Var2 = this.f403302n;
            if (a20Var2 != null) {
                iE3 += gl5.a.i(8, a20Var2.computeSize());
            }
            int iH = iE3 + gl5.a.h(9, this.f403303o) + gl5.a.h(10, this.f403304p);
            gc0 gc0Var3 = this.f403305q;
            if (gc0Var3 != null) {
                iH += gl5.a.i(11, gc0Var3.computeSize());
            }
            gc0 gc0Var4 = this.f403306r;
            if (gc0Var4 != null) {
                iH += gl5.a.i(12, gc0Var4.computeSize());
            }
            return iH + gl5.a.h(13, this.f403307s);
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
        ko koVar = (ko) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                koVar.f403295d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jh5 jh5Var3 = new jh5();
                    if (bArr != null && bArr.length > 0) {
                        jh5Var3.parseFrom(bArr);
                    }
                    koVar.f403296e = jh5Var3;
                }
                return 0;
            case 3:
                koVar.f403297f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    bp3 bp3Var3 = new bp3();
                    if (bArr2 != null && bArr2.length > 0) {
                        bp3Var3.parseFrom(bArr2);
                    }
                    koVar.f403298g = bp3Var3;
                }
                return 0;
            case 5:
                koVar.f403299h = aVar3.k(iIntValue);
                return 0;
            case 6:
                koVar.f403300i = aVar3.k(iIntValue);
                return 0;
            case 7:
                koVar.f403301m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a20 a20Var3 = new a20();
                    if (bArr3 != null && bArr3.length > 0) {
                        a20Var3.parseFrom(bArr3);
                    }
                    koVar.f403302n = a20Var3;
                }
                return 0;
            case 9:
                koVar.f403303o = aVar3.i(iIntValue);
                return 0;
            case 10:
                koVar.f403304p = aVar3.i(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    gc0 gc0Var5 = new gc0();
                    if (bArr4 != null && bArr4.length > 0) {
                        gc0Var5.parseFrom(bArr4);
                    }
                    koVar.f403305q = gc0Var5;
                }
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    gc0 gc0Var6 = new gc0();
                    if (bArr5 != null && bArr5.length > 0) {
                        gc0Var6.parseFrom(bArr5);
                    }
                    koVar.f403306r = gc0Var6;
                }
                return 0;
            case 13:
                koVar.f403307s = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
