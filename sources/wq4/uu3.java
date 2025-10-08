package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class uu3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411958d;

    /* renamed from: e, reason: collision with root package name */
    public String f411959e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f411960f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public boolean f411961g;

    /* renamed from: h, reason: collision with root package name */
    public int f411962h;

    /* renamed from: i, reason: collision with root package name */
    public pu3 f411963i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f411964m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uu3)) {
            return false;
        }
        uu3 uu3Var = (uu3) fVar;
        return oy0.f.a(this.f411958d, uu3Var.f411958d) && oy0.f.a(this.f411959e, uu3Var.f411959e) && oy0.f.a(this.f411960f, uu3Var.f411960f) && oy0.f.a(Boolean.valueOf(this.f411961g), Boolean.valueOf(uu3Var.f411961g)) && oy0.f.a(Integer.valueOf(this.f411962h), Integer.valueOf(uu3Var.f411962h)) && oy0.f.a(this.f411963i, uu3Var.f411963i) && oy0.f.a(Boolean.valueOf(this.f411964m), Boolean.valueOf(uu3Var.f411964m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411960f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411958d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411959e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList);
            aVar.a(4, this.f411961g);
            aVar.e(5, this.f411962h);
            pu3 pu3Var = this.f411963i;
            if (pu3Var != null) {
                aVar.i(6, pu3Var.computeSize());
                this.f411963i.writeFields(aVar);
            }
            aVar.a(7, this.f411964m);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f411958d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f411959e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iG = iJ + gl5.a.g(3, 1, linkedList) + gl5.a.a(4, this.f411961g) + gl5.a.e(5, this.f411962h);
            pu3 pu3Var2 = this.f411963i;
            if (pu3Var2 != null) {
                iG += gl5.a.i(6, pu3Var2.computeSize());
            }
            return iG + gl5.a.a(7, this.f411964m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        uu3 uu3Var = (uu3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uu3Var.f411958d = aVar3.k(iIntValue);
                return 0;
            case 2:
                uu3Var.f411959e = aVar3.k(iIntValue);
                return 0;
            case 3:
                uu3Var.f411960f.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                uu3Var.f411961g = aVar3.c(iIntValue);
                return 0;
            case 5:
                uu3Var.f411962h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    pu3 pu3Var3 = new pu3();
                    if (bArr2 != null && bArr2.length > 0) {
                        pu3Var3.parseFrom(bArr2);
                    }
                    uu3Var.f411963i = pu3Var3;
                }
                return 0;
            case 7:
                uu3Var.f411964m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
