package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class lg4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404045d;

    /* renamed from: e, reason: collision with root package name */
    public String f404046e;

    /* renamed from: f, reason: collision with root package name */
    public String f404047f;

    /* renamed from: g, reason: collision with root package name */
    public String f404048g;

    /* renamed from: h, reason: collision with root package name */
    public String f404049h;

    /* renamed from: i, reason: collision with root package name */
    public int f404050i;

    /* renamed from: m, reason: collision with root package name */
    public i72 f404051m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lg4)) {
            return false;
        }
        lg4 lg4Var = (lg4) fVar;
        return oy0.f.a(this.f404045d, lg4Var.f404045d) && oy0.f.a(this.f404046e, lg4Var.f404046e) && oy0.f.a(this.f404047f, lg4Var.f404047f) && oy0.f.a(this.f404048g, lg4Var.f404048g) && oy0.f.a(this.f404049h, lg4Var.f404049h) && oy0.f.a(Integer.valueOf(this.f404050i), Integer.valueOf(lg4Var.f404050i)) && oy0.f.a(this.f404051m, lg4Var.f404051m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404045d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404046e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404047f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f404048g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f404049h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f404050i);
            i72 i72Var = this.f404051m;
            if (i72Var != null) {
                aVar.i(7, i72Var.computeSize());
                this.f404051m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f404045d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f404046e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f404047f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f404048g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f404049h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            int iE = iJ + gl5.a.e(6, this.f404050i);
            i72 i72Var2 = this.f404051m;
            return i72Var2 != null ? iE + gl5.a.i(7, i72Var2.computeSize()) : iE;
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
        lg4 lg4Var = (lg4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lg4Var.f404045d = aVar3.k(iIntValue);
                return 0;
            case 2:
                lg4Var.f404046e = aVar3.k(iIntValue);
                return 0;
            case 3:
                lg4Var.f404047f = aVar3.k(iIntValue);
                return 0;
            case 4:
                lg4Var.f404048g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lg4Var.f404049h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lg4Var.f404050i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    i72 i72Var3 = new i72();
                    if (bArr != null && bArr.length > 0) {
                        i72Var3.parseFrom(bArr);
                    }
                    lg4Var.f404051m = i72Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
