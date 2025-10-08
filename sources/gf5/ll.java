package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ll extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f242001d;

    /* renamed from: e, reason: collision with root package name */
    public wn f242002e;

    /* renamed from: f, reason: collision with root package name */
    public xr f242003f;

    /* renamed from: g, reason: collision with root package name */
    public o50 f242004g;

    /* renamed from: h, reason: collision with root package name */
    public String f242005h;

    /* renamed from: i, reason: collision with root package name */
    public String f242006i;

    /* renamed from: n, reason: collision with root package name */
    public q2 f242008n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f242009o;

    /* renamed from: q, reason: collision with root package name */
    public u50 f242011q;

    /* renamed from: r, reason: collision with root package name */
    public n50 f242012r;

    /* renamed from: s, reason: collision with root package name */
    public q50 f242013s;

    /* renamed from: t, reason: collision with root package name */
    public v50 f242014t;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f242007m = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f242010p = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f242015u = new boolean[17];

    static {
        new ll();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ll parseFrom(byte[] bArr) {
        return (ll) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ll)) {
            return false;
        }
        ll llVar = (ll) fVar;
        return oy0.f.a(Integer.valueOf(this.f242001d), Integer.valueOf(llVar.f242001d)) && oy0.f.a(this.f242002e, llVar.f242002e) && oy0.f.a(this.f242003f, llVar.f242003f) && oy0.f.a(this.f242004g, llVar.f242004g) && oy0.f.a(this.f242005h, llVar.f242005h) && oy0.f.a(this.f242006i, llVar.f242006i) && oy0.f.a(this.f242007m, llVar.f242007m) && oy0.f.a(this.f242008n, llVar.f242008n) && oy0.f.a(Boolean.valueOf(this.f242009o), Boolean.valueOf(llVar.f242009o)) && oy0.f.a(this.f242010p, llVar.f242010p) && oy0.f.a(this.f242011q, llVar.f242011q) && oy0.f.a(this.f242012r, llVar.f242012r) && oy0.f.a(this.f242013s, llVar.f242013s) && oy0.f.a(this.f242014t, llVar.f242014t);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ll();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242010p;
        LinkedList linkedList2 = this.f242007m;
        boolean[] zArr = this.f242015u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f242001d);
            }
            wn wnVar = this.f242002e;
            if (wnVar != null && zArr[3]) {
                aVar.i(3, wnVar.computeSize());
                this.f242002e.writeFields(aVar);
            }
            xr xrVar = this.f242003f;
            if (xrVar != null && zArr[4]) {
                aVar.i(4, xrVar.computeSize());
                this.f242003f.writeFields(aVar);
            }
            o50 o50Var = this.f242004g;
            if (o50Var != null && zArr[5]) {
                aVar.i(5, o50Var.computeSize());
                this.f242004g.writeFields(aVar);
            }
            String str = this.f242005h;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            String str2 = this.f242006i;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            aVar.g(8, 8, linkedList2);
            q2 q2Var = this.f242008n;
            if (q2Var != null && zArr[9]) {
                aVar.i(9, q2Var.computeSize());
                this.f242008n.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.a(10, this.f242009o);
            }
            aVar.g(12, 8, linkedList);
            u50 u50Var = this.f242011q;
            if (u50Var != null && zArr[13]) {
                aVar.i(13, u50Var.computeSize());
                this.f242011q.writeFields(aVar);
            }
            n50 n50Var = this.f242012r;
            if (n50Var != null && zArr[14]) {
                aVar.i(14, n50Var.computeSize());
                this.f242012r.writeFields(aVar);
            }
            q50 q50Var = this.f242013s;
            if (q50Var != null && zArr[15]) {
                aVar.i(15, q50Var.computeSize());
                this.f242013s.writeFields(aVar);
            }
            v50 v50Var = this.f242014t;
            if (v50Var != null && zArr[16]) {
                aVar.i(16, v50Var.computeSize());
                this.f242014t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f242001d) + 0 : 0;
            wn wnVar2 = this.f242002e;
            if (wnVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, wnVar2.computeSize());
            }
            xr xrVar2 = this.f242003f;
            if (xrVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, xrVar2.computeSize());
            }
            o50 o50Var2 = this.f242004g;
            if (o50Var2 != null && zArr[5]) {
                iE += gl5.a.i(5, o50Var2.computeSize());
            }
            String str3 = this.f242005h;
            if (str3 != null && zArr[6]) {
                iE += gl5.a.j(6, str3);
            }
            String str4 = this.f242006i;
            if (str4 != null && zArr[7]) {
                iE += gl5.a.j(7, str4);
            }
            int iG = iE + gl5.a.g(8, 8, linkedList2);
            q2 q2Var2 = this.f242008n;
            if (q2Var2 != null && zArr[9]) {
                iG += gl5.a.i(9, q2Var2.computeSize());
            }
            if (zArr[10]) {
                iG += gl5.a.a(10, this.f242009o);
            }
            int iG2 = iG + gl5.a.g(12, 8, linkedList);
            u50 u50Var2 = this.f242011q;
            if (u50Var2 != null && zArr[13]) {
                iG2 += gl5.a.i(13, u50Var2.computeSize());
            }
            n50 n50Var2 = this.f242012r;
            if (n50Var2 != null && zArr[14]) {
                iG2 += gl5.a.i(14, n50Var2.computeSize());
            }
            q50 q50Var2 = this.f242013s;
            if (q50Var2 != null && zArr[15]) {
                iG2 += gl5.a.i(15, q50Var2.computeSize());
            }
            v50 v50Var2 = this.f242014t;
            return (v50Var2 == null || !zArr[16]) ? iG2 : iG2 + gl5.a.i(16, v50Var2.computeSize());
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
                this.f242001d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
            case 11:
            default:
                return -1;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wn wnVar3 = new wn();
                    if (bArr != null && bArr.length > 0) {
                        wnVar3.parseFrom(bArr);
                    }
                    this.f242002e = wnVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    xr xrVar3 = new xr();
                    if (bArr2 != null && bArr2.length > 0) {
                        xrVar3.parseFrom(bArr2);
                    }
                    this.f242003f = xrVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    o50 o50Var3 = new o50();
                    if (bArr3 != null && bArr3.length > 0) {
                        o50Var3.parseFrom(bArr3);
                    }
                    this.f242004g = o50Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f242005h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f242006i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    p2 p2Var = new p2();
                    if (bArr4 != null && bArr4.length > 0) {
                        p2Var.parseFrom(bArr4);
                    }
                    linkedList2.add(p2Var);
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    q2 q2Var3 = new q2();
                    if (bArr5 != null && bArr5.length > 0) {
                        q2Var3.parseFrom(bArr5);
                    }
                    this.f242008n = q2Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f242009o = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    r50 r50Var = new r50();
                    if (bArr6 != null && bArr6.length > 0) {
                        r50Var.parseFrom(bArr6);
                    }
                    linkedList.add(r50Var);
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    u50 u50Var3 = new u50();
                    if (bArr7 != null && bArr7.length > 0) {
                        u50Var3.parseFrom(bArr7);
                    }
                    this.f242011q = u50Var3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    n50 n50Var3 = new n50();
                    if (bArr8 != null && bArr8.length > 0) {
                        n50Var3.parseFrom(bArr8);
                    }
                    this.f242012r = n50Var3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    q50 q50Var3 = new q50();
                    if (bArr9 != null && bArr9.length > 0) {
                        q50Var3.parseFrom(bArr9);
                    }
                    this.f242013s = q50Var3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    v50 v50Var3 = new v50();
                    if (bArr10 != null && bArr10.length > 0) {
                        v50Var3.parseFrom(bArr10);
                    }
                    this.f242014t = v50Var3;
                }
                zArr[16] = true;
                return 0;
        }
    }
}
