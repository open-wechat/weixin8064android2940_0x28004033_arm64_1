package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class tk4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f410824d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f410825e;

    /* renamed from: f, reason: collision with root package name */
    public int f410826f;

    /* renamed from: g, reason: collision with root package name */
    public int f410827g;

    /* renamed from: h, reason: collision with root package name */
    public long f410828h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tk4)) {
            return false;
        }
        tk4 tk4Var = (tk4) fVar;
        return oy0.f.a(this.f410824d, tk4Var.f410824d) && oy0.f.a(Integer.valueOf(this.f410825e), Integer.valueOf(tk4Var.f410825e)) && oy0.f.a(Integer.valueOf(this.f410826f), Integer.valueOf(tk4Var.f410826f)) && oy0.f.a(Integer.valueOf(this.f410827g), Integer.valueOf(tk4Var.f410827g)) && oy0.f.a(Long.valueOf(this.f410828h), Long.valueOf(tk4Var.f410828h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f410824d);
            aVar.e(2, this.f410825e);
            aVar.e(3, this.f410826f);
            aVar.e(4, this.f410827g);
            aVar.h(5, this.f410828h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f410824d) + 0 + gl5.a.e(2, this.f410825e) + gl5.a.e(3, this.f410826f) + gl5.a.e(4, this.f410827g) + gl5.a.h(5, this.f410828h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410824d.clear();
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
        tk4 tk4Var = (tk4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                yq yqVar = new yq();
                if (bArr2 != null && bArr2.length > 0) {
                    yqVar.parseFrom(bArr2);
                }
                tk4Var.f410824d.add(yqVar);
            }
            return 0;
        }
        if (iIntValue == 2) {
            tk4Var.f410825e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            tk4Var.f410826f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            tk4Var.f410827g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        tk4Var.f410828h = aVar3.i(iIntValue);
        return 0;
    }
}
