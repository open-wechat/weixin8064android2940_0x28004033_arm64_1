package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class rc6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408959d;

    /* renamed from: e, reason: collision with root package name */
    public String f408960e;

    /* renamed from: f, reason: collision with root package name */
    public String f408961f;

    /* renamed from: g, reason: collision with root package name */
    public int f408962g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f408963h;

    /* renamed from: i, reason: collision with root package name */
    public String f408964i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rc6)) {
            return false;
        }
        rc6 rc6Var = (rc6) fVar;
        return oy0.f.a(Integer.valueOf(this.f408959d), Integer.valueOf(rc6Var.f408959d)) && oy0.f.a(this.f408960e, rc6Var.f408960e) && oy0.f.a(this.f408961f, rc6Var.f408961f) && oy0.f.a(Integer.valueOf(this.f408962g), Integer.valueOf(rc6Var.f408962g)) && oy0.f.a(this.f408963h, rc6Var.f408963h) && oy0.f.a(this.f408964i, rc6Var.f408964i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408959d);
            String str = this.f408960e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f408961f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f408962g);
            nh5 nh5Var = this.f408963h;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f408963h.writeFields(aVar);
            }
            String str3 = this.f408964i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408959d) + 0;
            String str4 = this.f408960e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f408961f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            int iE2 = iE + gl5.a.e(4, this.f408962g);
            nh5 nh5Var2 = this.f408963h;
            if (nh5Var2 != null) {
                iE2 += gl5.a.i(5, nh5Var2.computeSize());
            }
            String str6 = this.f408964i;
            return str6 != null ? iE2 + gl5.a.j(6, str6) : iE2;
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
        rc6 rc6Var = (rc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rc6Var.f408959d = aVar3.g(iIntValue);
                return 0;
            case 2:
                rc6Var.f408960e = aVar3.k(iIntValue);
                return 0;
            case 3:
                rc6Var.f408961f = aVar3.k(iIntValue);
                return 0;
            case 4:
                rc6Var.f408962g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    rc6Var.f408963h = nh5Var3;
                }
                return 0;
            case 6:
                rc6Var.f408964i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
