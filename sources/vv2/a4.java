package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386273d;

    /* renamed from: e, reason: collision with root package name */
    public int f386274e;

    /* renamed from: f, reason: collision with root package name */
    public int f386275f;

    /* renamed from: g, reason: collision with root package name */
    public i0 f386276g;

    /* renamed from: h, reason: collision with root package name */
    public int f386277h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) fVar;
        return oy0.f.a(Integer.valueOf(this.f386273d), Integer.valueOf(a4Var.f386273d)) && oy0.f.a(Integer.valueOf(this.f386274e), Integer.valueOf(a4Var.f386274e)) && oy0.f.a(Integer.valueOf(this.f386275f), Integer.valueOf(a4Var.f386275f)) && oy0.f.a(this.f386276g, a4Var.f386276g) && oy0.f.a(Integer.valueOf(this.f386277h), Integer.valueOf(a4Var.f386277h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386273d);
            aVar.e(2, this.f386274e);
            aVar.e(3, this.f386275f);
            i0 i0Var = this.f386276g;
            if (i0Var != null) {
                aVar.i(4, i0Var.computeSize());
                this.f386276g.writeFields(aVar);
            }
            aVar.e(5, this.f386277h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386273d) + 0 + gl5.a.e(2, this.f386274e) + gl5.a.e(3, this.f386275f);
            i0 i0Var2 = this.f386276g;
            if (i0Var2 != null) {
                iE += gl5.a.i(4, i0Var2.computeSize());
            }
            return iE + gl5.a.e(5, this.f386277h);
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
        a4 a4Var = (a4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            a4Var.f386273d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            a4Var.f386274e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            a4Var.f386275f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            a4Var.f386277h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            i0 i0Var3 = new i0();
            if (bArr != null && bArr.length > 0) {
                i0Var3.parseFrom(bArr);
            }
            a4Var.f386276g = i0Var3;
        }
        return 0;
    }
}
