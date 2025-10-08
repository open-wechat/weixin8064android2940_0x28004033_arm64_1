package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f414194d;

    /* renamed from: e, reason: collision with root package name */
    public jh5 f414195e;

    /* renamed from: f, reason: collision with root package name */
    public String f414196f;

    /* renamed from: g, reason: collision with root package name */
    public bp3 f414197g;

    /* renamed from: h, reason: collision with root package name */
    public String f414198h;

    /* renamed from: i, reason: collision with root package name */
    public gc0 f414199i;

    /* renamed from: m, reason: collision with root package name */
    public g86 f414200m;

    /* renamed from: n, reason: collision with root package name */
    public bs4 f414201n;

    /* renamed from: o, reason: collision with root package name */
    public gc0 f414202o;

    /* renamed from: p, reason: collision with root package name */
    public gc0 f414203p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xc)) {
            return false;
        }
        xc xcVar = (xc) fVar;
        return oy0.f.a(this.f414194d, xcVar.f414194d) && oy0.f.a(this.f414195e, xcVar.f414195e) && oy0.f.a(this.f414196f, xcVar.f414196f) && oy0.f.a(this.f414197g, xcVar.f414197g) && oy0.f.a(this.f414198h, xcVar.f414198h) && oy0.f.a(this.f414199i, xcVar.f414199i) && oy0.f.a(this.f414200m, xcVar.f414200m) && oy0.f.a(this.f414201n, xcVar.f414201n) && oy0.f.a(this.f414202o, xcVar.f414202o) && oy0.f.a(this.f414203p, xcVar.f414203p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f414194d;
            if (str != null) {
                aVar.j(1, str);
            }
            jh5 jh5Var = this.f414195e;
            if (jh5Var != null) {
                aVar.i(2, jh5Var.computeSize());
                this.f414195e.writeFields(aVar);
            }
            String str2 = this.f414196f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            bp3 bp3Var = this.f414197g;
            if (bp3Var != null) {
                aVar.i(4, bp3Var.computeSize());
                this.f414197g.writeFields(aVar);
            }
            String str3 = this.f414198h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            gc0 gc0Var = this.f414199i;
            if (gc0Var != null) {
                aVar.i(6, gc0Var.computeSize());
                this.f414199i.writeFields(aVar);
            }
            g86 g86Var = this.f414200m;
            if (g86Var != null) {
                aVar.i(7, g86Var.computeSize());
                this.f414200m.writeFields(aVar);
            }
            bs4 bs4Var = this.f414201n;
            if (bs4Var != null) {
                aVar.i(8, bs4Var.computeSize());
                this.f414201n.writeFields(aVar);
            }
            gc0 gc0Var2 = this.f414202o;
            if (gc0Var2 != null) {
                aVar.i(9, gc0Var2.computeSize());
                this.f414202o.writeFields(aVar);
            }
            gc0 gc0Var3 = this.f414203p;
            if (gc0Var3 != null) {
                aVar.i(10, gc0Var3.computeSize());
                this.f414203p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f414194d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            jh5 jh5Var2 = this.f414195e;
            if (jh5Var2 != null) {
                iJ += gl5.a.i(2, jh5Var2.computeSize());
            }
            String str5 = this.f414196f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            bp3 bp3Var2 = this.f414197g;
            if (bp3Var2 != null) {
                iJ += gl5.a.i(4, bp3Var2.computeSize());
            }
            String str6 = this.f414198h;
            if (str6 != null) {
                iJ += gl5.a.j(5, str6);
            }
            gc0 gc0Var4 = this.f414199i;
            if (gc0Var4 != null) {
                iJ += gl5.a.i(6, gc0Var4.computeSize());
            }
            g86 g86Var2 = this.f414200m;
            if (g86Var2 != null) {
                iJ += gl5.a.i(7, g86Var2.computeSize());
            }
            bs4 bs4Var2 = this.f414201n;
            if (bs4Var2 != null) {
                iJ += gl5.a.i(8, bs4Var2.computeSize());
            }
            gc0 gc0Var5 = this.f414202o;
            if (gc0Var5 != null) {
                iJ += gl5.a.i(9, gc0Var5.computeSize());
            }
            gc0 gc0Var6 = this.f414203p;
            return gc0Var6 != null ? iJ + gl5.a.i(10, gc0Var6.computeSize()) : iJ;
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
        xc xcVar = (xc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xcVar.f414194d = aVar3.k(iIntValue);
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
                    xcVar.f414195e = jh5Var3;
                }
                return 0;
            case 3:
                xcVar.f414196f = aVar3.k(iIntValue);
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
                    xcVar.f414197g = bp3Var3;
                }
                return 0;
            case 5:
                xcVar.f414198h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    gc0 gc0Var7 = new gc0();
                    if (bArr3 != null && bArr3.length > 0) {
                        gc0Var7.parseFrom(bArr3);
                    }
                    xcVar.f414199i = gc0Var7;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    g86 g86Var3 = new g86();
                    if (bArr4 != null && bArr4.length > 0) {
                        g86Var3.parseFrom(bArr4);
                    }
                    xcVar.f414200m = g86Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    bs4 bs4Var3 = new bs4();
                    if (bArr5 != null && bArr5.length > 0) {
                        bs4Var3.parseFrom(bArr5);
                    }
                    xcVar.f414201n = bs4Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    gc0 gc0Var8 = new gc0();
                    if (bArr6 != null && bArr6.length > 0) {
                        gc0Var8.parseFrom(bArr6);
                    }
                    xcVar.f414202o = gc0Var8;
                }
                return 0;
            case 10:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    gc0 gc0Var9 = new gc0();
                    if (bArr7 != null && bArr7.length > 0) {
                        gc0Var9.parseFrom(bArr7);
                    }
                    xcVar.f414203p = gc0Var9;
                }
                return 0;
            default:
                return -1;
        }
    }
}
