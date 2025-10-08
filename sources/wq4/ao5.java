package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ao5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394950d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f394951e;

    /* renamed from: f, reason: collision with root package name */
    public String f394952f;

    /* renamed from: g, reason: collision with root package name */
    public ho5 f394953g;

    /* renamed from: h, reason: collision with root package name */
    public String f394954h;

    /* renamed from: i, reason: collision with root package name */
    public int f394955i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ao5)) {
            return false;
        }
        ao5 ao5Var = (ao5) fVar;
        return oy0.f.a(Integer.valueOf(this.f394950d), Integer.valueOf(ao5Var.f394950d)) && oy0.f.a(Boolean.valueOf(this.f394951e), Boolean.valueOf(ao5Var.f394951e)) && oy0.f.a(this.f394952f, ao5Var.f394952f) && oy0.f.a(this.f394953g, ao5Var.f394953g) && oy0.f.a(this.f394954h, ao5Var.f394954h) && oy0.f.a(Integer.valueOf(this.f394955i), Integer.valueOf(ao5Var.f394955i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394950d);
            aVar.a(2, this.f394951e);
            String str = this.f394952f;
            if (str != null) {
                aVar.j(3, str);
            }
            ho5 ho5Var = this.f394953g;
            if (ho5Var != null) {
                aVar.i(4, ho5Var.computeSize());
                this.f394953g.writeFields(aVar);
            }
            String str2 = this.f394954h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f394955i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394950d) + 0 + gl5.a.a(2, this.f394951e);
            String str3 = this.f394952f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            ho5 ho5Var2 = this.f394953g;
            if (ho5Var2 != null) {
                iE += gl5.a.i(4, ho5Var2.computeSize());
            }
            String str4 = this.f394954h;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            return iE + gl5.a.e(6, this.f394955i);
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
        ao5 ao5Var = (ao5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ao5Var.f394950d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ao5Var.f394951e = aVar3.c(iIntValue);
                return 0;
            case 3:
                ao5Var.f394952f = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ho5 ho5Var3 = new ho5();
                    if (bArr != null && bArr.length > 0) {
                        ho5Var3.parseFrom(bArr);
                    }
                    ao5Var.f394953g = ho5Var3;
                }
                return 0;
            case 5:
                ao5Var.f394954h = aVar3.k(iIntValue);
                return 0;
            case 6:
                ao5Var.f394955i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
