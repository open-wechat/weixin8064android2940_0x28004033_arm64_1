package wq4;

/* loaded from: classes8.dex */
public class pw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f407722d;

    /* renamed from: e, reason: collision with root package name */
    public String f407723e;

    /* renamed from: f, reason: collision with root package name */
    public String f407724f;

    /* renamed from: g, reason: collision with root package name */
    public String f407725g;

    /* renamed from: h, reason: collision with root package name */
    public int f407726h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pw6)) {
            return false;
        }
        pw6 pw6Var = (pw6) fVar;
        return oy0.f.a(this.f407722d, pw6Var.f407722d) && oy0.f.a(this.f407723e, pw6Var.f407723e) && oy0.f.a(this.f407724f, pw6Var.f407724f) && oy0.f.a(this.f407725g, pw6Var.f407725g) && oy0.f.a(Integer.valueOf(this.f407726h), Integer.valueOf(pw6Var.f407726h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f407722d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f407723e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f407724f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f407725g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f407726h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f407722d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f407723e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f407724f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f407725g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f407726h);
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
        pw6 pw6Var = (pw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            pw6Var.f407722d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            pw6Var.f407723e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pw6Var.f407724f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            pw6Var.f407725g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        pw6Var.f407726h = aVar3.g(iIntValue);
        return 0;
    }
}
