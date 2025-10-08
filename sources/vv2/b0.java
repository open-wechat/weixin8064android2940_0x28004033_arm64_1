package vv2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class b0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386281d;

    /* renamed from: e, reason: collision with root package name */
    public String f386282e;

    /* renamed from: f, reason: collision with root package name */
    public String f386283f;

    /* renamed from: g, reason: collision with root package name */
    public i6 f386284g;

    /* renamed from: h, reason: collision with root package name */
    public int f386285h;

    /* renamed from: i, reason: collision with root package name */
    public int f386286i;

    /* renamed from: m, reason: collision with root package name */
    public String f386287m;

    /* renamed from: n, reason: collision with root package name */
    public int f386288n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) fVar;
        return oy0.f.a(this.f386281d, b0Var.f386281d) && oy0.f.a(this.f386282e, b0Var.f386282e) && oy0.f.a(this.f386283f, b0Var.f386283f) && oy0.f.a(this.f386284g, b0Var.f386284g) && oy0.f.a(Integer.valueOf(this.f386285h), Integer.valueOf(b0Var.f386285h)) && oy0.f.a(Integer.valueOf(this.f386286i), Integer.valueOf(b0Var.f386286i)) && oy0.f.a(this.f386287m, b0Var.f386287m) && oy0.f.a(Integer.valueOf(this.f386288n), Integer.valueOf(b0Var.f386288n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386281d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386282e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386283f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            i6 i6Var = this.f386284g;
            if (i6Var != null) {
                aVar.i(5, i6Var.computeSize());
                this.f386284g.writeFields(aVar);
            }
            aVar.e(6, this.f386285h);
            aVar.e(7, this.f386286i);
            String str4 = this.f386287m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f386288n);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f386281d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f386282e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f386283f;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            i6 i6Var2 = this.f386284g;
            if (i6Var2 != null) {
                iJ += gl5.a.i(5, i6Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(6, this.f386285h) + gl5.a.e(7, this.f386286i);
            String str8 = this.f386287m;
            if (str8 != null) {
                iE += gl5.a.j(8, str8);
            }
            return iE + gl5.a.e(9, this.f386288n);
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
        b0 b0Var = (b0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                b0Var.f386281d = aVar3.k(iIntValue);
                return 0;
            case 2:
                b0Var.f386282e = aVar3.k(iIntValue);
                return 0;
            case 3:
            default:
                return -1;
            case 4:
                b0Var.f386283f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    i6 i6Var3 = new i6();
                    if (bArr != null && bArr.length > 0) {
                        i6Var3.parseFrom(bArr);
                    }
                    b0Var.f386284g = i6Var3;
                }
                return 0;
            case 6:
                b0Var.f386285h = aVar3.g(iIntValue);
                return 0;
            case 7:
                b0Var.f386286i = aVar3.g(iIntValue);
                return 0;
            case 8:
                b0Var.f386287m = aVar3.k(iIntValue);
                return 0;
            case 9:
                b0Var.f386288n = aVar3.g(iIntValue);
                return 0;
        }
    }
}
