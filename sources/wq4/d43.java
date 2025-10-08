package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d43 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f397074d;

    /* renamed from: e, reason: collision with root package name */
    public int f397075e;

    /* renamed from: f, reason: collision with root package name */
    public int f397076f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397077g;

    /* renamed from: h, reason: collision with root package name */
    public int f397078h;

    /* renamed from: i, reason: collision with root package name */
    public int f397079i;

    /* renamed from: m, reason: collision with root package name */
    public int f397080m;

    /* renamed from: n, reason: collision with root package name */
    public nm3 f397081n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d43)) {
            return false;
        }
        d43 d43Var = (d43) fVar;
        return oy0.f.a(Integer.valueOf(this.f397074d), Integer.valueOf(d43Var.f397074d)) && oy0.f.a(Integer.valueOf(this.f397075e), Integer.valueOf(d43Var.f397075e)) && oy0.f.a(Integer.valueOf(this.f397076f), Integer.valueOf(d43Var.f397076f)) && oy0.f.a(this.f397077g, d43Var.f397077g) && oy0.f.a(Integer.valueOf(this.f397078h), Integer.valueOf(d43Var.f397078h)) && oy0.f.a(Integer.valueOf(this.f397079i), Integer.valueOf(d43Var.f397079i)) && oy0.f.a(Integer.valueOf(this.f397080m), Integer.valueOf(d43Var.f397080m)) && oy0.f.a(this.f397081n, d43Var.f397081n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397074d);
            aVar.e(2, this.f397075e);
            aVar.e(3, this.f397076f);
            com.tencent.mm.protobuf.g gVar = this.f397077g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f397078h);
            aVar.e(6, this.f397079i);
            aVar.e(7, this.f397080m);
            nm3 nm3Var = this.f397081n;
            if (nm3Var != null) {
                aVar.i(8, nm3Var.computeSize());
                this.f397081n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397074d) + 0 + gl5.a.e(2, this.f397075e) + gl5.a.e(3, this.f397076f);
            com.tencent.mm.protobuf.g gVar2 = this.f397077g;
            if (gVar2 != null) {
                iE += gl5.a.b(4, gVar2);
            }
            int iE2 = iE + gl5.a.e(5, this.f397078h) + gl5.a.e(6, this.f397079i) + gl5.a.e(7, this.f397080m);
            nm3 nm3Var2 = this.f397081n;
            return nm3Var2 != null ? iE2 + gl5.a.i(8, nm3Var2.computeSize()) : iE2;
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
        d43 d43Var = (d43) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                d43Var.f397074d = aVar3.g(iIntValue);
                return 0;
            case 2:
                d43Var.f397075e = aVar3.g(iIntValue);
                return 0;
            case 3:
                d43Var.f397076f = aVar3.g(iIntValue);
                return 0;
            case 4:
                d43Var.f397077g = aVar3.d(iIntValue);
                return 0;
            case 5:
                d43Var.f397078h = aVar3.g(iIntValue);
                return 0;
            case 6:
                d43Var.f397079i = aVar3.g(iIntValue);
                return 0;
            case 7:
                d43Var.f397080m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nm3 nm3Var3 = new nm3();
                    if (bArr != null && bArr.length > 0) {
                        nm3Var3.parseFrom(bArr);
                    }
                    d43Var.f397081n = nm3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
