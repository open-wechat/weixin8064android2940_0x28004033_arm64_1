package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409818d;

    /* renamed from: e, reason: collision with root package name */
    public int f409819e;

    /* renamed from: f, reason: collision with root package name */
    public int f409820f;

    /* renamed from: g, reason: collision with root package name */
    public String f409821g;

    /* renamed from: h, reason: collision with root package name */
    public String f409822h;

    /* renamed from: i, reason: collision with root package name */
    public xg0 f409823i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sd6)) {
            return false;
        }
        sd6 sd6Var = (sd6) fVar;
        return oy0.f.a(Integer.valueOf(this.f409818d), Integer.valueOf(sd6Var.f409818d)) && oy0.f.a(Integer.valueOf(this.f409819e), Integer.valueOf(sd6Var.f409819e)) && oy0.f.a(Integer.valueOf(this.f409820f), Integer.valueOf(sd6Var.f409820f)) && oy0.f.a(this.f409821g, sd6Var.f409821g) && oy0.f.a(this.f409822h, sd6Var.f409822h) && oy0.f.a(this.f409823i, sd6Var.f409823i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409818d);
            aVar.e(2, this.f409819e);
            aVar.e(3, this.f409820f);
            String str = this.f409821g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f409822h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            xg0 xg0Var = this.f409823i;
            if (xg0Var != null) {
                aVar.i(6, xg0Var.computeSize());
                this.f409823i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409818d) + 0 + gl5.a.e(2, this.f409819e) + gl5.a.e(3, this.f409820f);
            String str3 = this.f409821g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            String str4 = this.f409822h;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            xg0 xg0Var2 = this.f409823i;
            return xg0Var2 != null ? iE + gl5.a.i(6, xg0Var2.computeSize()) : iE;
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
        sd6 sd6Var = (sd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sd6Var.f409818d = aVar3.g(iIntValue);
                return 0;
            case 2:
                sd6Var.f409819e = aVar3.g(iIntValue);
                return 0;
            case 3:
                sd6Var.f409820f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sd6Var.f409821g = aVar3.k(iIntValue);
                return 0;
            case 5:
                sd6Var.f409822h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xg0 xg0Var3 = new xg0();
                    if (bArr != null && bArr.length > 0) {
                        xg0Var3.parseFrom(bArr);
                    }
                    sd6Var.f409823i = xg0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
