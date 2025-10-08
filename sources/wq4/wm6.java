package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sv1 f413546d;

    /* renamed from: f, reason: collision with root package name */
    public int f413548f;

    /* renamed from: h, reason: collision with root package name */
    public int f413550h;

    /* renamed from: o, reason: collision with root package name */
    public int f413554o;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413556q;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413558s;

    /* renamed from: t, reason: collision with root package name */
    public long f413559t;

    /* renamed from: u, reason: collision with root package name */
    public long f413560u;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f413547e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f413549g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f413551i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f413552m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f413553n = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f413555p = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f413557r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wm6)) {
            return false;
        }
        wm6 wm6Var = (wm6) fVar;
        return oy0.f.a(this.f413546d, wm6Var.f413546d) && oy0.f.a(this.f413547e, wm6Var.f413547e) && oy0.f.a(Integer.valueOf(this.f413548f), Integer.valueOf(wm6Var.f413548f)) && oy0.f.a(this.f413549g, wm6Var.f413549g) && oy0.f.a(Integer.valueOf(this.f413550h), Integer.valueOf(wm6Var.f413550h)) && oy0.f.a(this.f413551i, wm6Var.f413551i) && oy0.f.a(this.f413552m, wm6Var.f413552m) && oy0.f.a(this.f413553n, wm6Var.f413553n) && oy0.f.a(Integer.valueOf(this.f413554o), Integer.valueOf(wm6Var.f413554o)) && oy0.f.a(this.f413555p, wm6Var.f413555p) && oy0.f.a(this.f413556q, wm6Var.f413556q) && oy0.f.a(this.f413557r, wm6Var.f413557r) && oy0.f.a(this.f413558s, wm6Var.f413558s) && oy0.f.a(Long.valueOf(this.f413559t), Long.valueOf(wm6Var.f413559t)) && oy0.f.a(Long.valueOf(this.f413560u), Long.valueOf(wm6Var.f413560u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413557r;
        LinkedList linkedList2 = this.f413555p;
        LinkedList linkedList3 = this.f413553n;
        LinkedList linkedList4 = this.f413552m;
        LinkedList linkedList5 = this.f413551i;
        LinkedList linkedList6 = this.f413549g;
        LinkedList linkedList7 = this.f413547e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sv1 sv1Var = this.f413546d;
            if (sv1Var != null) {
                aVar.i(1, sv1Var.computeSize());
                this.f413546d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList7);
            aVar.e(3, this.f413548f);
            aVar.g(4, 8, linkedList6);
            aVar.e(5, this.f413550h);
            aVar.g(6, 8, linkedList5);
            aVar.g(7, 8, linkedList4);
            aVar.g(8, 8, linkedList3);
            aVar.e(9, this.f413554o);
            aVar.g(10, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar = this.f413556q;
            if (gVar != null) {
                aVar.b(11, gVar);
            }
            aVar.g(12, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f413558s;
            if (gVar2 != null) {
                aVar.b(13, gVar2);
            }
            aVar.h(14, this.f413559t);
            aVar.h(15, this.f413560u);
            return 0;
        }
        if (i16 == 1) {
            sv1 sv1Var2 = this.f413546d;
            int i17 = (sv1Var2 != null ? gl5.a.i(1, sv1Var2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, linkedList7) + gl5.a.e(3, this.f413548f) + gl5.a.g(4, 8, linkedList6) + gl5.a.e(5, this.f413550h) + gl5.a.g(6, 8, linkedList5) + gl5.a.g(7, 8, linkedList4) + gl5.a.g(8, 8, linkedList3) + gl5.a.e(9, this.f413554o) + gl5.a.g(10, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar3 = this.f413556q;
            if (gVar3 != null) {
                i17 += gl5.a.b(11, gVar3);
            }
            int iG = i17 + gl5.a.g(12, 8, linkedList);
            com.tencent.mm.protobuf.g gVar4 = this.f413558s;
            if (gVar4 != null) {
                iG += gl5.a.b(13, gVar4);
            }
            return iG + gl5.a.h(14, this.f413559t) + gl5.a.h(15, this.f413560u);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList7.clear();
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
        wm6 wm6Var = (wm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    sv1 sv1Var3 = new sv1();
                    if (bArr2 != null && bArr2.length > 0) {
                        sv1Var3.parseFrom(bArr2);
                    }
                    wm6Var.f413546d = sv1Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    FinderObject finderObject = new FinderObject();
                    if (bArr3 != null && bArr3.length > 0) {
                        finderObject.parseFrom(bArr3);
                    }
                    wm6Var.f413547e.add(finderObject);
                }
                return 0;
            case 3:
                wm6Var.f413548f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    FinderObject finderObject2 = new FinderObject();
                    if (bArr4 != null && bArr4.length > 0) {
                        finderObject2.parseFrom(bArr4);
                    }
                    wm6Var.f413549g.add(finderObject2);
                }
                return 0;
            case 5:
                wm6Var.f413550h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    g05 g05Var = new g05();
                    if (bArr5 != null && bArr5.length > 0) {
                        g05Var.parseFrom(bArr5);
                    }
                    wm6Var.f413551i.add(g05Var);
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    g05 g05Var2 = new g05();
                    if (bArr6 != null && bArr6.length > 0) {
                        g05Var2.parseFrom(bArr6);
                    }
                    wm6Var.f413552m.add(g05Var2);
                }
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    FinderObject finderObject3 = new FinderObject();
                    if (bArr7 != null && bArr7.length > 0) {
                        finderObject3.parseFrom(bArr7);
                    }
                    wm6Var.f413553n.add(finderObject3);
                }
                return 0;
            case 9:
                wm6Var.f413554o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    um0 um0Var = new um0();
                    if (bArr8 != null && bArr8.length > 0) {
                        um0Var.parseFrom(bArr8);
                    }
                    wm6Var.f413555p.add(um0Var);
                }
                return 0;
            case 11:
                wm6Var.f413556q = aVar3.d(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    um0 um0Var2 = new um0();
                    if (bArr9 != null && bArr9.length > 0) {
                        um0Var2.parseFrom(bArr9);
                    }
                    wm6Var.f413557r.add(um0Var2);
                }
                return 0;
            case 13:
                wm6Var.f413558s = aVar3.d(iIntValue);
                return 0;
            case 14:
                wm6Var.f413559t = aVar3.i(iIntValue);
                return 0;
            case 15:
                wm6Var.f413560u = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
