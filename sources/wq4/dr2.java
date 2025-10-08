package wq4;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dr2 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public sw1 f397525e;

    /* renamed from: f, reason: collision with root package name */
    public int f397526f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397527g;

    /* renamed from: h, reason: collision with root package name */
    public int f397528h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397529i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f397530m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f397531n;

    /* renamed from: p, reason: collision with root package name */
    public int f397533p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f397534q;

    /* renamed from: r, reason: collision with root package name */
    public int f397535r;

    /* renamed from: s, reason: collision with root package name */
    public d22 f397536s;

    /* renamed from: t, reason: collision with root package name */
    public r22 f397537t;

    /* renamed from: u, reason: collision with root package name */
    public ar2 f397538u;

    /* renamed from: v, reason: collision with root package name */
    public er2 f397539v;

    /* renamed from: w, reason: collision with root package name */
    public int f397540w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f397541x;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f397524d = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f397532o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dr2)) {
            return false;
        }
        dr2 dr2Var = (dr2) fVar;
        return oy0.f.a(this.BaseResponse, dr2Var.BaseResponse) && oy0.f.a(this.f397524d, dr2Var.f397524d) && oy0.f.a(this.f397525e, dr2Var.f397525e) && oy0.f.a(Integer.valueOf(this.f397526f), Integer.valueOf(dr2Var.f397526f)) && oy0.f.a(this.f397527g, dr2Var.f397527g) && oy0.f.a(Integer.valueOf(this.f397528h), Integer.valueOf(dr2Var.f397528h)) && oy0.f.a(this.f397529i, dr2Var.f397529i) && oy0.f.a(Boolean.valueOf(this.f397530m), Boolean.valueOf(dr2Var.f397530m)) && oy0.f.a(Boolean.valueOf(this.f397531n), Boolean.valueOf(dr2Var.f397531n)) && oy0.f.a(this.f397532o, dr2Var.f397532o) && oy0.f.a(Integer.valueOf(this.f397533p), Integer.valueOf(dr2Var.f397533p)) && oy0.f.a(Boolean.valueOf(this.f397534q), Boolean.valueOf(dr2Var.f397534q)) && oy0.f.a(Integer.valueOf(this.f397535r), Integer.valueOf(dr2Var.f397535r)) && oy0.f.a(this.f397536s, dr2Var.f397536s) && oy0.f.a(this.f397537t, dr2Var.f397537t) && oy0.f.a(this.f397538u, dr2Var.f397538u) && oy0.f.a(this.f397539v, dr2Var.f397539v) && oy0.f.a(Integer.valueOf(this.f397540w), Integer.valueOf(dr2Var.f397540w)) && oy0.f.a(Boolean.valueOf(this.f397541x), Boolean.valueOf(dr2Var.f397541x));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397532o;
        LinkedList linkedList2 = this.f397524d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            sw1 sw1Var = this.f397525e;
            if (sw1Var != null) {
                aVar.i(3, sw1Var.computeSize());
                this.f397525e.writeFields(aVar);
            }
            aVar.e(4, this.f397526f);
            com.tencent.mm.protobuf.g gVar = this.f397527g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            aVar.e(6, this.f397528h);
            com.tencent.mm.protobuf.g gVar2 = this.f397529i;
            if (gVar2 != null) {
                aVar.b(7, gVar2);
            }
            aVar.a(8, this.f397530m);
            aVar.a(9, this.f397531n);
            aVar.g(10, 8, linkedList);
            aVar.e(11, this.f397533p);
            aVar.a(12, this.f397534q);
            aVar.e(13, this.f397535r);
            d22 d22Var = this.f397536s;
            if (d22Var != null) {
                aVar.i(14, d22Var.computeSize());
                this.f397536s.writeFields(aVar);
            }
            r22 r22Var = this.f397537t;
            if (r22Var != null) {
                aVar.i(15, r22Var.computeSize());
                this.f397537t.writeFields(aVar);
            }
            ar2 ar2Var = this.f397538u;
            if (ar2Var != null) {
                aVar.i(16, ar2Var.computeSize());
                this.f397538u.writeFields(aVar);
            }
            er2 er2Var = this.f397539v;
            if (er2Var != null) {
                aVar.i(17, er2Var.computeSize());
                this.f397539v.writeFields(aVar);
            }
            aVar.e(18, this.f397540w);
            aVar.a(19, this.f397541x);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, linkedList2);
            sw1 sw1Var2 = this.f397525e;
            if (sw1Var2 != null) {
                i17 += gl5.a.i(3, sw1Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f397526f);
            com.tencent.mm.protobuf.g gVar3 = this.f397527g;
            if (gVar3 != null) {
                iE += gl5.a.b(5, gVar3);
            }
            int iE2 = iE + gl5.a.e(6, this.f397528h);
            com.tencent.mm.protobuf.g gVar4 = this.f397529i;
            if (gVar4 != null) {
                iE2 += gl5.a.b(7, gVar4);
            }
            int iA = iE2 + gl5.a.a(8, this.f397530m) + gl5.a.a(9, this.f397531n) + gl5.a.g(10, 8, linkedList) + gl5.a.e(11, this.f397533p) + gl5.a.a(12, this.f397534q) + gl5.a.e(13, this.f397535r);
            d22 d22Var2 = this.f397536s;
            if (d22Var2 != null) {
                iA += gl5.a.i(14, d22Var2.computeSize());
            }
            r22 r22Var2 = this.f397537t;
            if (r22Var2 != null) {
                iA += gl5.a.i(15, r22Var2.computeSize());
            }
            ar2 ar2Var2 = this.f397538u;
            if (ar2Var2 != null) {
                iA += gl5.a.i(16, ar2Var2.computeSize());
            }
            er2 er2Var2 = this.f397539v;
            if (er2Var2 != null) {
                iA += gl5.a.i(17, er2Var2.computeSize());
            }
            return iA + gl5.a.e(18, this.f397540w) + gl5.a.a(19, this.f397541x);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        dr2 dr2Var = (dr2) objArr[1];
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
                    dr2Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    p22 p22Var = new p22();
                    if (bArr3 != null && bArr3.length > 0) {
                        p22Var.parseFrom(bArr3);
                    }
                    dr2Var.f397524d.add(p22Var);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    sw1 sw1Var3 = new sw1();
                    if (bArr4 != null && bArr4.length > 0) {
                        sw1Var3.parseFrom(bArr4);
                    }
                    dr2Var.f397525e = sw1Var3;
                }
                return 0;
            case 4:
                dr2Var.f397526f = aVar3.g(iIntValue);
                return 0;
            case 5:
                dr2Var.f397527g = aVar3.d(iIntValue);
                return 0;
            case 6:
                dr2Var.f397528h = aVar3.g(iIntValue);
                return 0;
            case 7:
                dr2Var.f397529i = aVar3.d(iIntValue);
                return 0;
            case 8:
                dr2Var.f397530m = aVar3.c(iIntValue);
                return 0;
            case 9:
                dr2Var.f397531n = aVar3.c(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    FinderObject finderObject = new FinderObject();
                    if (bArr5 != null && bArr5.length > 0) {
                        finderObject.parseFrom(bArr5);
                    }
                    dr2Var.f397532o.add(finderObject);
                }
                return 0;
            case 11:
                dr2Var.f397533p = aVar3.g(iIntValue);
                return 0;
            case 12:
                dr2Var.f397534q = aVar3.c(iIntValue);
                return 0;
            case 13:
                dr2Var.f397535r = aVar3.g(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    d22 d22Var3 = new d22();
                    if (bArr6 != null && bArr6.length > 0) {
                        d22Var3.parseFrom(bArr6);
                    }
                    dr2Var.f397536s = d22Var3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    r22 r22Var3 = new r22();
                    if (bArr7 != null && bArr7.length > 0) {
                        r22Var3.parseFrom(bArr7);
                    }
                    dr2Var.f397537t = r22Var3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    ar2 ar2Var3 = new ar2();
                    if (bArr8 != null && bArr8.length > 0) {
                        ar2Var3.parseFrom(bArr8);
                    }
                    dr2Var.f397538u = ar2Var3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    er2 er2Var3 = new er2();
                    if (bArr9 != null && bArr9.length > 0) {
                        er2Var3.parseFrom(bArr9);
                    }
                    dr2Var.f397539v = er2Var3;
                }
                return 0;
            case 18:
                dr2Var.f397540w = aVar3.g(iIntValue);
                return 0;
            case 19:
                dr2Var.f397541x = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
