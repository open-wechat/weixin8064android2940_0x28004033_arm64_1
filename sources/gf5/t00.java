package gf5;

import android.util.ArrayMap;
import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class t00 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f244450d;

    /* renamed from: e, reason: collision with root package name */
    public int f244451e;

    /* renamed from: f, reason: collision with root package name */
    public int f244452f;

    /* renamed from: g, reason: collision with root package name */
    public r00 f244453g;

    /* renamed from: h, reason: collision with root package name */
    public q00 f244454h;

    /* renamed from: i, reason: collision with root package name */
    public int f244455i;

    /* renamed from: m, reason: collision with root package name */
    public p00 f244456m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244457n;

    /* renamed from: o, reason: collision with root package name */
    public int f244458o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f244459p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244460q;

    /* renamed from: r, reason: collision with root package name */
    public int f244461r;

    /* renamed from: s, reason: collision with root package name */
    public String f244462s;

    /* renamed from: t, reason: collision with root package name */
    public s00 f244463t;

    /* renamed from: u, reason: collision with root package name */
    public uw f244464u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayMap f244465v = new ArrayMap();

    static {
        new t00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t00 parseFrom(byte[] bArr) {
        return (t00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t00)) {
            return false;
        }
        t00 t00Var = (t00) fVar;
        return oy0.f.a(this.BaseResponse, t00Var.BaseResponse) && oy0.f.a(this.f244450d, t00Var.f244450d) && oy0.f.a(Integer.valueOf(this.f244451e), Integer.valueOf(t00Var.f244451e)) && oy0.f.a(Integer.valueOf(this.f244452f), Integer.valueOf(t00Var.f244452f)) && oy0.f.a(this.f244453g, t00Var.f244453g) && oy0.f.a(this.f244454h, t00Var.f244454h) && oy0.f.a(Integer.valueOf(this.f244455i), Integer.valueOf(t00Var.f244455i)) && oy0.f.a(this.f244456m, t00Var.f244456m) && oy0.f.a(this.f244457n, t00Var.f244457n) && oy0.f.a(Integer.valueOf(this.f244458o), Integer.valueOf(t00Var.f244458o)) && oy0.f.a(Boolean.valueOf(this.f244459p), Boolean.valueOf(t00Var.f244459p)) && oy0.f.a(this.f244460q, t00Var.f244460q) && oy0.f.a(Integer.valueOf(this.f244461r), Integer.valueOf(t00Var.f244461r)) && oy0.f.a(this.f244462s, t00Var.f244462s) && oy0.f.a(this.f244463t, t00Var.f244463t) && oy0.f.a(this.f244464u, t00Var.f244464u);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return hasFieldNumber(1) ? this.BaseResponse : new wq4.kd();
    }

    public boolean hasFieldNumber(int i16) {
        return Boolean.TRUE.equals(this.f244465v.get(Integer.valueOf(i16)));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                aVar.i(1, this.BaseResponse.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            if (this.f244450d != null && hasFieldNumber(2)) {
                aVar.j(2, this.f244450d);
            }
            if (hasFieldNumber(3)) {
                aVar.e(3, this.f244451e);
            }
            if (hasFieldNumber(4)) {
                aVar.e(4, this.f244452f);
            }
            if (this.f244453g != null && hasFieldNumber(5)) {
                aVar.i(5, this.f244453g.computeSize());
                this.f244453g.writeFields(aVar);
            }
            if (this.f244454h != null && hasFieldNumber(6)) {
                aVar.i(6, this.f244454h.computeSize());
                this.f244454h.writeFields(aVar);
            }
            if (hasFieldNumber(7)) {
                aVar.e(7, this.f244455i);
            }
            if (this.f244456m != null && hasFieldNumber(8)) {
                aVar.i(8, this.f244456m.computeSize());
                this.f244456m.writeFields(aVar);
            }
            if (this.f244457n != null && hasFieldNumber(9)) {
                aVar.b(9, this.f244457n);
            }
            if (hasFieldNumber(10)) {
                aVar.e(10, this.f244458o);
            }
            if (hasFieldNumber(11)) {
                aVar.a(11, this.f244459p);
            }
            if (this.f244460q != null && hasFieldNumber(12)) {
                aVar.b(12, this.f244460q);
            }
            if (hasFieldNumber(13)) {
                aVar.e(13, this.f244461r);
            }
            if (this.f244462s != null && hasFieldNumber(14)) {
                aVar.j(14, this.f244462s);
            }
            if (this.f244463t != null && hasFieldNumber(15)) {
                aVar.i(15, this.f244463t.computeSize());
                this.f244463t.writeFields(aVar);
            }
            if (this.f244464u != null && hasFieldNumber(1001)) {
                aVar.i(1001, this.f244464u.computeSize());
                this.f244464u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            if (this.BaseResponse != null && hasFieldNumber(1)) {
                i17 = gl5.a.i(1, this.BaseResponse.computeSize()) + 0;
            }
            if (this.f244450d != null && hasFieldNumber(2)) {
                i17 += gl5.a.j(2, this.f244450d);
            }
            if (hasFieldNumber(3)) {
                i17 += gl5.a.e(3, this.f244451e);
            }
            if (hasFieldNumber(4)) {
                i17 += gl5.a.e(4, this.f244452f);
            }
            if (this.f244453g != null && hasFieldNumber(5)) {
                i17 += gl5.a.i(5, this.f244453g.computeSize());
            }
            if (this.f244454h != null && hasFieldNumber(6)) {
                i17 += gl5.a.i(6, this.f244454h.computeSize());
            }
            if (hasFieldNumber(7)) {
                i17 += gl5.a.e(7, this.f244455i);
            }
            if (this.f244456m != null && hasFieldNumber(8)) {
                i17 += gl5.a.i(8, this.f244456m.computeSize());
            }
            if (this.f244457n != null && hasFieldNumber(9)) {
                i17 += gl5.a.b(9, this.f244457n);
            }
            if (hasFieldNumber(10)) {
                i17 += gl5.a.e(10, this.f244458o);
            }
            if (hasFieldNumber(11)) {
                i17 += gl5.a.a(11, this.f244459p);
            }
            if (this.f244460q != null && hasFieldNumber(12)) {
                i17 += gl5.a.b(12, this.f244460q);
            }
            if (hasFieldNumber(13)) {
                i17 += gl5.a.e(13, this.f244461r);
            }
            if (this.f244462s != null && hasFieldNumber(14)) {
                i17 += gl5.a.j(14, this.f244462s);
            }
            if (this.f244463t != null && hasFieldNumber(15)) {
                i17 += gl5.a.i(15, this.f244463t.computeSize());
            }
            return (this.f244464u == null || !hasFieldNumber(1001)) ? i17 : i17 + gl5.a.i(1001, this.f244464u.computeSize());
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
        ArrayMap arrayMap = this.f244465v;
        if (iIntValue == 1001) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                uw uwVar = new uw();
                if (bArr != null && bArr.length > 0) {
                    uwVar.parseFrom(bArr);
                }
                this.f244464u = uwVar;
            }
            arrayMap.put(1001, Boolean.TRUE);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    wq4.kd kdVar = new wq4.kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar.parseFrom(bArr2);
                    }
                    this.BaseResponse = kdVar;
                }
                arrayMap.put(1, Boolean.TRUE);
                return 0;
            case 2:
                this.f244450d = aVar3.k(iIntValue);
                arrayMap.put(2, Boolean.TRUE);
                return 0;
            case 3:
                this.f244451e = aVar3.g(iIntValue);
                arrayMap.put(3, Boolean.TRUE);
                return 0;
            case 4:
                this.f244452f = aVar3.g(iIntValue);
                arrayMap.put(4, Boolean.TRUE);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    r00 r00Var = new r00();
                    if (bArr3 != null && bArr3.length > 0) {
                        r00Var.parseFrom(bArr3);
                    }
                    this.f244453g = r00Var;
                }
                arrayMap.put(5, Boolean.TRUE);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    q00 q00Var = new q00();
                    if (bArr4 != null && bArr4.length > 0) {
                        q00Var.parseFrom(bArr4);
                    }
                    this.f244454h = q00Var;
                }
                arrayMap.put(6, Boolean.TRUE);
                return 0;
            case 7:
                this.f244455i = aVar3.g(iIntValue);
                arrayMap.put(7, Boolean.TRUE);
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    p00 p00Var = new p00();
                    if (bArr5 != null && bArr5.length > 0) {
                        p00Var.parseFrom(bArr5);
                    }
                    this.f244456m = p00Var;
                }
                arrayMap.put(8, Boolean.TRUE);
                return 0;
            case 9:
                this.f244457n = aVar3.d(iIntValue);
                arrayMap.put(9, Boolean.TRUE);
                return 0;
            case 10:
                this.f244458o = aVar3.g(iIntValue);
                arrayMap.put(10, Boolean.TRUE);
                return 0;
            case 11:
                this.f244459p = aVar3.c(iIntValue);
                arrayMap.put(11, Boolean.TRUE);
                return 0;
            case 12:
                this.f244460q = aVar3.d(iIntValue);
                arrayMap.put(12, Boolean.TRUE);
                return 0;
            case 13:
                this.f244461r = aVar3.g(iIntValue);
                arrayMap.put(13, Boolean.TRUE);
                return 0;
            case 14:
                this.f244462s = aVar3.k(iIntValue);
                arrayMap.put(14, Boolean.TRUE);
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    s00 s00Var = new s00();
                    if (bArr6 != null && bArr6.length > 0) {
                        s00Var.parseFrom(bArr6);
                    }
                    this.f244463t = s00Var;
                }
                arrayMap.put(15, Boolean.TRUE);
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f244465v.put(1, Boolean.TRUE);
        return this;
    }
}
