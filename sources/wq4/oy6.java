package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class oy6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f406900d;

    /* renamed from: e, reason: collision with root package name */
    public String f406901e;

    /* renamed from: f, reason: collision with root package name */
    public int f406902f;

    /* renamed from: g, reason: collision with root package name */
    public int f406903g;

    /* renamed from: h, reason: collision with root package name */
    public ry6 f406904h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oy6)) {
            return false;
        }
        oy6 oy6Var = (oy6) fVar;
        return oy0.f.a(this.f406900d, oy6Var.f406900d) && oy0.f.a(this.f406901e, oy6Var.f406901e) && oy0.f.a(Integer.valueOf(this.f406902f), Integer.valueOf(oy6Var.f406902f)) && oy0.f.a(Integer.valueOf(this.f406903g), Integer.valueOf(oy6Var.f406903g)) && oy0.f.a(this.f406904h, oy6Var.f406904h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406900d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406901e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f406902f);
            aVar.e(4, this.f406903g);
            ry6 ry6Var = this.f406904h;
            if (ry6Var != null) {
                aVar.i(5, ry6Var.computeSize());
                this.f406904h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f406900d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f406901e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            int iE = iJ + gl5.a.e(3, this.f406902f) + gl5.a.e(4, this.f406903g);
            ry6 ry6Var2 = this.f406904h;
            return ry6Var2 != null ? iE + gl5.a.i(5, ry6Var2.computeSize()) : iE;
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
        oy6 oy6Var = (oy6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oy6Var.f406900d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            oy6Var.f406901e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            oy6Var.f406902f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            oy6Var.f406903g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ry6 ry6Var3 = new ry6();
            if (bArr != null && bArr.length > 0) {
                ry6Var3.parseFrom(bArr);
            }
            oy6Var.f406904h = ry6Var3;
        }
        return 0;
    }
}
