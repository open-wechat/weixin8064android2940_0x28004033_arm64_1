package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o63 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f406327d;

    /* renamed from: e, reason: collision with root package name */
    public long f406328e;

    /* renamed from: f, reason: collision with root package name */
    public int f406329f;

    /* renamed from: g, reason: collision with root package name */
    public int f406330g;

    /* renamed from: h, reason: collision with root package name */
    public int f406331h;

    /* renamed from: i, reason: collision with root package name */
    public long f406332i;

    /* renamed from: m, reason: collision with root package name */
    public long f406333m;

    /* renamed from: n, reason: collision with root package name */
    public long f406334n;

    /* renamed from: o, reason: collision with root package name */
    public int f406335o;

    /* renamed from: p, reason: collision with root package name */
    public yk0 f406336p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o63)) {
            return false;
        }
        o63 o63Var = (o63) fVar;
        return oy0.f.a(this.BaseRequest, o63Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f406327d), Long.valueOf(o63Var.f406327d)) && oy0.f.a(Long.valueOf(this.f406328e), Long.valueOf(o63Var.f406328e)) && oy0.f.a(Integer.valueOf(this.f406329f), Integer.valueOf(o63Var.f406329f)) && oy0.f.a(Integer.valueOf(this.f406330g), Integer.valueOf(o63Var.f406330g)) && oy0.f.a(Integer.valueOf(this.f406331h), Integer.valueOf(o63Var.f406331h)) && oy0.f.a(Long.valueOf(this.f406332i), Long.valueOf(o63Var.f406332i)) && oy0.f.a(Long.valueOf(this.f406333m), Long.valueOf(o63Var.f406333m)) && oy0.f.a(Long.valueOf(this.f406334n), Long.valueOf(o63Var.f406334n)) && oy0.f.a(Integer.valueOf(this.f406335o), Integer.valueOf(o63Var.f406335o)) && oy0.f.a(this.f406336p, o63Var.f406336p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.h(2, this.f406327d);
            aVar.h(3, this.f406328e);
            aVar.e(4, this.f406329f);
            aVar.e(5, this.f406330g);
            aVar.e(6, this.f406331h);
            aVar.h(7, this.f406332i);
            aVar.h(8, this.f406333m);
            aVar.h(9, this.f406334n);
            aVar.e(10, this.f406335o);
            yk0 yk0Var = this.f406336p;
            if (yk0Var != null) {
                aVar.i(11, yk0Var.computeSize());
                this.f406336p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f406327d) + gl5.a.h(3, this.f406328e) + gl5.a.e(4, this.f406329f) + gl5.a.e(5, this.f406330g) + gl5.a.e(6, this.f406331h) + gl5.a.h(7, this.f406332i) + gl5.a.h(8, this.f406333m) + gl5.a.h(9, this.f406334n) + gl5.a.e(10, this.f406335o);
            yk0 yk0Var2 = this.f406336p;
            return yk0Var2 != null ? i17 + gl5.a.i(11, yk0Var2.computeSize()) : i17;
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
        o63 o63Var = (o63) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    o63Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                o63Var.f406327d = aVar3.i(iIntValue);
                return 0;
            case 3:
                o63Var.f406328e = aVar3.i(iIntValue);
                return 0;
            case 4:
                o63Var.f406329f = aVar3.g(iIntValue);
                return 0;
            case 5:
                o63Var.f406330g = aVar3.g(iIntValue);
                return 0;
            case 6:
                o63Var.f406331h = aVar3.g(iIntValue);
                return 0;
            case 7:
                o63Var.f406332i = aVar3.i(iIntValue);
                return 0;
            case 8:
                o63Var.f406333m = aVar3.i(iIntValue);
                return 0;
            case 9:
                o63Var.f406334n = aVar3.i(iIntValue);
                return 0;
            case 10:
                o63Var.f406335o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    yk0 yk0Var3 = new yk0();
                    if (bArr2 != null && bArr2.length > 0) {
                        yk0Var3.parseFrom(bArr2);
                    }
                    o63Var.f406336p = yk0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
