package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class o47 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406295d;

    /* renamed from: e, reason: collision with root package name */
    public int f406296e;

    /* renamed from: f, reason: collision with root package name */
    public int f406297f;

    /* renamed from: g, reason: collision with root package name */
    public int f406298g;

    /* renamed from: h, reason: collision with root package name */
    public int f406299h;

    /* renamed from: i, reason: collision with root package name */
    public c06 f406300i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o47)) {
            return false;
        }
        o47 o47Var = (o47) fVar;
        return oy0.f.a(this.f406295d, o47Var.f406295d) && oy0.f.a(Integer.valueOf(this.f406296e), Integer.valueOf(o47Var.f406296e)) && oy0.f.a(Integer.valueOf(this.f406297f), Integer.valueOf(o47Var.f406297f)) && oy0.f.a(Integer.valueOf(this.f406298g), Integer.valueOf(o47Var.f406298g)) && oy0.f.a(Integer.valueOf(this.f406299h), Integer.valueOf(o47Var.f406299h)) && oy0.f.a(this.f406300i, o47Var.f406300i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406295d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f406296e);
            aVar.e(3, this.f406297f);
            aVar.e(4, this.f406298g);
            aVar.e(5, this.f406299h);
            c06 c06Var = this.f406300i;
            if (c06Var != null) {
                aVar.i(6, c06Var.computeSize());
                this.f406300i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f406295d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f406296e) + gl5.a.e(3, this.f406297f) + gl5.a.e(4, this.f406298g) + gl5.a.e(5, this.f406299h);
            c06 c06Var2 = this.f406300i;
            return c06Var2 != null ? iJ + gl5.a.i(6, c06Var2.computeSize()) : iJ;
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
        o47 o47Var = (o47) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                o47Var.f406295d = aVar3.k(iIntValue);
                return 0;
            case 2:
                o47Var.f406296e = aVar3.g(iIntValue);
                return 0;
            case 3:
                o47Var.f406297f = aVar3.g(iIntValue);
                return 0;
            case 4:
                o47Var.f406298g = aVar3.g(iIntValue);
                return 0;
            case 5:
                o47Var.f406299h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c06 c06Var3 = new c06();
                    if (bArr != null && bArr.length > 0) {
                        c06Var3.parseFrom(bArr);
                    }
                    o47Var.f406300i = c06Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
