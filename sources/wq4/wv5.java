package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wv5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413776d;

    /* renamed from: e, reason: collision with root package name */
    public int f413777e;

    /* renamed from: f, reason: collision with root package name */
    public int f413778f;

    /* renamed from: g, reason: collision with root package name */
    public int f413779g;

    /* renamed from: h, reason: collision with root package name */
    public int f413780h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f413781i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wv5)) {
            return false;
        }
        wv5 wv5Var = (wv5) fVar;
        return oy0.f.a(Integer.valueOf(this.f413776d), Integer.valueOf(wv5Var.f413776d)) && oy0.f.a(Integer.valueOf(this.f413777e), Integer.valueOf(wv5Var.f413777e)) && oy0.f.a(Integer.valueOf(this.f413778f), Integer.valueOf(wv5Var.f413778f)) && oy0.f.a(Integer.valueOf(this.f413779g), Integer.valueOf(wv5Var.f413779g)) && oy0.f.a(Integer.valueOf(this.f413780h), Integer.valueOf(wv5Var.f413780h)) && oy0.f.a(this.f413781i, wv5Var.f413781i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413776d);
            aVar.e(2, this.f413777e);
            aVar.e(3, this.f413778f);
            aVar.e(4, this.f413779g);
            aVar.e(5, this.f413780h);
            aVar.k(6, 2, this.f413781i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f413776d) + 0 + gl5.a.e(2, this.f413777e) + gl5.a.e(3, this.f413778f) + gl5.a.e(4, this.f413779g) + gl5.a.e(5, this.f413780h) + gl5.a.k(6, 2, this.f413781i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f413781i.clear();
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
        wv5 wv5Var = (wv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wv5Var.f413776d = aVar3.g(iIntValue);
                return 0;
            case 2:
                wv5Var.f413777e = aVar3.g(iIntValue);
                return 0;
            case 3:
                wv5Var.f413778f = aVar3.g(iIntValue);
                return 0;
            case 4:
                wv5Var.f413779g = aVar3.g(iIntValue);
                return 0;
            case 5:
                wv5Var.f413780h = aVar3.g(iIntValue);
                return 0;
            case 6:
                byte[] bArr2 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr2, 0, bArr2.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Integer.valueOf(aVar4.f()));
                }
                wv5Var.f413781i = linkedList;
                return 0;
            default:
                return -1;
        }
    }
}
