package wq4;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jn0 extends yf5 {
    public int A;

    /* renamed from: d */
    public int f402546d;

    /* renamed from: e */
    public String f402547e;

    /* renamed from: f */
    public String f402548f;

    /* renamed from: g */
    public int f402549g;

    /* renamed from: h */
    public vm6 f402550h;

    /* renamed from: i */
    public wm6 f402551i;

    /* renamed from: m */
    public fb f402552m;

    /* renamed from: n */
    public int f402553n;

    /* renamed from: o */
    public String f402554o;

    /* renamed from: p */
    public FinderContact f402555p;

    /* renamed from: q */
    public FinderObject f402556q;

    /* renamed from: r */
    public String f402557r;

    /* renamed from: s */
    public n94 f402558s;

    /* renamed from: t */
    public int f402559t;

    /* renamed from: u */
    public long f402560u;

    /* renamed from: v */
    public int f402561v;

    /* renamed from: w */
    public final LinkedList f402562w = new LinkedList();

    /* renamed from: x */
    public int f402563x;

    /* renamed from: y */
    public int f402564y;

    /* renamed from: z */
    public long f402565z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jn0)) {
            return false;
        }
        jn0 jn0Var = (jn0) fVar;
        return oy0.f.a(this.BaseResponse, jn0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402546d), Integer.valueOf(jn0Var.f402546d)) && oy0.f.a(this.f402547e, jn0Var.f402547e) && oy0.f.a(this.f402548f, jn0Var.f402548f) && oy0.f.a(Integer.valueOf(this.f402549g), Integer.valueOf(jn0Var.f402549g)) && oy0.f.a(this.f402550h, jn0Var.f402550h) && oy0.f.a(this.f402551i, jn0Var.f402551i) && oy0.f.a(this.f402552m, jn0Var.f402552m) && oy0.f.a(Integer.valueOf(this.f402553n), Integer.valueOf(jn0Var.f402553n)) && oy0.f.a(this.f402554o, jn0Var.f402554o) && oy0.f.a(this.f402555p, jn0Var.f402555p) && oy0.f.a(this.f402556q, jn0Var.f402556q) && oy0.f.a(this.f402557r, jn0Var.f402557r) && oy0.f.a(this.f402558s, jn0Var.f402558s) && oy0.f.a(Integer.valueOf(this.f402559t), Integer.valueOf(jn0Var.f402559t)) && oy0.f.a(Long.valueOf(this.f402560u), Long.valueOf(jn0Var.f402560u)) && oy0.f.a(Integer.valueOf(this.f402561v), Integer.valueOf(jn0Var.f402561v)) && oy0.f.a(this.f402562w, jn0Var.f402562w) && oy0.f.a(Integer.valueOf(this.f402563x), Integer.valueOf(jn0Var.f402563x)) && oy0.f.a(Integer.valueOf(this.f402564y), Integer.valueOf(jn0Var.f402564y)) && oy0.f.a(Long.valueOf(this.f402565z), Long.valueOf(jn0Var.f402565z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(jn0Var.A));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402562w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f402546d);
            String str = this.f402547e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402548f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f402549g);
            vm6 vm6Var = this.f402550h;
            if (vm6Var != null) {
                aVar.i(6, vm6Var.computeSize());
                this.f402550h.writeFields(aVar);
            }
            wm6 wm6Var = this.f402551i;
            if (wm6Var != null) {
                aVar.i(7, wm6Var.computeSize());
                this.f402551i.writeFields(aVar);
            }
            fb fbVar = this.f402552m;
            if (fbVar != null) {
                aVar.i(8, fbVar.computeSize());
                this.f402552m.writeFields(aVar);
            }
            aVar.e(9, this.f402553n);
            String str3 = this.f402554o;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            FinderContact finderContact = this.f402555p;
            if (finderContact != null) {
                aVar.i(11, finderContact.computeSize());
                this.f402555p.writeFields(aVar);
            }
            FinderObject finderObject = this.f402556q;
            if (finderObject != null) {
                aVar.i(12, finderObject.computeSize());
                this.f402556q.writeFields(aVar);
            }
            String str4 = this.f402557r;
            if (str4 != null) {
                aVar.j(13, str4);
            }
            n94 n94Var = this.f402558s;
            if (n94Var != null) {
                aVar.i(15, n94Var.computeSize());
                this.f402558s.writeFields(aVar);
            }
            aVar.e(16, this.f402559t);
            aVar.h(17, this.f402560u);
            aVar.e(18, this.f402561v);
            aVar.g(19, 8, linkedList);
            aVar.e(20, this.f402563x);
            aVar.e(21, this.f402564y);
            aVar.h(22, this.f402565z);
            aVar.e(23, this.A);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f402546d);
            String str5 = this.f402547e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f402548f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            int iE = i17 + gl5.a.e(5, this.f402549g);
            vm6 vm6Var2 = this.f402550h;
            if (vm6Var2 != null) {
                iE += gl5.a.i(6, vm6Var2.computeSize());
            }
            wm6 wm6Var2 = this.f402551i;
            if (wm6Var2 != null) {
                iE += gl5.a.i(7, wm6Var2.computeSize());
            }
            fb fbVar2 = this.f402552m;
            if (fbVar2 != null) {
                iE += gl5.a.i(8, fbVar2.computeSize());
            }
            int iE2 = iE + gl5.a.e(9, this.f402553n);
            String str7 = this.f402554o;
            if (str7 != null) {
                iE2 += gl5.a.j(10, str7);
            }
            FinderContact finderContact2 = this.f402555p;
            if (finderContact2 != null) {
                iE2 += gl5.a.i(11, finderContact2.computeSize());
            }
            FinderObject finderObject2 = this.f402556q;
            if (finderObject2 != null) {
                iE2 += gl5.a.i(12, finderObject2.computeSize());
            }
            String str8 = this.f402557r;
            if (str8 != null) {
                iE2 += gl5.a.j(13, str8);
            }
            n94 n94Var2 = this.f402558s;
            if (n94Var2 != null) {
                iE2 += gl5.a.i(15, n94Var2.computeSize());
            }
            return iE2 + gl5.a.e(16, this.f402559t) + gl5.a.h(17, this.f402560u) + gl5.a.e(18, this.f402561v) + gl5.a.g(19, 8, linkedList) + gl5.a.e(20, this.f402563x) + gl5.a.e(21, this.f402564y) + gl5.a.h(22, this.f402565z) + gl5.a.e(23, this.A);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        jn0 jn0Var = (jn0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    jn0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                jn0Var.f402546d = aVar3.g(iIntValue);
                return 0;
            case 3:
                jn0Var.f402547e = aVar3.k(iIntValue);
                return 0;
            case 4:
                jn0Var.f402548f = aVar3.k(iIntValue);
                return 0;
            case 5:
                jn0Var.f402549g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    vm6 vm6Var3 = new vm6();
                    if (bArr3 != null && bArr3.length > 0) {
                        vm6Var3.parseFrom(bArr3);
                    }
                    jn0Var.f402550h = vm6Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    wm6 wm6Var3 = new wm6();
                    if (bArr4 != null && bArr4.length > 0) {
                        wm6Var3.parseFrom(bArr4);
                    }
                    jn0Var.f402551i = wm6Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    fb fbVar3 = new fb();
                    if (bArr5 != null && bArr5.length > 0) {
                        fbVar3.parseFrom(bArr5);
                    }
                    jn0Var.f402552m = fbVar3;
                }
                return 0;
            case 9:
                jn0Var.f402553n = aVar3.g(iIntValue);
                return 0;
            case 10:
                jn0Var.f402554o = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    FinderContact finderContact3 = new FinderContact();
                    if (bArr6 != null && bArr6.length > 0) {
                        finderContact3.parseFrom(bArr6);
                    }
                    jn0Var.f402555p = finderContact3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    FinderObject finderObject3 = new FinderObject();
                    if (bArr7 != null && bArr7.length > 0) {
                        finderObject3.parseFrom(bArr7);
                    }
                    jn0Var.f402556q = finderObject3;
                }
                return 0;
            case 13:
                jn0Var.f402557r = aVar3.k(iIntValue);
                return 0;
            case 14:
            default:
                return -1;
            case 15:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    n94 n94Var3 = new n94();
                    if (bArr8 != null && bArr8.length > 0) {
                        n94Var3.parseFrom(bArr8);
                    }
                    jn0Var.f402558s = n94Var3;
                }
                return 0;
            case 16:
                jn0Var.f402559t = aVar3.g(iIntValue);
                return 0;
            case 17:
                jn0Var.f402560u = aVar3.i(iIntValue);
                return 0;
            case 18:
                jn0Var.f402561v = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    t94 t94Var = new t94();
                    if (bArr9 != null && bArr9.length > 0) {
                        t94Var.parseFrom(bArr9);
                    }
                    jn0Var.f402562w.add(t94Var);
                }
                return 0;
            case 20:
                jn0Var.f402563x = aVar3.g(iIntValue);
                return 0;
            case 21:
                jn0Var.f402564y = aVar3.g(iIntValue);
                return 0;
            case 22:
                jn0Var.f402565z = aVar3.i(iIntValue);
                return 0;
            case 23:
                jn0Var.A = aVar3.g(iIntValue);
                return 0;
        }
    }
}
