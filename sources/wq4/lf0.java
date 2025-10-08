package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f404016d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f404017e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f404018f;

    /* renamed from: g, reason: collision with root package name */
    public int f404019g;

    /* renamed from: h, reason: collision with root package name */
    public int f404020h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f404021i;

    static {
        new lf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lf0)) {
            return false;
        }
        lf0 lf0Var = (lf0) fVar;
        return oy0.f.a(this.f404016d, lf0Var.f404016d) && oy0.f.a(Integer.valueOf(this.f404017e), Integer.valueOf(lf0Var.f404017e)) && oy0.f.a(Boolean.valueOf(this.f404018f), Boolean.valueOf(lf0Var.f404018f)) && oy0.f.a(Integer.valueOf(this.f404019g), Integer.valueOf(lf0Var.f404019g)) && oy0.f.a(Integer.valueOf(this.f404020h), Integer.valueOf(lf0Var.f404020h)) && oy0.f.a(Boolean.valueOf(this.f404021i), Boolean.valueOf(lf0Var.f404021i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new lf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404016d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f404017e);
            aVar.a(3, this.f404018f);
            aVar.e(4, this.f404019g);
            aVar.e(5, this.f404020h);
            aVar.a(6, this.f404021i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f404017e) + gl5.a.a(3, this.f404018f) + gl5.a.e(4, this.f404019g) + gl5.a.e(5, this.f404020h) + gl5.a.a(6, this.f404021i);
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
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sg6 sg6Var = new sg6();
                    if (bArr != null && bArr.length > 0) {
                        sg6Var.parseFrom(bArr);
                    }
                    linkedList.add(sg6Var);
                }
                return 0;
            case 2:
                this.f404017e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f404018f = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f404019g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f404020h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f404021i = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (lf0) super.parseFrom(bArr);
    }
}
