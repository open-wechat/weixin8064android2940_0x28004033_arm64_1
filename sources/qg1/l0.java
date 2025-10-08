package qg1;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class l0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f336802d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f336803e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f336804f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f336805g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) fVar;
        return oy0.f.a(this.f336802d, l0Var.f336802d) && oy0.f.a(this.f336803e, l0Var.f336803e) && oy0.f.a(this.f336804f, l0Var.f336804f) && oy0.f.a(this.f336805g, l0Var.f336805g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 3, this.f336802d);
            aVar.g(2, 1, this.f336803e);
            aVar.g(3, 1, this.f336804f);
            String str = this.f336805g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 3, this.f336802d) + 0 + gl5.a.g(2, 1, this.f336803e) + gl5.a.g(3, 1, this.f336804f);
            String str2 = this.f336805g;
            return str2 != null ? iG + gl5.a.j(4, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f336802d.clear();
            this.f336803e.clear();
            this.f336804f.clear();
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
        l0 l0Var = (l0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l0Var.f336802d.add(Long.valueOf(aVar3.i(iIntValue)));
            return 0;
        }
        if (iIntValue == 2) {
            l0Var.f336803e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            l0Var.f336804f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        l0Var.f336805g = aVar3.k(iIntValue);
        return 0;
    }
}
