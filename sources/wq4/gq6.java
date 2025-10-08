package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class gq6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400181d;

    /* renamed from: e, reason: collision with root package name */
    public int f400182e;

    /* renamed from: g, reason: collision with root package name */
    public int f400184g;

    /* renamed from: i, reason: collision with root package name */
    public long f400186i;

    /* renamed from: m, reason: collision with root package name */
    public int f400187m;

    /* renamed from: n, reason: collision with root package name */
    public int f400188n;

    /* renamed from: p, reason: collision with root package name */
    public int f400190p;

    /* renamed from: q, reason: collision with root package name */
    public int f400191q;

    /* renamed from: r, reason: collision with root package name */
    public aq6 f400192r;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f400183f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f400185h = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f400189o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gq6)) {
            return false;
        }
        gq6 gq6Var = (gq6) fVar;
        return oy0.f.a(this.BaseResponse, gq6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400181d), Integer.valueOf(gq6Var.f400181d)) && oy0.f.a(Integer.valueOf(this.f400182e), Integer.valueOf(gq6Var.f400182e)) && oy0.f.a(this.f400183f, gq6Var.f400183f) && oy0.f.a(Integer.valueOf(this.f400184g), Integer.valueOf(gq6Var.f400184g)) && oy0.f.a(this.f400185h, gq6Var.f400185h) && oy0.f.a(Long.valueOf(this.f400186i), Long.valueOf(gq6Var.f400186i)) && oy0.f.a(Integer.valueOf(this.f400187m), Integer.valueOf(gq6Var.f400187m)) && oy0.f.a(Integer.valueOf(this.f400188n), Integer.valueOf(gq6Var.f400188n)) && oy0.f.a(this.f400189o, gq6Var.f400189o) && oy0.f.a(Integer.valueOf(this.f400190p), Integer.valueOf(gq6Var.f400190p)) && oy0.f.a(Integer.valueOf(this.f400191q), Integer.valueOf(gq6Var.f400191q)) && oy0.f.a(this.f400192r, gq6Var.f400192r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400189o;
        LinkedList linkedList2 = this.f400185h;
        LinkedList linkedList3 = this.f400183f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f400181d);
            aVar.e(3, this.f400182e);
            aVar.g(4, 8, linkedList3);
            aVar.e(5, this.f400184g);
            aVar.g(6, 8, linkedList2);
            aVar.h(7, this.f400186i);
            aVar.e(8, this.f400187m);
            aVar.e(9, this.f400188n);
            aVar.g(10, 8, linkedList);
            aVar.e(11, this.f400190p);
            aVar.e(12, this.f400191q);
            aq6 aq6Var = this.f400192r;
            if (aq6Var != null) {
                aVar.i(13, aq6Var.computeSize());
                this.f400192r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f400181d) + gl5.a.e(3, this.f400182e) + gl5.a.g(4, 8, linkedList3) + gl5.a.e(5, this.f400184g) + gl5.a.g(6, 8, linkedList2) + gl5.a.h(7, this.f400186i) + gl5.a.e(8, this.f400187m) + gl5.a.e(9, this.f400188n) + gl5.a.g(10, 8, linkedList) + gl5.a.e(11, this.f400190p) + gl5.a.e(12, this.f400191q);
            aq6 aq6Var2 = this.f400192r;
            return aq6Var2 != null ? i17 + gl5.a.i(13, aq6Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        gq6 gq6Var = (gq6) objArr[1];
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
                    gq6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gq6Var.f400181d = aVar3.g(iIntValue);
                return 0;
            case 3:
                gq6Var.f400182e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ko6 ko6Var = new ko6();
                    if (bArr3 != null && bArr3.length > 0) {
                        ko6Var.parseFrom(bArr3);
                    }
                    gq6Var.f400183f.add(ko6Var);
                }
                return 0;
            case 5:
                gq6Var.f400184g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ko6 ko6Var2 = new ko6();
                    if (bArr4 != null && bArr4.length > 0) {
                        ko6Var2.parseFrom(bArr4);
                    }
                    gq6Var.f400185h.add(ko6Var2);
                }
                return 0;
            case 7:
                gq6Var.f400186i = aVar3.i(iIntValue);
                return 0;
            case 8:
                gq6Var.f400187m = aVar3.g(iIntValue);
                return 0;
            case 9:
                gq6Var.f400188n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    ko6 ko6Var3 = new ko6();
                    if (bArr5 != null && bArr5.length > 0) {
                        ko6Var3.parseFrom(bArr5);
                    }
                    gq6Var.f400189o.add(ko6Var3);
                }
                return 0;
            case 11:
                gq6Var.f400190p = aVar3.g(iIntValue);
                return 0;
            case 12:
                gq6Var.f400191q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    aq6 aq6Var3 = new aq6();
                    if (bArr6 != null && bArr6.length > 0) {
                        aq6Var3.parseFrom(bArr6);
                    }
                    gq6Var.f400192r = aq6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
