package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class oy extends yf5 {

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f243171e;

    /* renamed from: f */
    public boolean f243172f;

    /* renamed from: g */
    public String f243173g;

    /* renamed from: h */
    public long f243174h;

    /* renamed from: i */
    public boolean f243175i;

    /* renamed from: m */
    public boolean f243176m;

    /* renamed from: n */
    public String f243177n;

    /* renamed from: o */
    public boolean f243178o;

    /* renamed from: p */
    public a20 f243179p;

    /* renamed from: q */
    public o00 f243180q;

    /* renamed from: r */
    public ow f243181r;

    /* renamed from: s */
    public w00 f243182s;

    /* renamed from: d */
    public final LinkedList f243170d = new LinkedList();

    /* renamed from: t */
    public final boolean[] f243183t = new boolean[15];

    static {
        new oy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public oy parseFrom(byte[] bArr) {
        return (oy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oy)) {
            return false;
        }
        oy oyVar = (oy) fVar;
        return oy0.f.a(this.BaseResponse, oyVar.BaseResponse) && oy0.f.a(this.f243170d, oyVar.f243170d) && oy0.f.a(this.f243171e, oyVar.f243171e) && oy0.f.a(Boolean.valueOf(this.f243172f), Boolean.valueOf(oyVar.f243172f)) && oy0.f.a(this.f243173g, oyVar.f243173g) && oy0.f.a(Long.valueOf(this.f243174h), Long.valueOf(oyVar.f243174h)) && oy0.f.a(Boolean.valueOf(this.f243175i), Boolean.valueOf(oyVar.f243175i)) && oy0.f.a(Boolean.valueOf(this.f243176m), Boolean.valueOf(oyVar.f243176m)) && oy0.f.a(this.f243177n, oyVar.f243177n) && oy0.f.a(Boolean.valueOf(this.f243178o), Boolean.valueOf(oyVar.f243178o)) && oy0.f.a(this.f243179p, oyVar.f243179p) && oy0.f.a(this.f243180q, oyVar.f243180q) && oy0.f.a(this.f243181r, oyVar.f243181r) && oy0.f.a(this.f243182s, oyVar.f243182s);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f243183t[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new oy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243170d;
        int i17 = 0;
        boolean[] zArr = this.f243183t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f243171e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.a(4, this.f243172f);
            }
            String str = this.f243173g;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            if (zArr[6]) {
                aVar.h(6, this.f243174h);
            }
            if (zArr[7]) {
                aVar.a(7, this.f243175i);
            }
            if (zArr[8]) {
                aVar.a(8, this.f243176m);
            }
            String str2 = this.f243177n;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            if (zArr[10]) {
                aVar.a(10, this.f243178o);
            }
            a20 a20Var = this.f243179p;
            if (a20Var != null && zArr[11]) {
                aVar.i(11, a20Var.computeSize());
                this.f243179p.writeFields(aVar);
            }
            o00 o00Var = this.f243180q;
            if (o00Var != null && zArr[12]) {
                aVar.i(12, o00Var.computeSize());
                this.f243180q.writeFields(aVar);
            }
            ow owVar = this.f243181r;
            if (owVar != null && zArr[13]) {
                aVar.i(13, owVar.computeSize());
                this.f243181r.writeFields(aVar);
            }
            w00 w00Var = this.f243182s;
            if (w00Var != null && zArr[14]) {
                aVar.i(14, w00Var.computeSize());
                this.f243182s.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, kdVar2.computeSize()) + 0;
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f243171e;
            if (gVar2 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar2);
            }
            if (zArr[4]) {
                iG += gl5.a.a(4, this.f243172f);
            }
            String str3 = this.f243173g;
            if (str3 != null && zArr[5]) {
                iG += gl5.a.j(5, str3);
            }
            if (zArr[6]) {
                iG += gl5.a.h(6, this.f243174h);
            }
            if (zArr[7]) {
                iG += gl5.a.a(7, this.f243175i);
            }
            if (zArr[8]) {
                iG += gl5.a.a(8, this.f243176m);
            }
            String str4 = this.f243177n;
            if (str4 != null && zArr[9]) {
                iG += gl5.a.j(9, str4);
            }
            if (zArr[10]) {
                iG += gl5.a.a(10, this.f243178o);
            }
            a20 a20Var2 = this.f243179p;
            if (a20Var2 != null && zArr[11]) {
                iG += gl5.a.i(11, a20Var2.computeSize());
            }
            o00 o00Var2 = this.f243180q;
            if (o00Var2 != null && zArr[12]) {
                iG += gl5.a.i(12, o00Var2.computeSize());
            }
            ow owVar2 = this.f243181r;
            if (owVar2 != null && zArr[13]) {
                iG += gl5.a.i(13, owVar2.computeSize());
            }
            w00 w00Var2 = this.f243182s;
            return (w00Var2 == null || !zArr[14]) ? iG : iG + gl5.a.i(14, w00Var2.computeSize());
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
                    ez ezVar = new ez();
                    if (bArr2 != null && bArr2.length > 0) {
                        ezVar.parseFrom(bArr2);
                    }
                    linkedList.add(ezVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f243171e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243172f = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243173g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243174h = aVar3.i(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243175i = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243176m = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243177n = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f243178o = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    a20 a20Var3 = new a20();
                    if (bArr3 != null && bArr3.length > 0) {
                        a20Var3.parseFrom(bArr3);
                    }
                    this.f243179p = a20Var3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    o00 o00Var3 = new o00();
                    if (bArr4 != null && bArr4.length > 0) {
                        o00Var3.parseFrom(bArr4);
                    }
                    this.f243180q = o00Var3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ow owVar3 = new ow();
                    if (bArr5 != null && bArr5.length > 0) {
                        owVar3.parseFrom(bArr5);
                    }
                    this.f243181r = owVar3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    w00 w00Var3 = new w00();
                    if (bArr6 != null && bArr6.length > 0) {
                        w00Var3.parseFrom(bArr6);
                    }
                    this.f243182s = w00Var3;
                }
                zArr[14] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f243183t[1] = true;
        return this;
    }
}
