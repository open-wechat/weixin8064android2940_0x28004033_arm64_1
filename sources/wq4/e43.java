package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class e43 extends com.tencent.mm.protobuf.f implements vt5 {

    /* renamed from: d, reason: collision with root package name */
    public int f397897d;

    /* renamed from: e, reason: collision with root package name */
    public int f397898e;

    /* renamed from: f, reason: collision with root package name */
    public int f397899f;

    /* renamed from: g, reason: collision with root package name */
    public int f397900g;

    /* renamed from: n, reason: collision with root package name */
    public int f397904n;

    /* renamed from: o, reason: collision with root package name */
    public int f397905o;

    /* renamed from: p, reason: collision with root package name */
    public int f397906p;

    /* renamed from: q, reason: collision with root package name */
    public int f397907q;

    /* renamed from: r, reason: collision with root package name */
    public int f397908r;

    /* renamed from: s, reason: collision with root package name */
    public int f397909s;

    /* renamed from: w, reason: collision with root package name */
    public om3 f397913w;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f397901h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f397902i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f397903m = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f397910t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f397911u = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f397912v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e43)) {
            return false;
        }
        e43 e43Var = (e43) fVar;
        return oy0.f.a(Integer.valueOf(this.f397897d), Integer.valueOf(e43Var.f397897d)) && oy0.f.a(Integer.valueOf(this.f397898e), Integer.valueOf(e43Var.f397898e)) && oy0.f.a(Integer.valueOf(this.f397899f), Integer.valueOf(e43Var.f397899f)) && oy0.f.a(Integer.valueOf(this.f397900g), Integer.valueOf(e43Var.f397900g)) && oy0.f.a(this.f397901h, e43Var.f397901h) && oy0.f.a(this.f397902i, e43Var.f397902i) && oy0.f.a(this.f397903m, e43Var.f397903m) && oy0.f.a(Integer.valueOf(this.f397904n), Integer.valueOf(e43Var.f397904n)) && oy0.f.a(Integer.valueOf(this.f397905o), Integer.valueOf(e43Var.f397905o)) && oy0.f.a(Integer.valueOf(this.f397906p), Integer.valueOf(e43Var.f397906p)) && oy0.f.a(Integer.valueOf(this.f397907q), Integer.valueOf(e43Var.f397907q)) && oy0.f.a(Integer.valueOf(this.f397908r), Integer.valueOf(e43Var.f397908r)) && oy0.f.a(Integer.valueOf(this.f397909s), Integer.valueOf(e43Var.f397909s)) && oy0.f.a(this.f397910t, e43Var.f397910t) && oy0.f.a(this.f397911u, e43Var.f397911u) && oy0.f.a(this.f397912v, e43Var.f397912v) && oy0.f.a(this.f397913w, e43Var.f397913w);
    }

    @Override // wq4.vt5
    public final int getRet() {
        return this.f397897d;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397912v;
        LinkedList linkedList2 = this.f397911u;
        LinkedList linkedList3 = this.f397910t;
        LinkedList linkedList4 = this.f397903m;
        LinkedList linkedList5 = this.f397902i;
        LinkedList linkedList6 = this.f397901h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397897d);
            aVar.e(2, this.f397898e);
            aVar.e(3, this.f397899f);
            aVar.e(4, this.f397900g);
            aVar.g(5, 8, linkedList6);
            aVar.g(6, 8, linkedList5);
            aVar.g(7, 8, linkedList4);
            aVar.e(8, this.f397904n);
            aVar.e(9, this.f397905o);
            aVar.e(10, this.f397906p);
            aVar.e(11, this.f397907q);
            aVar.e(12, this.f397908r);
            aVar.e(13, this.f397909s);
            aVar.g(14, 8, linkedList3);
            aVar.g(15, 8, linkedList2);
            aVar.g(16, 8, linkedList);
            om3 om3Var = this.f397913w;
            if (om3Var != null) {
                aVar.i(17, om3Var.computeSize());
                this.f397913w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397897d) + 0 + gl5.a.e(2, this.f397898e) + gl5.a.e(3, this.f397899f) + gl5.a.e(4, this.f397900g) + gl5.a.g(5, 8, linkedList6) + gl5.a.g(6, 8, linkedList5) + gl5.a.g(7, 8, linkedList4) + gl5.a.e(8, this.f397904n) + gl5.a.e(9, this.f397905o) + gl5.a.e(10, this.f397906p) + gl5.a.e(11, this.f397907q) + gl5.a.e(12, this.f397908r) + gl5.a.e(13, this.f397909s) + gl5.a.g(14, 8, linkedList3) + gl5.a.g(15, 8, linkedList2) + gl5.a.g(16, 8, linkedList);
            om3 om3Var2 = this.f397913w;
            return om3Var2 != null ? iE + gl5.a.i(17, om3Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        e43 e43Var = (e43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e43Var.f397897d = aVar3.g(iIntValue);
                return 0;
            case 2:
                e43Var.f397898e = aVar3.g(iIntValue);
                return 0;
            case 3:
                e43Var.f397899f = aVar3.g(iIntValue);
                return 0;
            case 4:
                e43Var.f397900g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    n26 n26Var = new n26();
                    if (bArr2 != null && bArr2.length > 0) {
                        n26Var.parseFrom(bArr2);
                    }
                    e43Var.f397901h.add(n26Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    n26 n26Var2 = new n26();
                    if (bArr3 != null && bArr3.length > 0) {
                        n26Var2.parseFrom(bArr3);
                    }
                    e43Var.f397902i.add(n26Var2);
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    n26 n26Var3 = new n26();
                    if (bArr4 != null && bArr4.length > 0) {
                        n26Var3.parseFrom(bArr4);
                    }
                    e43Var.f397903m.add(n26Var3);
                }
                return 0;
            case 8:
                e43Var.f397904n = aVar3.g(iIntValue);
                return 0;
            case 9:
                e43Var.f397905o = aVar3.g(iIntValue);
                return 0;
            case 10:
                e43Var.f397906p = aVar3.g(iIntValue);
                return 0;
            case 11:
                e43Var.f397907q = aVar3.g(iIntValue);
                return 0;
            case 12:
                e43Var.f397908r = aVar3.g(iIntValue);
                return 0;
            case 13:
                e43Var.f397909s = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    n26 n26Var4 = new n26();
                    if (bArr5 != null && bArr5.length > 0) {
                        n26Var4.parseFrom(bArr5);
                    }
                    e43Var.f397910t.add(n26Var4);
                }
                return 0;
            case 15:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    n26 n26Var5 = new n26();
                    if (bArr6 != null && bArr6.length > 0) {
                        n26Var5.parseFrom(bArr6);
                    }
                    e43Var.f397911u.add(n26Var5);
                }
                return 0;
            case 16:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    n26 n26Var6 = new n26();
                    if (bArr7 != null && bArr7.length > 0) {
                        n26Var6.parseFrom(bArr7);
                    }
                    e43Var.f397912v.add(n26Var6);
                }
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    om3 om3Var3 = new om3();
                    if (bArr8 != null && bArr8.length > 0) {
                        om3Var3.parseFrom(bArr8);
                    }
                    e43Var.f397913w = om3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
