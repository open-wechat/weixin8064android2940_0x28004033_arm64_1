package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wi0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413439d;

    /* renamed from: e, reason: collision with root package name */
    public String f413440e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f413441f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public boolean f413442g;

    /* renamed from: h, reason: collision with root package name */
    public int f413443h;

    /* renamed from: i, reason: collision with root package name */
    public pu3 f413444i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f413445m;

    static {
        new wi0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wi0)) {
            return false;
        }
        wi0 wi0Var = (wi0) fVar;
        return oy0.f.a(this.f413439d, wi0Var.f413439d) && oy0.f.a(this.f413440e, wi0Var.f413440e) && oy0.f.a(this.f413441f, wi0Var.f413441f) && oy0.f.a(Boolean.valueOf(this.f413442g), Boolean.valueOf(wi0Var.f413442g)) && oy0.f.a(Integer.valueOf(this.f413443h), Integer.valueOf(wi0Var.f413443h)) && oy0.f.a(this.f413444i, wi0Var.f413444i) && oy0.f.a(Boolean.valueOf(this.f413445m), Boolean.valueOf(wi0Var.f413445m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wi0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413441f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413439d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413440e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList);
            aVar.a(4, this.f413442g);
            aVar.e(5, this.f413443h);
            pu3 pu3Var = this.f413444i;
            if (pu3Var != null) {
                aVar.i(6, pu3Var.computeSize());
                this.f413444i.writeFields(aVar);
            }
            aVar.a(7, this.f413445m);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f413439d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f413440e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iG = iJ + gl5.a.g(3, 1, linkedList) + gl5.a.a(4, this.f413442g) + gl5.a.e(5, this.f413443h);
            pu3 pu3Var2 = this.f413444i;
            if (pu3Var2 != null) {
                iG += gl5.a.i(6, pu3Var2.computeSize());
            }
            return iG + gl5.a.a(7, this.f413445m);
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
                this.f413439d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f413440e = aVar3.k(iIntValue);
                return 0;
            case 3:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                this.f413442g = aVar3.c(iIntValue);
                return 0;
            case 5:
                this.f413443h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    pu3 pu3Var3 = new pu3();
                    if (bArr != null && bArr.length > 0) {
                        pu3Var3.parseFrom(bArr);
                    }
                    this.f413444i = pu3Var3;
                }
                return 0;
            case 7:
                this.f413445m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (wi0) super.parseFrom(bArr);
    }
}
