package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class oo3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406693d;

    /* renamed from: e, reason: collision with root package name */
    public String f406694e;

    /* renamed from: f, reason: collision with root package name */
    public String f406695f;

    /* renamed from: g, reason: collision with root package name */
    public String f406696g;

    /* renamed from: h, reason: collision with root package name */
    public String f406697h;

    /* renamed from: i, reason: collision with root package name */
    public xr4 f406698i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oo3)) {
            return false;
        }
        oo3 oo3Var = (oo3) fVar;
        return oy0.f.a(Integer.valueOf(this.f406693d), Integer.valueOf(oo3Var.f406693d)) && oy0.f.a(this.f406694e, oo3Var.f406694e) && oy0.f.a(this.f406695f, oo3Var.f406695f) && oy0.f.a(this.f406696g, oo3Var.f406696g) && oy0.f.a(this.f406697h, oo3Var.f406697h) && oy0.f.a(this.f406698i, oo3Var.f406698i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406693d);
            String str = this.f406694e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f406695f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f406696g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f406697h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            xr4 xr4Var = this.f406698i;
            if (xr4Var != null) {
                aVar.i(6, xr4Var.computeSize());
                this.f406698i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406693d) + 0;
            String str5 = this.f406694e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f406695f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f406696g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f406697h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            xr4 xr4Var2 = this.f406698i;
            return xr4Var2 != null ? iE + gl5.a.i(6, xr4Var2.computeSize()) : iE;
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
        oo3 oo3Var = (oo3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oo3Var.f406693d = aVar3.g(iIntValue);
                return 0;
            case 2:
                oo3Var.f406694e = aVar3.k(iIntValue);
                return 0;
            case 3:
                oo3Var.f406695f = aVar3.k(iIntValue);
                return 0;
            case 4:
                oo3Var.f406696g = aVar3.k(iIntValue);
                return 0;
            case 5:
                oo3Var.f406697h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xr4 xr4Var3 = new xr4();
                    if (bArr != null && bArr.length > 0) {
                        xr4Var3.parseFrom(bArr);
                    }
                    oo3Var.f406698i = xr4Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
