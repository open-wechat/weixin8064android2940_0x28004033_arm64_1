package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class cb extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f238901e;

    /* renamed from: f, reason: collision with root package name */
    public int f238902f;

    /* renamed from: g, reason: collision with root package name */
    public long f238903g;

    /* renamed from: h, reason: collision with root package name */
    public xr f238904h;

    /* renamed from: i, reason: collision with root package name */
    public int f238905i;

    /* renamed from: m, reason: collision with root package name */
    public f70 f238906m;

    /* renamed from: n, reason: collision with root package name */
    public j60 f238907n;

    /* renamed from: o, reason: collision with root package name */
    public ao f238908o;

    /* renamed from: p, reason: collision with root package name */
    public int f238909p;

    /* renamed from: q, reason: collision with root package name */
    public int f238910q;

    /* renamed from: r, reason: collision with root package name */
    public int f238911r;

    /* renamed from: s, reason: collision with root package name */
    public pn f238912s;

    /* renamed from: t, reason: collision with root package name */
    public q8 f238913t;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f238900d = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final boolean[] f238914u = new boolean[16];

    static {
        new cb();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cb parseFrom(byte[] bArr) {
        return (cb) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cb)) {
            return false;
        }
        cb cbVar = (cb) fVar;
        return oy0.f.a(this.BaseResponse, cbVar.BaseResponse) && oy0.f.a(this.f238900d, cbVar.f238900d) && oy0.f.a(this.f238901e, cbVar.f238901e) && oy0.f.a(Integer.valueOf(this.f238902f), Integer.valueOf(cbVar.f238902f)) && oy0.f.a(Long.valueOf(this.f238903g), Long.valueOf(cbVar.f238903g)) && oy0.f.a(this.f238904h, cbVar.f238904h) && oy0.f.a(Integer.valueOf(this.f238905i), Integer.valueOf(cbVar.f238905i)) && oy0.f.a(this.f238906m, cbVar.f238906m) && oy0.f.a(this.f238907n, cbVar.f238907n) && oy0.f.a(this.f238908o, cbVar.f238908o) && oy0.f.a(Integer.valueOf(this.f238909p), Integer.valueOf(cbVar.f238909p)) && oy0.f.a(Integer.valueOf(this.f238910q), Integer.valueOf(cbVar.f238910q)) && oy0.f.a(Integer.valueOf(this.f238911r), Integer.valueOf(cbVar.f238911r)) && oy0.f.a(this.f238912s, cbVar.f238912s) && oy0.f.a(this.f238913t, cbVar.f238913t);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f238914u[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cb();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238900d;
        int i17 = 0;
        boolean[] zArr = this.f238914u;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f238901e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238902f);
            }
            if (zArr[5]) {
                aVar.h(5, this.f238903g);
            }
            xr xrVar = this.f238904h;
            if (xrVar != null && zArr[6]) {
                aVar.i(6, xrVar.computeSize());
                this.f238904h.writeFields(aVar);
            }
            if (zArr[7]) {
                aVar.e(7, this.f238905i);
            }
            f70 f70Var = this.f238906m;
            if (f70Var != null && zArr[8]) {
                aVar.i(8, f70Var.computeSize());
                this.f238906m.writeFields(aVar);
            }
            j60 j60Var = this.f238907n;
            if (j60Var != null && zArr[9]) {
                aVar.i(9, j60Var.computeSize());
                this.f238907n.writeFields(aVar);
            }
            ao aoVar = this.f238908o;
            if (aoVar != null && zArr[10]) {
                aVar.i(10, aoVar.computeSize());
                this.f238908o.writeFields(aVar);
            }
            if (zArr[11]) {
                aVar.e(11, this.f238909p);
            }
            if (zArr[12]) {
                aVar.e(12, this.f238910q);
            }
            if (zArr[13]) {
                aVar.e(13, this.f238911r);
            }
            pn pnVar = this.f238912s;
            if (pnVar != null && zArr[14]) {
                aVar.i(14, pnVar.computeSize());
                this.f238912s.writeFields(aVar);
            }
            q8 q8Var = this.f238913t;
            if (q8Var != null && zArr[15]) {
                aVar.i(15, q8Var.computeSize());
                this.f238913t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, kdVar2.computeSize()) + 0;
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f238901e;
            if (gVar2 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar2);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f238902f);
            }
            if (zArr[5]) {
                iG += gl5.a.h(5, this.f238903g);
            }
            xr xrVar2 = this.f238904h;
            if (xrVar2 != null && zArr[6]) {
                iG += gl5.a.i(6, xrVar2.computeSize());
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f238905i);
            }
            f70 f70Var2 = this.f238906m;
            if (f70Var2 != null && zArr[8]) {
                iG += gl5.a.i(8, f70Var2.computeSize());
            }
            j60 j60Var2 = this.f238907n;
            if (j60Var2 != null && zArr[9]) {
                iG += gl5.a.i(9, j60Var2.computeSize());
            }
            ao aoVar2 = this.f238908o;
            if (aoVar2 != null && zArr[10]) {
                iG += gl5.a.i(10, aoVar2.computeSize());
            }
            if (zArr[11]) {
                iG += gl5.a.e(11, this.f238909p);
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f238910q);
            }
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f238911r);
            }
            pn pnVar2 = this.f238912s;
            if (pnVar2 != null && zArr[14]) {
                iG += gl5.a.i(14, pnVar2.computeSize());
            }
            q8 q8Var2 = this.f238913t;
            return (q8Var2 == null || !zArr[15]) ? iG : iG + gl5.a.i(15, q8Var2.computeSize());
        }
        if (i16 == 2) {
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    sl slVar = new sl();
                    if (bArr2 != null && bArr2.length > 0) {
                        slVar.parseFrom(bArr2);
                    }
                    linkedList.add(slVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f238901e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238902f = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238903g = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    xr xrVar3 = new xr();
                    if (bArr3 != null && bArr3.length > 0) {
                        xrVar3.parseFrom(bArr3);
                    }
                    this.f238904h = xrVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f238905i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    f70 f70Var3 = new f70();
                    if (bArr4 != null && bArr4.length > 0) {
                        f70Var3.parseFrom(bArr4);
                    }
                    this.f238906m = f70Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    j60 j60Var3 = new j60();
                    if (bArr5 != null && bArr5.length > 0) {
                        j60Var3.parseFrom(bArr5);
                    }
                    this.f238907n = j60Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    ao aoVar3 = new ao();
                    if (bArr6 != null && bArr6.length > 0) {
                        aoVar3.parseFrom(bArr6);
                    }
                    this.f238908o = aoVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f238909p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f238910q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f238911r = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    pn pnVar3 = new pn();
                    if (bArr7 != null && bArr7.length > 0) {
                        pnVar3.parseFrom(bArr7);
                    }
                    this.f238912s = pnVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    q8 q8Var3 = new q8();
                    if (bArr8 != null && bArr8.length > 0) {
                        q8Var3.parseFrom(bArr8);
                    }
                    this.f238913t = q8Var3;
                }
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f238914u[1] = true;
        return this;
    }
}
